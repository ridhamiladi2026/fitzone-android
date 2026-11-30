package com.fitzone.app.ui

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.fitzone.app.R
import com.fitzone.app.databinding.ActivityLoginBinding

// Connexion : email valide + mot de passe
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btnLogin.setOnClickListener { login() }


        binding.btnCreateAccount.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }


        binding.btnForgot.setOnClickListener {
            Toast.makeText(this, R.string.reset_sent, Toast.LENGTH_SHORT).show()
        }
    }

    private fun login() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()


        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.error = getString(R.string.error_email)
            return
        }


        if (password.length < 6) {
            binding.etPassword.error = getString(R.string.error_password)
            return
        }


        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
