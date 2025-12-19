package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit

class ClickerActivity : AppCompatActivity() {

    private lateinit var prefs: android.content.SharedPreferences
    private var counter = 0
    private var counterKey = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clicker)

        prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)

        val catType = prefs.getString("catType", "black")!!
        val catName = prefs.getString("catName", "Cat")!!

        counterKey = "counter_${catType}_${catName}"
        counter = prefs.getInt(counterKey, 0)

        val catImage = findViewById<ImageView>(R.id.catImage)
        val nameView = findViewById<TextView>(R.id.catName)
        val counterView = findViewById<TextView>(R.id.counterView)
        val clickButton = findViewById<Button>(R.id.clickButton)

        val imageRes = when (catType) {
            "black" -> R.mipmap.black_cat
            "white" -> R.mipmap.white_cat
            "orange" -> R.mipmap.orange_cat
            else -> R.mipmap.black_cat
        }

        catImage.setImageResource(imageRes)
        nameView.text = catName
        counterView.text = counter.toString()

        clickButton.setOnClickListener {
            counter++
            counterView.text = counter.toString()
            prefs.edit { putInt(counterKey, counter) }
        }
    }
}
