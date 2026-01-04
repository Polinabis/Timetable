package com.example.timetable

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.timetable.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // создаём binding здесь, чтобы он был доступен не только локально из onCreate, но
    // инициализируем позже, т.к. это можно сделать только после inflate
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        // вызываем родительскую функцию, без неё не заработает
        super.onCreate(savedInstanceState)

        // "раздуваем" binding из activity_main.xml
        binding = ActivityMainBinding.inflate(layoutInflater)
        // раздвигаем границы рабочей области на весь экран
        enableEdgeToEdge()
        // засовываем в main activity основной контейнер (самый главный, в котором лежит всё остальное) из binding
        setContentView(binding.root)
        // настраиваем отступы, чтобы важная кнопка или текст не оказались замурованы под системной панелью
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Загружаем корневой фрагмент ТОЛЬКО если его ещё нет
        if (supportFragmentManager.findFragmentById(R.id.fragmentContainer) == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, MainNavFragment())
                .commit()
        }
    }
}