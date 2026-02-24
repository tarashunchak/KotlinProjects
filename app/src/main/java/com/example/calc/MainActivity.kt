package com.example.calc

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvDisplay = findViewById<TextView>(R.id.tvDisplay)

        val ids = listOf(
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
            R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9,
        )

        val digitalButtons = ids.map {
            findViewById<TextView>(it)
        }

        for(button  in digitalButtons){
            val digit = (it as TextView)button.text
            button.setOnClickListener {
                tvDisplay.text = tvDisplay.text.toString() + button.text
            }
        }

        val btnEqual = findViewById<TextView>(R.id.btnEqual)
        val btnAddidion = findViewById<TextView>(R.id.btnAddition)
        val btnDivision = findViewById<TextView>(R.id.btnDivision)
        val btnMultiply = findViewById<TextView>(R.id.btnMultiply)
        val btnSubstr = findViewById<TextView>(R.id.btnSubstr)
        val btnClear = findViewById<TextView>(R.id.btnClear)

        btnClear.setOnClickListener {
            tvDisplay.text = ""
        }
    }
}