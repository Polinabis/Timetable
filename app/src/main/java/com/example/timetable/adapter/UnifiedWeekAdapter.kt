package com.example.timetable.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.timetable.databinding.ItemDayHeaderBinding
import com.example.timetable.databinding.ItemLessonBinding
import com.example.timetable.model.TimetableItem

class UnifiedWeekAdapter(
    private val items: List<TimetableItem>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_HEADER = 0
        private const val TYPE_LECTURE = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is TimetableItem.DayHeader -> TYPE_HEADER
            is TimetableItem.Lecture -> TYPE_LECTURE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            TYPE_HEADER -> {
                val binding = ItemDayHeaderBinding.inflate(
                    LayoutInflater.from(parent.context), parent, false
                )
                DayHeaderViewHolder(binding)
            }
            TYPE_LECTURE -> {
                val binding = ItemLessonBinding.inflate(
                    LayoutInflater.from(parent.context), parent, false
                )
                LessonViewHolder(binding) // или LessonViewHolder
            }
            else -> throw IllegalArgumentException("Unknown view type: $viewType")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is DayHeaderViewHolder -> {
                val item = items[position] as TimetableItem.DayHeader
                holder.bind(item.dayName, item.isToday)
            }
            is LessonViewHolder -> {
                val item = items[position] as TimetableItem.Lecture
                holder.bind(item.lesson, item.isCurrent)
            }
        }
    }

    override fun getItemCount() = items.size
}