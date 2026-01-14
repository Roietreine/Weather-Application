package rr.app.weatherapp.presentation.ui

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import rr.app.weatherapp.R
import rr.app.weatherapp.common.Constant.ICON_URL
import rr.app.weatherapp.common.utils.UiState
import rr.app.weatherapp.common.utils.formatUnixToTimeString
import rr.app.weatherapp.common.utils.glideImage
import rr.app.weatherapp.common.utils.showToast
import rr.app.weatherapp.common.utils.toCelsiusRounded
import rr.app.weatherapp.databinding.FragmentWeatherBinding
import rr.app.weatherapp.presentation.viewmodel.WeatherViewmodel


@AndroidEntryPoint
class WeatherFragment : Fragment() {
    private var _binding: FragmentWeatherBinding? = null
    private val binding get() = _binding!!

    private val weatherViewmodel: WeatherViewmodel by viewModels()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentWeatherBinding.inflate(inflater, container, false)

        return (binding.root)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeViewmodel()
        onButtonClickListener()
        weatherViewmodel.fetchWeatherData()
    }


    @SuppressLint("SetTextI18n")
    private fun observeViewmodel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    weatherViewmodel.weatherState.collect {
                        when (it) {
                            is UiState.Idle -> {}
                            is UiState.Loading -> {
                                binding.loadingBar.visibility = View.VISIBLE
                            }

                            is UiState.Success -> {
                                binding.loadingBar.visibility = View.GONE
                                binding.cityText.text = it.data.cityName
                                binding.countryText.text = it.data.countryName
                                binding.tempText.text = it.data.temperature?.toCelsiusRounded()
                                binding.sunriseText.text = formatUnixToTimeString(it.data.sunrise)
                                binding.sunsetText.text = formatUnixToTimeString(it.data.sunset)
                                binding.weatherIcon.glideImage("${ICON_URL}${it.data.icon}@4x.png")
                            }

                            is UiState.Error -> {
                                showToast(it.message)
                            }
                        }
                    }
                }
            }
        }
    }

    private fun onButtonClickListener() {
        binding.btnHistory.setOnClickListener {
            val action =
                WeatherFragmentDirections.Companion.actionWeatherFragmentToHistoryFragment()
            findNavController().navigate(action)
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
