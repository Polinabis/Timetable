package com.example.timetable.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.timetable.model.Lesson
import com.example.timetable.databinding.ItemLessonBinding

class DayAdapter: RecyclerView.Adapter<DayAdapter.DayViewHolder>() {

    private var lessons: List<Lesson> = listOf()

    class DayViewHolder(
        private val binding: ItemLessonBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Lesson) {
            binding.time.text = item.time
            binding.title.text = item.title
            binding.room.text = item.room
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DayViewHolder {
        val context = parent.context
        val layoutInflater = LayoutInflater.from(context)

        val binding = ItemLessonBinding.inflate(
            layoutInflater,
            parent,
            false
        )
        return DayViewHolder(binding)
    }

    override fun getItemCount(): Int =
        lessons.size

    override fun onBindViewHolder(holder: DayViewHolder, position: Int) {
        val item: Lesson = lessons[position]
        holder.bind(item)
    }

    fun submitList(list: List<Lesson>) {
        lessons = list
        notifyDataSetChanged()
    }
}