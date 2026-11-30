package com.fitzone.app.ui

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.fitzone.app.R
import com.fitzone.app.data.ExerciseData
import com.fitzone.app.databinding.FragmentScheduleBinding
import com.fitzone.app.databinding.ItemExerciseRowBinding

// Onglet Schedule : choisir un jour de la semaine et voir ses exercices
class ScheduleFragment : Fragment() {

    private var _binding: FragmentScheduleBinding? = null
    private val binding get() = _binding!!

    // A : les 7 jours de la semaine
    private val dayNames = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    private val dayNumbers = listOf(9, 10, 11, 12, 13, 14, 15)
    private val todayIndex = 2 //


    private val plans = listOf(
        listOf(1 to "07:00", 2 to "07:30"),
        listOf(5 to "18:00"),
        listOf(7 to "07:00", 8 to "07:20", 9 to "07:40"),
        listOf(),
        listOf(3 to "18:00", 4 to "18:30"),
        listOf(10 to "10:00"),
        listOf()
    )

    private val dayViews = mutableListOf<TextView>()


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentScheduleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        createDays()
        selectDay(todayIndex)

        // D : bouton Add workout
        binding.btnAdd.setOnClickListener {
            Toast.makeText(requireContext(), R.string.coming_soon, Toast.LENGTH_SHORT).show()
        }
    }


    private fun createDays() {
        val density = resources.displayMetrics.density
        for (i in dayNames.indices) {
            val day = TextView(requireContext())
            day.text = "${dayNames[i]}\n${dayNumbers[i]}"
            day.gravity = Gravity.CENTER
            day.textSize = 14f
            day.setLineSpacing(4 * density, 1f)
            day.setPadding(0, (12 * density).toInt(), 0, (12 * density).toInt())


            val params = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            params.marginStart = (3 * density).toInt()
            params.marginEnd = (3 * density).toInt()
            day.layoutParams = params

            day.setOnClickListener { selectDay(i) }
            binding.layoutDays.addView(day)
            dayViews.add(day)
        }
    }


    private fun selectDay(index: Int) {
        // jour choisi en blanc, les autres en gris
        for ((i, day) in dayViews.withIndex()) {
            if (i == index) {
                day.setBackgroundResource(R.drawable.bg_day_selected)
                day.setTextColor(ContextCompat.getColor(requireContext(), R.color.on_neon))
            } else {
                day.setBackgroundResource(R.drawable.bg_input)
                day.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_grey))
            }
        }

        binding.tvDayTitle.text =
            if (index == todayIndex) getString(R.string.today) else "${dayNames[index]} ${dayNumbers[index]}"


        binding.layoutPlans.removeAllViews()


        for ((exerciseId, time) in plans[index]) {
            val exercise = ExerciseData.byId(exerciseId)
            val row = ItemExerciseRowBinding.inflate(layoutInflater, binding.layoutPlans, false)
            row.imgPhoto.setImageResource(exercise.photo)
            row.tvName.text = exercise.name
            row.tvMeta.text = "${exercise.minutes} min · ${exercise.category}"
            row.tvLevel.text = time
            row.tvLevel.setTextColor(ContextCompat.getColor(requireContext(), R.color.neon))
            row.root.setOnClickListener { ExerciseDetailActivity.open(requireContext(), exercise.id) }
            binding.layoutPlans.addView(row.root)
        }


        binding.tvRestDay.visibility = if (plans[index].isEmpty()) View.VISIBLE else View.GONE
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        dayViews.clear()
    }
}
