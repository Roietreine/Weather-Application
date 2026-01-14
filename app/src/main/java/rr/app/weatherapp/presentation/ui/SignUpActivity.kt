package rr.app.weatherapp.presentation.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import rr.app.weatherapp.MainActivity
import rr.app.weatherapp.common.Constant.LOCATION_PERMISSION_CODE
import rr.app.weatherapp.common.utils.PermissionListener
import rr.app.weatherapp.common.utils.UiState
import rr.app.weatherapp.common.utils.showToast
import rr.app.weatherapp.databinding.ActivitySignUpBinding
import rr.app.weatherapp.presentation.viewmodel.AuthViewModel


@AndroidEntryPoint
class SignUpActivity : AppCompatActivity() {

    private lateinit var _binding: ActivitySignUpBinding

    private val fineLocationPermission = Manifest.permission.ACCESS_FINE_LOCATION
    private val coarseLocationPermission = Manifest.permission.ACCESS_COARSE_LOCATION


    private val authViewModel: AuthViewModel by viewModels()


    var permissionListener: PermissionListener? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


//        if (authViewModel.isLoggedIn()) {
//            navigateToMain()
//            return
//        }

        requestPermission()

        _binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(_binding.root)


        signUpAccount()
        observeAuthState()

        if (authViewModel.isLoggedIn()) {
            navigateToMain()
            return
        }
    }

    private fun requestPermission() {
        if (ContextCompat.checkSelfPermission(
                this,
                fineLocationPermission
            ) == PackageManager.PERMISSION_GRANTED &&
            ContextCompat.checkSelfPermission(
                this,
                coarseLocationPermission
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            permissionListener?.onLocationPermissionGranted()
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(fineLocationPermission, coarseLocationPermission),
                LOCATION_PERMISSION_CODE
            )
        }
    }


    private fun signUpAccount() {
        _binding.btnSignUp.setOnClickListener {
            val username = _binding.etFullName.text.toString().trim()
            val password = _binding.etPasswordSignUp.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                showToast("Please enter username and password")
            } else {
                authViewModel.signUp(username, password)
            }
        }
    }


    private fun observeAuthState() {
        lifecycleScope.launch {
            repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                authViewModel.authState.collect { state ->
                    when (state) {
                        is UiState.Idle -> {}
                        is UiState.Loading -> {}
                        is UiState.Success -> {
                            showToast(state.data)
                            navigateToLogin()
                        }

                        is UiState.Error -> {
                            showToast(state.message)
                        }
                    }
                }
            }
        }
    }


    private fun navigateToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    private fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()

    }
}