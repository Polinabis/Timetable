package com.example.timetable.adapter

import android.graphics.Color
import androidx.recyclerview.widget.RecyclerView
import com.example.timetable.model.Lesson
import com.example.timetable.databinding.ItemLessonBinding

class LessonViewHolder(
    private val binding: ItemLessonBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(lesson: Lesson, isCurrent: Boolean) {
        with(binding) {
            time.text = lesson.time
            title.text = lesson.title
            room.text = lesson.room
        }
        // Подсветка текущей пары
        val background = if (isCurrent) {
            Color.parseColor("#DFE3FF")
        } else {
            Color.TRANSPARENT
        }
        binding.lectureContainer.setBackgroundColor(background)
    }
}