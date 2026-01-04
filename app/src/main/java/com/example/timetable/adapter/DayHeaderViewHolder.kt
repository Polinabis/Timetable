package com.example.timetable.adapter

import android.graphics.Color
import androidx.recyclerview.widget.RecyclerView
import com.example.timetable.databinding.ItemDayHeaderBinding

class DayHeaderViewHolder(
    private val binding: ItemDayHeaderBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(dayName: String, isToday: Boolean) {
        binding.dayHeader.text = dayName
        // Меняем цвет, если сегодня
        if (isToday) {
            binding.dayHeader.setBackgroundColor(Color.parseColor("#DFE3FF"))
        } else {
            binding.dayHeader.setBackgroundColor(Color.TRANSPARENT)
        }
    }
}