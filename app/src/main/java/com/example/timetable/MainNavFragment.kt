package com.example.timetable

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.timetable.databinding.FragmentMainNavBinding

class MainNavFragment : Fragment(){

    // _binding — может быть null (например, после onDestroyView).
    private var _binding: FragmentMainNavBinding? = null
    private val binding: FragmentMainNavBinding
        get() = requireNotNull(_binding)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainNavBinding
            .inflate(inflater,container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.bottomNav.menu.clear()
        binding.bottomNav.inflateMenu(R.menu.bottom_nav_menu)

        childFragmentManager.beginTransaction()
            .replace(R.id.child_container, DayFragment())
            .commit()

        binding.bottomNav.setOnItemSelectedListener { item ->
            val selectedFragment = when (item.itemId) {
                R.id.dayFragment -> DayFragment()
                R.id.weekFragment -> WeekFragment()
                else -> return@setOnItemSelectedListener false
            }

            childFragmentManager.beginTransaction()
                .replace(R.id.child_container, selectedFragment)
                .commit()

            true // подтверждаем выбор
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}