package com.example.travelapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ExpenseActivity : AppCompatActivity() {

    private lateinit var etExpenseName: EditText
    private lateinit var etExpenseAmount: EditText
    private lateinit var etExpenseCategory: EditText
    private lateinit var btnAddExpense: Button
    private lateinit var tvTotalExpense: TextView

    private lateinit var tvFoodExpense: TextView
    private lateinit var tvHotelExpense: TextView
    private lateinit var tvTravelExpense: TextView
    private lateinit var tvOtherExpense: TextView

    private lateinit var listExpenses: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_expense)

        etExpenseName = findViewById(R.id.etExpenseName)
        etExpenseAmount = findViewById(R.id.etExpenseAmount)
        etExpenseCategory = findViewById(R.id.etExpenseCategory)
        btnAddExpense = findViewById(R.id.btnAddExpense)
        tvTotalExpense = findViewById(R.id.tvTotalExpense)

        tvFoodExpense = findViewById(R.id.tvFoodExpense)
        tvHotelExpense = findViewById(R.id.tvHotelExpense)
        tvTravelExpense = findViewById(R.id.tvTravelExpense)
        tvOtherExpense = findViewById(R.id.tvOtherExpense)

        listExpenses = findViewById(R.id.listExpenses)

        loadExpenses()

        btnAddExpense.setOnClickListener {

            val name =
                etExpenseName.text.toString().trim()

            val amountText =
                etExpenseAmount.text.toString().trim()

            val category =
                etExpenseCategory.text.toString().trim()

            if (name.isEmpty()) {
                etExpenseName.error = "Enter expense name"
                return@setOnClickListener
            }

            if (amountText.isEmpty()) {
                etExpenseAmount.error = "Enter amount"
                return@setOnClickListener
            }

            if (category.isEmpty()) {
                etExpenseCategory.error = "Enter category"
                return@setOnClickListener
            }

            val amount =
                amountText.toDoubleOrNull()

            if (amount == null || amount <= 0) {
                etExpenseAmount.error = "Enter valid amount"
                return@setOnClickListener
            }

            val expense = Expense(
                name = name,
                amount = amount,
                category = category
            )

            CoroutineScope(Dispatchers.IO).launch {

                TripDatabase
                    .getDatabase(applicationContext)
                    .expenseDao()
                    .insertExpense(expense)

                withContext(Dispatchers.Main) {

                    Toast.makeText(
                        this@ExpenseActivity,
                        "Expense saved successfully!",
                        Toast.LENGTH_SHORT
                    ).show()

                    etExpenseName.text.clear()
                    etExpenseAmount.text.clear()
                    etExpenseCategory.text.clear()

                    loadExpenses()
                }
            }
        }
    }

    private fun loadExpenses() {

        CoroutineScope(Dispatchers.IO).launch {

            val expenses =
                TripDatabase
                    .getDatabase(applicationContext)
                    .expenseDao()
                    .getAllExpenses()

            val total =
                TripDatabase
                    .getDatabase(applicationContext)
                    .expenseDao()
                    .getTotalExpense() ?: 0.0

            // Calculate category totals
            var foodTotal = 0.0
            var hotelTotal = 0.0
            var travelTotal = 0.0
            var otherTotal = 0.0

            for (expense in expenses) {

                when (expense.category.trim().lowercase()) {

                    "food" -> {
                        foodTotal += expense.amount
                    }

                    "hotel" -> {
                        hotelTotal += expense.amount
                    }

                    "travel" -> {
                        travelTotal += expense.amount
                    }

                    else -> {
                        otherTotal += expense.amount
                    }
                }
            }

            withContext(Dispatchers.Main) {

                tvTotalExpense.text =
                    "Total Expenses: ₹${String.format("%.2f", total)}"

                tvFoodExpense.text =
                    "🍔 Food: ₹${String.format("%.2f", foodTotal)}"

                tvHotelExpense.text =
                    "🏨 Hotel: ₹${String.format("%.2f", hotelTotal)}"

                tvTravelExpense.text =
                    "🚗 Travel: ₹${String.format("%.2f", travelTotal)}"

                tvOtherExpense.text =
                    "📦 Other: ₹${String.format("%.2f", otherTotal)}"

                val adapter = ExpenseAdapter(
                    this@ExpenseActivity,
                    expenses
                )

                listExpenses.adapter = adapter
            }
        }
    }

    fun deleteExpense(expense: Expense) {

        CoroutineScope(Dispatchers.IO).launch {

            TripDatabase
                .getDatabase(applicationContext)
                .expenseDao()
                .deleteExpense(expense)

            withContext(Dispatchers.Main) {

                Toast.makeText(
                    this@ExpenseActivity,
                    "Expense deleted",
                    Toast.LENGTH_SHORT
                ).show()

                loadExpenses()
            }
        }
    }
}