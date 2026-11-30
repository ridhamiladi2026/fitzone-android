package com.fitzone.app.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.fitzone.app.R
import com.fitzone.app.databinding.ActivityOnboardingBinding

// Onboarding : 3 pages de présentation
class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding


    private val photos = listOf(R.drawable.photo_onboarding_1, R.drawable.photo_onboarding_2, R.drawable.photo_onboarding_3)
    private val titles = listOf(R.string.onboarding_title_1, R.string.onboarding_title_2, R.string.onboarding_title_3)
    private val texts = listOf(R.string.onboarding_text_1, R.string.onboarding_text_2, R.string.onboarding_text_3)

    // page actuelle : 0, 1 ou 2
    private var page = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // B : afficher la 1ère page
        showPage()

        // C : bouton Next -> page suivante
        binding.btnNext.setOnClickListener {
            if (page < photos.size - 1) {
                page++
                showPage()
            } else {
                openLogin()
            }
        }

        // D : bouton Skip -> Login directement
        binding.btnSkip.setOnClickListener { openLogin() }
    }

    // E : affiche la photo, le titre et le texte de la page actuelle
    private fun showPage() {
        binding.imgPhoto.setImageResource(photos[page])
        binding.tvTitle.setText(titles[page])
        binding.tvText.setText(texts[page])


        val dots = listOf(binding.dot1, binding.dot2, binding.dot3)
        dots.forEachIndexed { index, dot ->
            dot.setBackgroundResource(if (index == page) R.drawable.bg_dot_on else R.drawable.bg_dot_off)
        }


        val lastPage = page == photos.size - 1
        binding.btnNext.setText(if (lastPage) R.string.get_started else R.string.next)
    }


    private fun openLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
