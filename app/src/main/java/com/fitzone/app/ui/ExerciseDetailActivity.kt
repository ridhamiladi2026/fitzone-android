package com.fitzone.app.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.fitzone.app.R
import com.fitzone.app.data.ExerciseData
import com.fitzone.app.databinding.ActivityExerciseDetailBinding

// Détails d'un exercice : l'id arrive avec l'Intent
class ExerciseDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityExerciseDetailBinding
    private var isFavorite = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityExerciseDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // A : lire l'id envoyé avec putExtra
        val id = intent.getIntExtra(EXTRA_ID, 1)
        val exercise = ExerciseData.byId(id)


        binding.imgPhoto.setImageResource(exercise.photo)
        binding.tvCategory.text = "${exercise.category} · ${exercise.level}"
        binding.tvName.text = exercise.name
        binding.tvSets.text = exercise.sets.toString()
        binding.tvReps.text = exercise.reps
        binding.tvRest.text = exercise.rest
        binding.tvMuscles.text = exercise.muscles.joinToString("  ·  ")


        for ((index, step) in exercise.steps.withIndex()) {
            val tv = TextView(this)
            tv.text = "${index + 1}.  $step"
            tv.setTextAppearance(R.style.BodyText)
            tv.setPadding(0, 0, 0, (10 * resources.displayMetrics.density).toInt())
            binding.layoutSteps.addView(tv)
        }


        binding.btnBack.setOnClickListener { finish() }


        binding.btnFavorite.setOnClickListener {
            isFavorite = !isFavorite
            if (isFavorite) {
                binding.btnFavorite.setImageResource(R.drawable.ic_heart)
                binding.btnFavorite.setColorFilter(ContextCompat.getColor(this, R.color.neon))
            } else {
                binding.btnFavorite.setImageResource(R.drawable.ic_heart_outline)
                binding.btnFavorite.setColorFilter(ContextCompat.getColor(this, R.color.text_white))
            }
        }


        binding.btnStart.setOnClickListener {
            Toast.makeText(this, R.string.exercise_started, Toast.LENGTH_SHORT).show()
        }
    }


    companion object {
        const val EXTRA_ID = "exercise_id"

        // ouvre cet écran pour l'exercice demandé
        fun open(context: Context, exerciseId: Int) {
            val intent = Intent(context, ExerciseDetailActivity::class.java)
            intent.putExtra(EXTRA_ID, exerciseId)
            context.startActivity(intent)
        }
    }
}
