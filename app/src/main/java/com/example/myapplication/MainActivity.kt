package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
class MainActivity : AppCompatActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
        val isAuthorized = prefs.getBoolean("isAuthorized", false)

        val editText1 = findViewById<EditText>(R.id.editTextText)
        val button = findViewById<Button>(R.id.button)

        if (isAuthorized)
        {
            startClickerActivity()
        }

        println(button)
        button.setOnClickListener {
            prefs.edit {
                val name = editText1.text.toString()

                putBoolean("isAuthorized", true)
                putString("user_name", name)
            }
            startClickerActivity()
        }
    }

    fun startClickerActivity()
    {
        startActivity(Intent(this, SetupActivity::class.java))
        finish()
    }
}