package com.fitzone.app.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.fitzone.app.R
import com.fitzone.app.data.ExerciseData
import com.fitzone.app.databinding.FragmentHomeBinding
import com.fitzone.app.databinding.ItemPhotoCardBinding

// Onglet Home : séance du jour, statistiques et 3 exercices recommandés
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        // A : bouton Start -> détails du 1er exercice
        binding.btnStart.setOnClickListener { ExerciseDetailActivity.open(requireContext(), 1) }


        binding.btnSeeAll.setOnClickListener { (activity as MainActivity).openTab(R.id.nav_workouts) }


        showCard(binding.card1, 7)
        showCard(binding.card2, 5)
        showCard(binding.card3, 9)
    }

    // D : remplit une carte avec un exercice
    private fun showCard(card: ItemPhotoCardBinding, exerciseId: Int) {
        val exercise = ExerciseData.byId(exerciseId)
        card.imgPhoto.setImageResource(exercise.photo)
        card.tvName.text = exercise.name
        card.tvMeta.text = "${exercise.sets} × ${exercise.reps}"
        card.root.setOnClickListener { ExerciseDetailActivity.open(requireContext(), exercise.id) }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
