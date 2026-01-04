package com.example.timetable.model

sealed class TimetableItem {
    data class DayHeader(
        val dayName: String,
        val isToday: Boolean = false
    ) : TimetableItem()
    data class Lecture(
        val lesson: Lesson,
        val isCurrent: Boolean = false
    ) : TimetableItem()
}