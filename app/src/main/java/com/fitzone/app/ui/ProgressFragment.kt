package com.fitzone.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.fitzone.app.R
import com.fitzone.app.databinding.FragmentProgressBinding

// Onglet Progress : Week / Month / Year change les chiffres
class ProgressFragment : Fragment() {

    private var _binding: FragmentProgressBinding? = null
    private val binding get() = _binding!!

    // A : chiffres d'exemple pour Week, Month, Year
    private val activeTimes = listOf("4h 15m", "17h 40m", "196h")
    private val workoutCounts = listOf("4", "18", "205")


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProgressBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        binding.tabWeek.setOnClickListener { selectPeriod(0) }
        binding.tabMonth.setOnClickListener { selectPeriod(1) }
        binding.tabYear.setOnClickListener { selectPeriod(2) }


        selectPeriod(0)
    }


    private fun selectPeriod(index: Int) {
        val tabs = listOf(binding.tabWeek, binding.tabMonth, binding.tabYear)
        for ((i, tab) in tabs.withIndex()) {
            setTabSelected(tab, i == index)
        }
        binding.tvActiveTime.text = activeTimes[index]
        binding.tvWorkouts.text = workoutCounts[index]
    }


    private fun setTabSelected(tab: TextView, selected: Boolean) {
        if (selected) {
            tab.setBackgroundResource(R.drawable.bg_pill_selected)
            tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.on_neon))
        } else {
            tab.background = null
            tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_grey))
        }
    }

    // E : libérer
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
