package com.example.timetable

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.timetable.adapter.UnifiedWeekAdapter
import com.example.timetable.databinding.FragmentWeekBinding
import com.example.timetable.model.Lesson
import com.example.timetable.model.TimetableItem
import java.time.LocalDate
import java.time.LocalTime

class WeekFragment : Fragment() {

    private var _binding: FragmentWeekBinding? = null
    private val binding: FragmentWeekBinding
        get() = requireNotNull(_binding)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWeekBinding.inflate(inflater, container, false)
        return _binding!!.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val scheduleItems = buildWeekSchedule()
        val adapter = UnifiedWeekAdapter(scheduleItems)

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            this.adapter = adapter
        }
    }

    @SuppressLint("NewApi")
    private fun buildWeekSchedule(): List<TimetableItem> {
        val helper = HelpfulFunctionsStore()
        val isEvenWeek = helper.isWeekEven()
        val weekKey = if (isEvenWeek) "2" else "1"

        val items = mutableListOf<TimetableItem>()

        val todayDayNumber = LocalDate.now().dayOfWeek.value
        val currentTime = LocalTime.now()

        for (dayNumber in 1..7) {
            val dayName = helper.getDayName(dayNumber)
            val isToday = (dayNumber == todayDayNumber)
            items.add(TimetableItem.DayHeader(dayName, isToday))

            // Получаем пары на этот день
            val lessons = helper.timetable[weekKey]?.get(dayNumber.toString()) ?: emptyList()

            if (lessons.isEmpty()) {
                items.add(TimetableItem.Lecture(
                    Lesson("00:00 - 00:00", "Пар нет :3", "Здесь"),
                    isCurrent = false
                    ))
            } else {
                lessons.forEach { lesson ->
                    val isCurrent = isToday && helper.isLessonCurrentlyHappening(lesson.time, currentTime)
                    items.add(TimetableItem.Lecture(lesson, isCurrent))
                }
            }
        }

        return items
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}