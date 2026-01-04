package com.example.timetable
import android.os.Build

import androidx.annotation.RequiresApi
import com.example.timetable.model.Lesson
import java.time.DayOfWeek
import java.time.temporal.ChronoUnit
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

class HelpfulFunctionsStore {

    val timetable: Map<String, Map<String, List<Lesson>>> = mapOf(
        "1" to mapOf(
            "1" to listOf(
                Lesson("18:20 - 19:50", "БиХД", "А-21"),
                Lesson("18:20 - 19:50", "БиХД", "А-21")
            ),
            "2" to listOf(
                Lesson("18:20 - 19:50", "УЖЦПО", "А-21"),
                Lesson("18:20 - 19:50", "УЖЦПО", "А-21")
            ),
            "3" to listOf(
                Lesson("00:00 - 00:00", "Пар нет :3", "здесь")
            ),
            "4" to listOf(
                Lesson("18:20 - 19:50", "Интернет Технологии", "326"),
                Lesson("18:20 - 19:50", "Интернет Технологии", "326")
            ),
            "5" to listOf(
                Lesson("15:00 - 16:30", "АПМБ", "132Б"),
                Lesson("16:40 - 18:10", "АПМБ", "132Б")
            ),
            "6" to listOf(
                Lesson("15:00 - 16:30", "Android", "132"),
                Lesson("16:40 - 18:10", "Android", "132")
            )
        ),
        "2" to mapOf(
            "1" to listOf(
                Lesson("18:20 - 19:50", "БиХД", "132Б"),
                Lesson("18:20 - 19:50", "БиХД", "132Б")
            ),
            "2" to listOf(
                Lesson("18:20 - 19:50", "УЖЦПО", "А-21"),
                Lesson("18:20 - 19:50", "УЖЦПО", "А-21")
            ),
            "4" to listOf(
                Lesson("18:20 - 19:50", "Интернет Технологии", "326"),
                Lesson("18:20 - 19:50", "Интернет Технологии", "326")
            ),
            "5" to listOf(
                Lesson("15:00 - 16:30", "АПМБ", "132Б"),
                Lesson("16:40 - 18:10", "АПМБ", "132Б"),
                Lesson("18:20 - 19:50", "БиХД", "326")
            ),
            "6" to listOf(
                Lesson("08:00 - 09:30", "Анализ данных", "online"),
                Lesson("09:40 - 11:10", "Анализ данных", "online"),
                Lesson("11:20 - 12:50", "Анализ данных", "online"),
                Lesson("15:00 - 16:30", "Android", "132"),
                Lesson("16:40 - 18:10", "Android", "132")
            )
        )
    )

    @RequiresApi(Build.VERSION_CODES.O)
    fun isWeekEven(): Boolean {
        val semesterStart = LocalDate.of(2025, 9, 1)
        val today = LocalDate.now()

        // Считаем количество полных недель между датами
        val weeksSinceStart = ChronoUnit.WEEKS.between(semesterStart, today)

        // 0 недель → нечётная → isEven = false
        // 1 неделя  → чётная   → isEven = true
        return weeksSinceStart % 2 != 0L
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getCurrentDayName(): String {
        return LocalDate.now()
            .dayOfWeek
            .getDisplayName(TextStyle.FULL, Locale("ru"))
            .uppercase()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getDayName(dayNumber: Int): String {
        val day = when (dayNumber) {
            1 -> DayOfWeek.MONDAY
            2 -> DayOfWeek.TUESDAY
            3 -> DayOfWeek.WEDNESDAY
            4 -> DayOfWeek.THURSDAY
            5 -> DayOfWeek.FRIDAY
            6 -> DayOfWeek.SATURDAY
            7 -> DayOfWeek.SUNDAY
            else -> DayOfWeek.MONDAY
        }
        return day.getDisplayName(TextStyle.FULL, Locale("ru")).uppercase()
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getTodayLessons(): List<Lesson> {
        val isEven = isWeekEven() // true = чётная
        val weekParity = if (isEven) "2" else "1"
        val dayOfWeek = LocalDate.now().dayOfWeek.value.toString()

        val weekData = timetable[weekParity]
        val dayData = weekData?.get(dayOfWeek)

        return dayData ?: emptyList()

    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun isLessonCurrentlyHappening(timeRange: String, now: LocalTime): Boolean {
        // Ожидаем формат: "09:00 - 10:30"
        val parts = timeRange.split(" - ")
        if (parts.size != 2) return false

        return try {
            val start = LocalTime.parse(parts[0], DateTimeFormatter.ofPattern("H:mm"))
            val end = LocalTime.parse(parts[1], DateTimeFormatter.ofPattern("H:mm"))
            now in start..end
        } catch (e: Exception) {
            false
        }
    }

}