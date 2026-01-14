package rr.app.weatherapp.presentation.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import rr.app.weatherapp.common.utils.formatUnixToTimeString
import rr.app.weatherapp.common.utils.toCelsiusRounded
import rr.app.weatherapp.common.utils.toTimeString
import rr.app.weatherapp.databinding.ItemdetailsHistoryBinding
import rr.app.weatherapp.domain.model.WeatherLog

class WeatherHistoryAdapter :
    ListAdapter<WeatherLog, WeatherHistoryAdapter.HistoryViewHolder>(DIFF_CALLBACK) {

    // Inner ViewHolder class
    inner class HistoryViewHolder(private val binding: ItemdetailsHistoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        @SuppressLint("SetTextI18n")
        fun bind(item: WeatherLog) {
            binding.logLocationText.apply {
                isSelected = true
                text = item.city
            }
            item.temperature?.let { binding.logTempText.text = it.toCelsiusRounded() }
            binding.logDescriptionText.text = item.description
            binding.logTimeText.text = item.timestamp.toTimeString()

        }
    }

    // DiffUtil callback
    class DiffCallback : DiffUtil.ItemCallback<WeatherLog>() {
        override fun areItemsTheSame(oldItem: WeatherLog, newItem: WeatherLog) =
            oldItem.timestamp == newItem.timestamp

        override fun areContentsTheSame(oldItem: WeatherLog, newItem: WeatherLog) =
            oldItem == newItem
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        HistoryViewHolder(
            ItemdetailsHistoryBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }


    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<WeatherLog>() {

            override fun areItemsTheSame(oldItem: WeatherLog, newItem: WeatherLog): Boolean {
                return oldItem.timestamp == newItem.timestamp
            }

            override fun areContentsTheSame(oldItem: WeatherLog, newItem: WeatherLog): Boolean {
                return oldItem == newItem
            }
        }
    }
}