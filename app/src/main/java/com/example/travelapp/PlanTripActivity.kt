package com.example.travelapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PlanTripActivity : AppCompatActivity() {

    private lateinit var etDestination: EditText
    private lateinit var etStartDate: EditText
    private lateinit var etEndDate: EditText
    private lateinit var etBudget: EditText
    private lateinit var btnSaveTrip: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_plan_trip)

        etDestination = findViewById(R.id.etDestination)
        etStartDate = findViewById(R.id.etStartDate)
        etEndDate = findViewById(R.id.etEndDate)
        etBudget = findViewById(R.id.etBudget)
        btnSaveTrip = findViewById(R.id.btnSaveTrip)

        btnSaveTrip.setOnClickListener {

            val destination = etDestination.text.toString().trim()
            val startDate = etStartDate.text.toString().trim()
            val endDate = etEndDate.text.toString().trim()
            val budget = etBudget.text.toString().trim()

            if (destination.isEmpty() ||
                startDate.isEmpty() ||
                endDate.isEmpty() ||
                budget.isEmpty()
            ) {
                Toast.makeText(
                    this,
                    "Please fill all details",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val trip = Trip(
                destination = destination,
                startDate = startDate,
                endDate = endDate,
                budget = budget
            )

            CoroutineScope(Dispatchers.IO).launch {

                TripDatabase
                    .getDatabase(applicationContext)
                    .tripDao()
                    .insertTrip(trip)

                runOnUiThread {

                    Toast.makeText(
                        this@PlanTripActivity,
                        "Trip Saved Successfully!",
                        Toast.LENGTH_SHORT
                    ).show()

                    finish()
                }
            }
        }
    }
}