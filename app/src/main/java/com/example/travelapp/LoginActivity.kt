package com.example.travelapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvLoginMessage: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvLoginMessage = findViewById(R.id.tvLoginMessage)

        btnLogin.setOnClickListener {

            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (username.isEmpty()) {

                etUsername.error = "Enter username or email"
                return@setOnClickListener
            }

            if (password.isEmpty()) {

                etPassword.error = "Enter password"
                return@setOnClickListener
            }

            if (password.length < 4) {

                etPassword.error = "Password must contain at least 4 characters"
                return@setOnClickListener
            }

            tvLoginMessage.text = "Login successful!"

            Toast.makeText(
                this,
                "Welcome, $username!",
                Toast.LENGTH_SHORT
            ).show()

            val intent = Intent(
                this,
                HomeActivity::class.java
            )

            startActivity(intent)

            finish()
        }
    }
}