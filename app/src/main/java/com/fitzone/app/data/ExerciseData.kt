package com.fitzone.app.data

import com.fitzone.app.R

// Données statiques : 10 exercices (la base de données viendra dans une prochaine étape)
object ExerciseData {

    // A : la liste des 10 exercices
    val exercises = listOf(
        Exercise(
            1, "Bench Press", "Chest", "Intermediate", R.drawable.photo_ex_01,
            sets = 4, reps = "10", rest = "90s", minutes = 12,
            muscles = listOf("Pectorals", "Triceps", "Shoulders"),
            steps = listOf(
                "Lie on the bench with your eyes under the bar.",
                "Grip the bar a little wider than your shoulders.",
                "Lower the bar slowly to the middle of your chest.",
                "Push it back up until your arms are straight."
            )
        ),
        Exercise(
            2, "Push-Ups", "Chest", "Beginner", R.drawable.photo_ex_02,
            sets = 3, reps = "15", rest = "60s", minutes = 8,
            muscles = listOf("Pectorals", "Triceps", "Core"),
            steps = listOf(
                "Start in a plank with your hands under your shoulders.",
                "Keep your body straight from head to heels.",
                "Lower your chest close to the floor.",
                "Push back up and repeat."
            )
        ),
        Exercise(
            3, "Bent-Over Row", "Back", "Intermediate", R.drawable.photo_ex_04,
            sets = 4, reps = "10", rest = "90s", minutes = 12,
            muscles = listOf("Lats", "Rhomboids", "Biceps"),
            steps = listOf(
                "Hold the dumbbells and lean forward from the hips.",
                "Keep your back flat.",
                "Pull the weights up to your ribs.",
                "Lower them slowly and repeat."
            )
        ),
        Exercise(
            4, "Pull-Ups", "Back", "Advanced", R.drawable.photo_ex_06,
            sets = 4, reps = "8", rest = "2 min", minutes = 12,
            muscles = listOf("Lats", "Biceps"),
            steps = listOf(
                "Hang from the bar with your hands wider than your shoulders.",
                "Pull yourself up until your chin is over the bar.",
                "Lower yourself slowly all the way down."
            )
        ),
        Exercise(
            5, "Squats", "Legs", "Beginner", R.drawable.photo_ex_07,
            sets = 3, reps = "15", rest = "60s", minutes = 10,
            muscles = listOf("Quads", "Glutes"),
            steps = listOf(
                "Stand with your feet shoulder-width apart.",
                "Push your hips back and bend your knees.",
                "Go down until your thighs are parallel to the floor.",
                "Push through your heels to stand up."
            )
        ),
        Exercise(
            6, "Romanian Deadlift", "Legs", "Advanced", R.drawable.photo_ex_09,
            sets = 4, reps = "10", rest = "90s", minutes = 12,
            muscles = listOf("Hamstrings", "Glutes", "Lower back"),
            steps = listOf(
                "Hold the weights in front of your thighs.",
                "Lean forward from the hips, back flat.",
                "Stop when you feel a stretch in your hamstrings.",
                "Squeeze your glutes to stand up."
            )
        ),
        Exercise(
            7, "Overhead Press", "Shoulders", "Intermediate", R.drawable.photo_ex_10,
            sets = 4, reps = "10", rest = "90s", minutes = 12,
            muscles = listOf("Shoulders", "Triceps"),
            steps = listOf(
                "Hold the weights at shoulder height.",
                "Press them straight up over your head.",
                "Lower them back to your shoulders."
            )
        ),
        Exercise(
            8, "Bicep Curls", "Arms", "Beginner", R.drawable.photo_ex_13,
            sets = 3, reps = "12", rest = "60s", minutes = 8,
            muscles = listOf("Biceps", "Forearms"),
            steps = listOf(
                "Hold the weights with your palms facing forward.",
                "Keep your elbows close to your body.",
                "Curl the weights up to your shoulders.",
                "Lower them slowly."
            )
        ),
        Exercise(
            9, "Plank", "Abs", "Beginner", R.drawable.photo_ex_16,
            sets = 3, reps = "45s", rest = "30s", minutes = 5,
            muscles = listOf("Core", "Shoulders"),
            steps = listOf(
                "Rest on your forearms, elbows under your shoulders.",
                "Lift your hips so your body is straight.",
                "Hold the position and breathe normally."
            )
        ),
        Exercise(
            10, "Battle Ropes", "Cardio", "Beginner", R.drawable.photo_ex_19,
            sets = 4, reps = "30s", rest = "30s", minutes = 6,
            muscles = listOf("Shoulders", "Arms", "Core"),
            steps = listOf(
                "Hold one rope end in each hand.",
                "Bend your knees slightly.",
                "Move your arms up and down quickly to make waves."
            )
        )
    )

    // B : retourne l'exercice qui a cet id
    fun byId(id: Int): Exercise = exercises.first { it.id == id }

    // C : filtre par catégorie ("All" -> tous les exercices)
    fun byCategory(category: String): List<Exercise> =
        if (category == "All") exercises else exercises.filter { it.category == category }
}
