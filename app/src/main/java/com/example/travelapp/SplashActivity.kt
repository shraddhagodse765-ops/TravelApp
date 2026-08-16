package com.example.travelapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_splash)

        val getStartedBtn =
            findViewById<Button>(R.id.getStartedBtn)

        getStartedBtn.setOnClickListener {

            val intent = Intent(
                this@SplashActivity,
                LoginActivity::class.java
            )

            startActivity(intent)

            finish()
        }
    }
}