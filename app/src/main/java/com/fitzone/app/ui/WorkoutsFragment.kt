package com.fitzone.app.ui

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.fitzone.app.R
import com.fitzone.app.data.ExerciseData
import com.fitzone.app.databinding.FragmentWorkoutsBinding

// Onglet Workouts : filtre par catégorie + liste des exercices (RecyclerView)
class WorkoutsFragment : Fragment() {

    private var _binding: FragmentWorkoutsBinding? = null
    private val binding get() = _binding!!


    private val categories = listOf("All", "Chest", "Back", "Legs", "Shoulders", "Arms", "Abs", "Cardio")

    private val pills = mutableListOf<TextView>()
    private lateinit var adapter: ExerciseAdapter


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentWorkoutsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        // A : RecyclerView -> 1 colonne sur téléphone, 2 sur tablette (values-sw600dp/integers.xml)
        val columns = resources.getInteger(R.integer.exercise_columns)
        binding.recyclerExercises.layoutManager = GridLayoutManager(requireContext(), columns)


        adapter = ExerciseAdapter(ExerciseData.exercises) { exercise ->
            ExerciseDetailActivity.open(requireContext(), exercise.id)
        }
        binding.recyclerExercises.adapter = adapter


        binding.btnStartWorkout.setOnClickListener { ExerciseDetailActivity.open(requireContext(), 10) }


        createPills()
        selectCategory(0)
    }


    private fun createPills() {
        val density = resources.displayMetrics.density // pour convertir dp -> pixels
        for ((index, name) in categories.withIndex()) {
            val pill = TextView(requireContext())
            pill.text = name
            pill.gravity = Gravity.CENTER
            pill.textSize = 14f
            pill.setPadding((18 * density).toInt(), (10 * density).toInt(), (18 * density).toInt(), (10 * density).toInt())

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.marginEnd = (8 * density).toInt()
            pill.layoutParams = params

            pill.setOnClickListener { selectCategory(index) }
            binding.layoutCategories.addView(pill)
            pills.add(pill)
        }
    }


    private fun selectCategory(index: Int) {
        for ((i, pill) in pills.withIndex()) {
            if (i == index) {
                pill.setBackgroundResource(R.drawable.bg_pill_selected)
                pill.setTextColor(ContextCompat.getColor(requireContext(), R.color.on_neon))
            } else {
                pill.setBackgroundResource(R.drawable.bg_pill)
                pill.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_grey))
            }
        }


        val list = ExerciseData.byCategory(categories[index])
        adapter.updateList(list)
        binding.tvCount.text = "${list.size} exercises"
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        pills.clear()
    }
}
