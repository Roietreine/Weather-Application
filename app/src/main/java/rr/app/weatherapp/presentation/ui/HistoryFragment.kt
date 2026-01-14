package rr.app.weatherapp.presentation.ui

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
import androidx.recyclerview.widget.LinearLayoutManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import rr.app.weatherapp.common.utils.UiState
import rr.app.weatherapp.databinding.FragmentHistoryBinding
import rr.app.weatherapp.presentation.adapter.WeatherHistoryAdapter
import rr.app.weatherapp.presentation.viewmodel.WeatherViewmodel



@AndroidEntryPoint
class HistoryFragment : Fragment() {

    private  var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private val weatherViewmodel : WeatherViewmodel by viewModels()

    private val historyAdapter = WeatherHistoryAdapter()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentHistoryBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeToHistoryDetails()
        setupRecyclerView()

        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

    private fun observeToHistoryDetails(){
        weatherViewmodel.fetchHistoryData()
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED){
                weatherViewmodel.historyState.collect {
                    when(it){
                        is UiState.Idle -> {}
                        is UiState.Loading -> {}
                        is UiState.Success -> {
                            historyAdapter.submitList(it.data)
                        }
                        is UiState.Error -> {}
                    }
                }
            }
        }
    }

    private fun setupRecyclerView() {
        binding.historyRecyclerView.apply {
            adapter = historyAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}