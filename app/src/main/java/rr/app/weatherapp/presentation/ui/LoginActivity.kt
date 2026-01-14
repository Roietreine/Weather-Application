
package rr.app.weatherapp.presentation.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import rr.app.weatherapp.MainActivity
import rr.app.weatherapp.common.utils.UiState
import rr.app.weatherapp.common.utils.showToast
import rr.app.weatherapp.databinding.ActivityLoginBinding
import rr.app.weatherapp.presentation.viewmodel.AuthViewModel

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        // Skip login if already logged in
//        if (authViewModel.isLoggedIn()) {
//            navigateToMain()
//            return
//        }

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setButtonOnClickListener()
        observeAuthState()
    }

    private fun setButtonOnClickListener() {
        binding.btnLogin.setOnClickListener {
            val username = binding.etUsername.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                showToast("Please enter username and password")
                return@setOnClickListener
            }

            authViewModel.login(username, password)
        }

        binding.btnSignUpLink.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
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
                            navigateToMain()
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
}