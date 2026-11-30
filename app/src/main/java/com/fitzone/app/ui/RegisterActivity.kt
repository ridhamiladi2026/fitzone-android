package com.fitzone.app.ui

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.fitzone.app.R
import com.fitzone.app.databinding.ActivityRegisterBinding

// Inscription : vérifie les champs puis ouvre l'application
class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btnBack.setOnClickListener { finish() }
        binding.btnGoLogin.setOnClickListener { finish() }


        binding.btnRegister.setOnClickListener { register() }
    }

    private fun register() {
        // C : récupérer les champs
        val name = binding.etName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()
        val confirm = binding.etConfirm.text.toString()

        // D : vérifier chaque champ dans l'ordre, on s'arrête à la 1ère erreur
        if (name.isEmpty()) {
            binding.etName.error = getString(R.string.error_name)
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.error = getString(R.string.error_email)
            return
        }
        if (password.length < 6) {
            binding.etPassword.error = getString(R.string.error_password)
            return
        }
        if (password != confirm) {
            binding.etConfirm.error = getString(R.string.error_confirm)
            return
        }
        if (!binding.cbTerms.isChecked) {
            Toast.makeText(this, R.string.error_terms, Toast.LENGTH_SHORT).show()
            return
        }

        // E : ouvrir l'application  (Login + Register sont fermés)
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }
}
