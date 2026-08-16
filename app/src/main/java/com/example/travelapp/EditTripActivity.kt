package com.example.travelapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EditTripActivity : AppCompatActivity() {

    private lateinit var etEditDestination: EditText
    private lateinit var etEditStartDate: EditText
    private lateinit var etEditEndDate: EditText
    private lateinit var etEditBudget: EditText
    private lateinit var btnUpdateTrip: Button

    private var tripId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_edit_trip)

        etEditDestination =
            findViewById(R.id.etEditDestination)

        etEditStartDate =
            findViewById(R.id.etEditStartDate)

        etEditEndDate =
            findViewById(R.id.etEditEndDate)

        etEditBudget =
            findViewById(R.id.etEditBudget)

        btnUpdateTrip =
            findViewById(R.id.btnUpdateTrip)

        // Get existing trip information
        tripId = intent.getIntExtra(
            "tripId",
            0
        )

        etEditDestination.setText(
            intent.getStringExtra("destination") ?: ""
        )

        etEditStartDate.setText(
            intent.getStringExtra("startDate") ?: ""
        )

        etEditEndDate.setText(
            intent.getStringExtra("endDate") ?: ""
        )

        etEditBudget.setText(
            intent.getStringExtra("budget") ?: ""
        )

        btnUpdateTrip.setOnClickListener {

            updateTrip()
        }
    }

    private fun updateTrip() {

        val destination =
            etEditDestination.text.toString().trim()

        val startDate =
            etEditStartDate.text.toString().trim()

        val endDate =
            etEditEndDate.text.toString().trim()

        val budget =
            etEditBudget.text.toString().trim()

        if (destination.isEmpty()) {

            etEditDestination.error =
                "Enter destination"

            return
        }

        if (startDate.isEmpty()) {

            etEditStartDate.error =
                "Enter start date"

            return
        }

        if (endDate.isEmpty()) {

            etEditEndDate.error =
                "Enter end date"

            return
        }

        if (budget.isEmpty()) {

            etEditBudget.error =
                "Enter budget"

            return
        }

        val updatedTrip = Trip(
            id = tripId,
            destination = destination,
            startDate = startDate,
            endDate = endDate,
            budget = budget
        )

        CoroutineScope(Dispatchers.IO).launch {

            TripDatabase
                .getDatabase(applicationContext)
                .tripDao()
                .updateTrip(updatedTrip)

            withContext(Dispatchers.Main) {

                Toast.makeText(
                    this@EditTripActivity,
                    "Trip updated successfully!",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            }
        }
    }
}