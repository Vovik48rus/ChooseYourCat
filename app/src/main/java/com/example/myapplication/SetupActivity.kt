package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit

class SetupActivity : AppCompatActivity() {

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_setup)

        val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)

        val spinner = findViewById<Spinner>(R.id.catSpinner)
        val nameInput = findViewById<EditText>(R.id.nameInput)
        val startButton = findViewById<Button>(R.id.startButton)
        val textView = findViewById<TextView>(R.id.textView2)

        val catTypes = listOf("black", "white", "orange")
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, catTypes)

        nameInput.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                startButton.visibility = if (!s.isNullOrEmpty()) View.VISIBLE else View.GONE
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        textView.text = "Hello, ${prefs.getString("user_name", "Guest")} !"

        startButton.setOnClickListener {
            prefs.edit {

                val catType = spinner.selectedItem.toString()
                val catName = nameInput.text.toString()

                putString("catType", catType)
                putString("catName", catName)
            }

            startActivity(Intent(this, ClickerActivity::class.java))
            finish()
        }
    }
}
