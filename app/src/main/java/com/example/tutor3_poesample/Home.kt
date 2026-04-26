package com.example.tutor3_poesample

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Home : AppCompatActivity() {

    //global declarations
    private lateinit var btnExpense: Button
    private lateinit var btnReports: Button
    private lateinit var btnLogout: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        //type casting
        btnExpense = findViewById(R.id.btnExpense)
        btnReports = findViewById(R.id.btnReports)
        btnLogout = findViewById(R.id.btnLogout)

        //doing the code in the OnCreate() method because its not too much code
        btnExpense.setOnClickListener {
            Toast.makeText(this,"Open the expense screen", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, Expenses::class.java)
                          //made an empty views activity for Expenses
            startActivity(intent)
        }

        btnReports.setOnClickListener {
            Toast.makeText(this,"Open the reports screen", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, Report::class.java)
                                   //made an empty views activity for Reports
            startActivity(intent)
        }

        btnLogout.setOnClickListener {
            Toast.makeText(this,"Logging you out!", Toast.LENGTH_SHORT).show()

        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}