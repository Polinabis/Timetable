package com.example.timetable

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.timetable.adapter.LessonAdapter
import com.example.timetable.adapter.LessonViewHolder
import com.example.timetable.databinding.FragmentDayBinding

class DayFragment : Fragment() {

    private var _binding: FragmentDayBinding? = null
    private val binding: FragmentDayBinding
        get() = requireNotNull(_binding)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDayBinding.inflate(inflater, container, false)
        return _binding!!.root
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val helper = HelpfulFunctionsStore()

        val todayLessons = helper.getTodayLessons()
        binding.weekDayName.text = helper.getCurrentDayName()

        val currentTime = java.time.LocalTime.now()
        val lessonsWithCurrent = todayLessons.map { lesson ->
            val isCurrent = helper.isLessonCurrentlyHappening(lesson.time, currentTime)
            lesson to isCurrent
        }

        // Создание адаптера
        val adapter = object : LessonAdapter(todayLessons) {
            override fun onBindViewHolder(holder: LessonViewHolder, position: Int) {
                val (lesson, isCurrent) = lessonsWithCurrent[position]
                holder.bind(lesson, isCurrent)
            }
        }

        // Настройка RecyclerView
        with(binding.recyclerView) {
            this.adapter = adapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
