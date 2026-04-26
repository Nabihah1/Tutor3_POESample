package com.example.tutor3_poesample

import Data.database.AppDatabase
import android.app.DatePickerDialog
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.tutor3_poesample.data.Expense
import com.example.tutor3_poesample.data.MonthlyGoal
import kotlinx.coroutines.launch

class Expenses : AppCompatActivity() {

    //global declarations
    private lateinit var etCategory: EditText
    private lateinit var etAmount: EditText
    private lateinit var etDate: EditText
    private lateinit var etDescription: EditText
    private lateinit var btnPhoto: Button
    private lateinit var btnSaveExpense: Button
    private lateinit var etMinGoal: EditText
    private lateinit var etMaxGoal: EditText
    private lateinit var btnSaveGoals: Button

    private lateinit var db: AppDatabase

    private var selectedPhotoUri: String? = null
    // nullable, because the assignment rubric says adding a pic is optional


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_expenses)

        db = AppDatabase.getDatabase(this)

        //typecasting
        etCategory = findViewById(R.id.etCategory)
        etAmount = findViewById(R.id.etAmount)
        etDate = findViewById(R.id.etDate)
        etDescription = findViewById(R.id.etDescription)
        btnPhoto = findViewById(R.id.btnPhoto)
        btnSaveExpense = findViewById(R.id.btnSaveExpense)
        etMinGoal = findViewById(R.id.etMinGoal)
        etMaxGoal = findViewById(R.id.etMaxGoal)
        btnSaveGoals = findViewById(R.id.btnSaveGoals)

        etDate.setOnClickListener {
            showDatePicker()
        }

        btnPhoto.setOnClickListener {

        }

        btnSaveExpense.setOnClickListener {
            saveExpenses()
        }

        btnSaveGoals.setOnClickListener {
            saveGoals()
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun saveExpenses() {
        val category = etCategory.text.toString().trim()
        val amountText = etAmount.text.toString().trim()
        val date = etDate.text.toString().trim()
        val description = etDescription.text.toString().trim()


        //validation checks
        if (category.isEmpty() || amountText.isEmpty() || date.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show()
            return
        }

        val amount = amountText.toDoubleOrNull()

        if (amount == null) {
            Toast.makeText(this, "Please enter a valid amount", Toast.LENGTH_SHORT).show()
            return
        }

        //storing the users input (from the edit texts)
        //takes it to the database to be saved
        val expense = Expense(
            category = category,
            amount = amount,
            date = date,
            description = description,
            photoUrl = selectedPhotoUri
        )

        lifecycleScope.launch {
            db.expenseDao().insertExpense(expense)

            runOnUiThread {
                Toast.makeText(this@Expenses, "Expense saved successfully", Toast.LENGTH_SHORT)
                    .show()

                etCategory.text.clear()
                etAmount.text.clear()
                etDate.text.clear()
                etDescription.text.clear()
                selectedPhotoUri = null

            }
        }


    }


    private fun saveGoals() {
        val minText = etMinGoal.text.toString().trim()
        val maxText = etMaxGoal.text.toString().trim()

        if (minText.isEmpty() || maxText.isEmpty()) {
            Toast.makeText(this, "Please enter both minimum and maximum goals", Toast.LENGTH_SHORT).show()
            return
        }

        val minGoal = minText.toDoubleOrNull()
        val maxGoal = maxText.toDoubleOrNull()

        if (minGoal == null || maxGoal == null) {
            Toast.makeText(this, "Please enter valid amounts", Toast.LENGTH_SHORT).show()
            return
        }

        if (minGoal > maxGoal) {
            Toast.makeText(
                this,"Minimum goal cannot be greater than maximum goal",Toast.LENGTH_SHORT).show()
        }

        lifecycleScope.launch {
            val existingGoal = db.monthlyGoalDao().getGoal()

            if (existingGoal == null) {
                val newGoal = MonthlyGoal(
                    minGoal = minGoal,
                    maxGoal = maxGoal
                )
                db.monthlyGoalDao().insertGoal(newGoal)
            } else {
                val updatedGoal = existingGoal.copy(
                    minGoal = minGoal,
                    maxGoal = maxGoal
                )

                db.monthlyGoalDao().updateGoal(updatedGoal)
            }

            runOnUiThread {
                Toast.makeText(this@Expenses, "Goals saved successfully", Toast.LENGTH_SHORT).show()
                etMinGoal.text.clear()
                etMaxGoal.text.clear()
            }
        }
    }


    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)


        val datePickerDialog = DatePickerDialog(
            this, { _, selectedYear, selectedMonth, selectedDay ->
                val formattedMonth = String.format("%02d", selectedMonth + 1)
                val formattedDay = String.format("%02d", selectedDay)

                val selectedDate = "$selectedYear-$formattedMonth-$formattedDay"
                etDate.setText(selectedDate)

            },
            year,
            month,
            day
        )
        datePickerDialog.show()
    }
}

