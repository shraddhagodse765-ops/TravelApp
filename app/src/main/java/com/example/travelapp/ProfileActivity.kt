package com.example.travelapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var etProfileName: EditText
    private lateinit var etProfileEmail: EditText
    private lateinit var etProfilePhone: EditText
    private lateinit var btnSaveProfile: Button
    private lateinit var tvProfileStatus: TextView
    private lateinit var btnLogout: Button

    private val preferencesName = "TravelAppProfile"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_profile)

        etProfileName = findViewById(R.id.etProfileName)
        etProfileEmail = findViewById(R.id.etProfileEmail)
        etProfilePhone = findViewById(R.id.etProfilePhone)

        btnSaveProfile = findViewById(R.id.btnSaveProfile)
        tvProfileStatus = findViewById(R.id.tvProfileStatus)
        btnLogout = findViewById(R.id.btnLogout)

        loadProfile()

        btnSaveProfile.setOnClickListener {

            val name = etProfileName.text.toString().trim()
            val email = etProfileEmail.text.toString().trim()
            val phone = etProfilePhone.text.toString().trim()

            if (name.isEmpty()) {
                etProfileName.error = "Enter your name"
                return@setOnClickListener
            }

            if (email.isEmpty()) {
                etProfileEmail.error = "Enter your email"
                return@setOnClickListener
            }

            if (phone.isEmpty()) {
                etProfilePhone.error = "Enter your phone number"
                return@setOnClickListener
            }

            val preferences = getSharedPreferences(
                preferencesName,
                MODE_PRIVATE
            )

            preferences.edit()
                .putString("name", name)
                .putString("email", email)
                .putString("phone", phone)
                .apply()

            tvProfileStatus.text = "Profile saved successfully!"

            Toast.makeText(
                this,
                "Profile saved successfully!",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnLogout.setOnClickListener {

            val intent = Intent(
                this,
                LoginActivity::class.java
            )

            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)

            finish()
        }
    }

    private fun loadProfile() {

        val preferences = getSharedPreferences(
            preferencesName,
            MODE_PRIVATE
        )

        val name = preferences.getString(
            "name",
            ""
        )

        val email = preferences.getString(
            "email",
            ""
        )

        val phone = preferences.getString(
            "phone",
            ""
        )

        etProfileName.setText(name)
        etProfileEmail.setText(email)
        etProfilePhone.setText(phone)
    }
}