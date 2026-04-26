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
import com.example.tutor3_poesample.data.User
import kotlinx.coroutines.launch

class Register : AppCompatActivity() {

    //global declarations
    //These variables are declared globally so we can use them in multiple functions

    private lateinit var etRegisterUsername: EditText
    private lateinit var etRegisterPassword: EditText
    private lateinit var etRegisterConfirmPassword: EditText
    private lateinit var registerBtn: Button
    private lateinit var RegisterBtn2: Button
    private lateinit var db: AppDatabase


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        // all type-casting must be done under here
        //type casting (connecting the XML document to kotlin )
        etRegisterUsername = findViewById(R.id.etRegisterUsername)
        etRegisterPassword = findViewById(R.id.etRegisterPassword)
        etRegisterConfirmPassword = findViewById(R.id.etRegisterConfirmPassword)
        registerBtn = findViewById(R.id.registerBtn)
        RegisterBtn2 = findViewById(R.id.RegisterBtn2)


        //initialize the database
        db = AppDatabase.getDatabase(this)  // initializing the database

        addDefaultUser() // function to add a default user


        // button click event
        // when the user clicks the register button, it will activate the code within
        registerBtn.setOnClickListener {
            registerUser()
        }
        //button for when the users already have an account
        RegisterBtn2.setOnClickListener {
            openLoginScreen()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


    private fun registerUser() {

        //get text from input fields and remove extra spaces
        // android studio doesn't accept raw data, so we need to convert it
        val username = etRegisterUsername.text.toString().trim()
        val password = etRegisterPassword.text.toString().trim()
        val confirmPassword = etRegisterConfirmPassword.text.toString().trim()

        //validation to check if fields are empty
        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return // stops function if validation fails
        }


        //checks if passwords match
        if (password != confirmPassword) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
        }

        //database operation
        // lifecycleScope.launch runs code in the background

        lifecycleScope.launch {
            //checks first to see if the user already exists in the database
            val existingUser = db.userDao().getUserByUsername(username)

            if (existingUser != null) {
                // if user exists, shows message on screen
                runOnUiThread {
                    Toast.makeText(this@Register, "Username already exists", Toast.LENGTH_SHORT)
                        .show()
                }
            } else {
                // if user does not exist, create a new user object
                val newUser = User(
                    username = username,
                    password = password
                )

                //insert new user into the database
                db.userDao().insertUser(newUser)

                //show success message and move to the login screen
                runOnUiThread {
                    Toast.makeText(this@Register, "Register successful", Toast.LENGTH_SHORT).show()

                    clearFields()
                    openLoginScreen()
                }
            }

        }

    }

    //Creating a function for the admin
    //ensures that there is always an admin user
    private fun addDefaultUser() {
        lifecycleScope.launch {
            //check if admin already exists
            val existingUser = db.userDao().getUserByUsername("admin")
            if (existingUser == null) {
                // if not, insert the default admin
                User(username = "admin", password = "1234")
            }
        }
    }

    private fun openLoginScreen() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
            finish() // closes the current screen so user can not go back

    }

    private fun clearFields() {

    }


}



