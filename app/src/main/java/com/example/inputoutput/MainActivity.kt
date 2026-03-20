package com.example.inputoutput

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // get the button using the id we set on the user interface
        val clickMeButton = findViewById<Button>(R.id.clickMEButton)



        // get the text view and edit text
        val welcomeTextView =
            findViewById<TextView>(R.id.textView)
        val nameEditText = findViewById<EditText>(R.id.editTextText)



        // add code to the button that happens when it is clicked
        clickMeButton?.setOnClickListener {
            welcomeTextView.text = "Hello, ${nameEditText.text}!"


        // get the switch that turns on the French greeting
        val frenchSwitch = findViewById<Switch>(R.id.frenchSwitch)

        // add code to the button that happens when it is clicked
            clickMeButton.setOnClickListener {
                var greeting: String
                if (frenchSwitch.isChecked) {
                    greeting = "Bonjour, ${nameEditText.text}!"
                } else {
                    greeting = "Greetings, ${nameEditText.text}!"
                }
                welcomeTextView.text = greeting
            }



        // add code to the button that happen when it is clicked
            clickMeButton.setOnClickListener {
                Toast.makeText(this@MainActivity,
                    "Button Clicked", Toast.LENGTH_LONG).show()
            }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
