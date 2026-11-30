package com.fitzone.app.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.fitzone.app.R
import com.fitzone.app.data.Exercise
import com.fitzone.app.databinding.ItemExerciseRowBinding

// Adapter du RecyclerView : fait le lien entre la liste d'exercices et l'affichage
class ExerciseAdapter(
    private var exercises: List<Exercise>,
    private val onClick: (Exercise) -> Unit
) : RecyclerView.Adapter<ExerciseAdapter.ExerciseViewHolder>() {

    // A : ViewHolder -> garde les vues d'une ligne
    class ExerciseViewHolder(val binding: ItemExerciseRowBinding) : RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExerciseViewHolder {
        val binding = ItemExerciseRowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ExerciseViewHolder(binding)
    }

    // C : remplir la ligne n° position avec un exercice
    override fun onBindViewHolder(holder: ExerciseViewHolder, position: Int) {
        val exercise = exercises[position]
        val b = holder.binding
        b.imgPhoto.setImageResource(exercise.photo)
        b.tvName.text = exercise.name
        b.tvMeta.text = "${exercise.category} · ${exercise.sets} × ${exercise.reps} · ${exercise.minutes} min"
        b.tvLevel.text = exercise.level


        val color = when (exercise.level) {
            "Beginner" -> R.color.level_easy
            "Intermediate" -> R.color.level_medium
            else -> R.color.level_hard
        }
        b.tvLevel.setTextColor(ContextCompat.getColor(b.root.context, color))


        b.root.setOnClickListener { onClick(exercise) }
    }


    override fun getItemCount() = exercises.size


    fun updateList(newList: List<Exercise>) {
        exercises = newList
        notifyDataSetChanged()
    }
}
