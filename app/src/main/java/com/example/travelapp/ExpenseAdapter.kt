package com.example.travelapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.TextView

class ExpenseAdapter(
    private val activity: ExpenseActivity,
    private val expenses: List<Expense>
) : ArrayAdapter<Expense>(
    activity,
    R.layout.item_expense,
    expenses
) {

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val view = convertView ?: LayoutInflater
            .from(activity)
            .inflate(
                R.layout.item_expense,
                parent,
                false
            )

        val tvExpenseName =
            view.findViewById<TextView>(
                R.id.tvExpenseName
            )

        val tvExpenseDetails =
            view.findViewById<TextView>(
                R.id.tvExpenseDetails
            )

        val btnDeleteExpense =
            view.findViewById<Button>(
                R.id.btnDeleteExpense
            )

        val expense = expenses[position]

        tvExpenseName.text =
            expense.name

        tvExpenseDetails.text =
            "₹${expense.amount}\nCategory: ${expense.category}"

        btnDeleteExpense.setOnClickListener {

            activity.deleteExpense(expense)
        }

        return view
    }
}