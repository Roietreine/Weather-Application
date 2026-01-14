package rr.app.weatherapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import rr.app.weatherapp.common.utils.UiState
import rr.app.weatherapp.domain.model.Weather
import rr.app.weatherapp.domain.model.WeatherLog
import rr.app.weatherapp.domain.usecase.GetWeatherHistoryUseCase
import rr.app.weatherapp.domain.usecase.WeatherUseCase
import javax.inject.Inject


@HiltViewModel
class WeatherViewmodel @Inject constructor(
    private val weatherUseCase: WeatherUseCase,
    private val weatherHistoryUseCase: GetWeatherHistoryUseCase
) : ViewModel() {


    private val _weatherState = MutableStateFlow<UiState<Weather>>(UiState.Idle)
    val weatherState: StateFlow<UiState<Weather>> = _weatherState


    private val _historyState = MutableStateFlow<UiState<List<WeatherLog>>>(UiState.Idle)
    val historyState : StateFlow<UiState<List<WeatherLog>>> = _historyState


    fun fetchWeatherData() {
        viewModelScope.launch {
            _weatherState.value = UiState.Loading

            weatherUseCase()
                .onSuccess { weather ->
                    if (weather != null) {
                        _weatherState.value = UiState.Success(weather)
                    } else {
                        _weatherState.value = UiState.Error("Weather data unavailable")
                    }
                }
                .onFailure { exception ->
                    _weatherState.value =
                        UiState.Error(exception.message ?: "Failed to fetch weather")
                }
        }

    }


    fun fetchHistoryData(){
        viewModelScope.launch {
            _historyState.value = UiState.Loading
            try {
                val history = weatherHistoryUseCase()
                _historyState.value = UiState.Success(history)
            } catch (e: Exception){
                _historyState.value = UiState.Error(e.message ?: "Failed to fetch history data")
            }
        }
    }
}