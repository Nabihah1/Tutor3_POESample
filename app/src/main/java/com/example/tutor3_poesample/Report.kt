@file:Suppress("CanBeVal")

package com.example.tutor3_poesample

import Data.database.AppDatabase
import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class Report : AppCompatActivity() {

    private lateinit var etdStart: EditText
    private lateinit var etdEnd: EditText
    private lateinit var btnFilterExp: Button
    private lateinit var tvTotal: TextView
    private lateinit var tvAllExpenses: TextView

    private lateinit var db: AppDatabase


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_report)

        db = AppDatabase.getDatabase(this)

        etdStart = findViewById(R.id.etdStart)
        etdEnd = findViewById(R.id.etdEnd)
        btnFilterExp = findViewById(R.id.btnFilterExp)
        tvTotal = findViewById(R.id.tvTotal)
        tvAllExpenses = findViewById(R.id.tvAllExpenses)

        etdStart.setOnClickListener {
            showStartDatePicker()
        }

        etdEnd.setOnClickListener {
            showEndDatePicker()
        }

        btnFilterExp.setOnClickListener {
            filterExpenses()
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }


    @SuppressLint("SetTextI18n")
    private fun filterExpenses() {

        val startDate = etdStart.text.toString()
        val endDate = etdEnd.text.toString()

        if (startDate.isEmpty() || endDate.isEmpty()) {
            Toast.makeText(this, "please enter both start and end dates", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            val filteredExpenses = db.expenseDao().getExpenseBetweenDates(startDate, endDate)
            if (filteredExpenses.isEmpty()) {

                runOnUiThread {
                    tvTotal.text = "no expenses found for the selected period"
                    tvAllExpenses.text = ""
                }
            }
        }
    }



    @SuppressLint("SetTextI18n")
    private fun showStartDatePicker() {

        val startDate = etdStart.text.toString()
        val endDate = etdEnd.text.toString()

        if (startDate.isEmpty() || endDate.isEmpty()) {
            Toast.makeText(this, "please enter both start and end dates", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            val filteredExpenses = db.expenseDao().getExpenseBetweenDates(startDate, endDate)
            if (filteredExpenses.isEmpty()) {

                runOnUiThread {
                    tvTotal.text = "no expenses found for the selected period"
                    tvAllExpenses.text = "Total: R0.00"


                }
                return@launch
            }
            var resultsText = " "
            var totalAmount = 0.0

            for (expense in filteredExpenses) {
                resultsText += "Category: ${expense.category}\n"
                resultsText += "Amount: ${expense.amount}\n"
                resultsText += "Date: ${expense.amount}\n"
                resultsText += "Description: ${expense.amount}\n"

            }
            tvTotal.text = resultsText
            tvAllExpenses.text = "Total: R%.2f".format(totalAmount)

        }
    }

    @SuppressLint("SetTextI18n")
    private fun showEndDatePicker() {
        val startDate = etdStart.text.toString()
        val endDate = etdEnd.text.toString()

        if (startDate.isEmpty() || endDate.isEmpty()) {
            Toast.makeText(this, "please enter both start and end dates", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            val filteredExpenses = db.expenseDao().getExpenseBetweenDates(startDate, endDate)
            if (filteredExpenses.isEmpty()) {

                runOnUiThread {
                    tvTotal.text = "no expenses found for the selected period"
                    tvAllExpenses.text = "Total: R0.00"


                }
                return@launch
            }
            var resultsText = " "
            var totalAmount = 0.0

            for (expense in filteredExpenses) {
                resultsText += "Category: ${expense.category}\n"
                resultsText += "Amount: ${expense.amount}\n"
                resultsText += "Date: ${expense.amount}\n"
                resultsText += "Description: ${expense.amount}\n"

            }
            tvTotal.text = resultsText
            tvAllExpenses.text = "Total: R%.2f".format(totalAmount)

        }
    }
}
