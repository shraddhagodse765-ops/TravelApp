package com.example.travelapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeActivity : AppCompatActivity() {

    private lateinit var tvTripCount: TextView
    private lateinit var tvExpenseTotal: TextView
    private lateinit var tvMemoryCount: TextView

    private lateinit var btnPlanTrip: Button
    private lateinit var btnExplore: Button
    private lateinit var btnMyTrips: Button
    private lateinit var btnExpenses: Button
    private lateinit var btnTripMemories: Button
    private lateinit var btnProfile: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)

        tvTripCount = findViewById(R.id.tvTripCount)
        tvExpenseTotal = findViewById(R.id.tvExpenseTotal)
        tvMemoryCount = findViewById(R.id.tvMemoryCount)

        btnPlanTrip = findViewById(R.id.btnPlanTrip)
        btnExplore = findViewById(R.id.btnExplore)
        btnMyTrips = findViewById(R.id.btnMyTrips)
        btnExpenses = findViewById(R.id.btnExpenses)
        btnTripMemories = findViewById(R.id.btnTripMemories)
        btnProfile = findViewById(R.id.btnProfile)

        btnPlanTrip.setOnClickListener {
            startActivity(Intent(this, PlanTripActivity::class.java))
        }

        btnExplore.setOnClickListener {
            startActivity(Intent(this, ExploreActivity::class.java))
        }

        btnMyTrips.setOnClickListener {
            startActivity(Intent(this, MyTripsActivity::class.java))
        }

        btnExpenses.setOnClickListener {
            startActivity(Intent(this, ExpenseActivity::class.java))
        }

        btnTripMemories.setOnClickListener {
            startActivity(Intent(this, TripMemoriesActivity::class.java))
        }

        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        loadSummary()
    }

    override fun onResume() {
        super.onResume()

        if (::tvTripCount.isInitialized) {
            loadSummary()
        }
    }

    private fun loadSummary() {

        CoroutineScope(Dispatchers.IO).launch {

            val database =
                TripDatabase.getDatabase(applicationContext)

            val tripCount =
                database.tripDao().getTripCount()

            val memoryCount =
                database.memoryDao().getMemoryCount()

            val totalExpense =
                database.expenseDao().getTotalExpense() ?: 0.0

            withContext(Dispatchers.Main) {

                tvTripCount.text =
                    "🗺️ Total Trips: $tripCount"

                tvExpenseTotal.text =
                    "💰 Total Expenses: ₹${String.format("%.2f", totalExpense)}"

                tvMemoryCount.text =
                    "📸 Total Memories: $memoryCount"
            }
        }
    }
}