package com.example.tutor3_poesample

import Data.database.AppDatabase
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    //global declarations
    private lateinit var etName: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var btnRegister: Button

    private lateinit var db: AppDatabase


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // room database
        db = AppDatabase.getDatabase(this)

        //typecasting
        etName = findViewById(R.id.etName)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnRegister = findViewById(R.id.btnRegister)

        btnLogin.setOnClickListener {
            loginUser()
        }

        btnRegister.setOnClickListener {
            //navigate user to the register page
            val intent = Intent(this, Register::class.java)
            startActivity(intent )
        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun loginUser(){
        //collect info that the user put in i.e. their username and password
        val username = etName.text.toString().trim()
        val password = etPassword.text.toString().trim()

        //validation checks
        if(username.isEmpty() || password.isEmpty()){
            Toast.makeText(this, "Please enter both username and password", Toast.LENGTH_SHORT).show()
        }

        // checks if the entered input (name and password) match the one in the database
        lifecycleScope.launch {
            //checks if user exists with matching username and password
            val foundUser = db.userDao().loginUser(username, password)

            runOnUiThread {
                if(foundUser != null){
                    // if the user is found -> login successful
                    Toast.makeText(this@MainActivity,"Login Successful", Toast.LENGTH_SHORT).show()

                    // if login successful, navigate user to home page
                    openHomePage(foundUser.username)
                } else{
                    // if the user is not found then login failed
                    Toast.makeText(this@MainActivity,"Invalid username or password. Please try again", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }


    private fun openHomePage(username: String){
        val intent = Intent(this, Home::class.java)
        startActivity(intent)
        finish()
    }
}

