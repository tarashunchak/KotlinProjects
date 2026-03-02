package com.example.calc

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var _num1:String = ""
    private var _action:String = ""
    private var _freeToClear = true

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

        val clearAll = {
            tvDisplay.text = ""
            _num1 = ""
            _action = ""
        }

        val digitalButtons = listOf(
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
            R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9,
        ).map {
            findViewById<TextView>(it)
        }

        for(button  in digitalButtons){
            button.setOnClickListener {
                if(_freeToClear) {
                    clearAll()
                }
                val number = tvDisplay.text.toString()
                tvDisplay.text = number + button.text
                _freeToClear = false
            }
        }

        val actionButtons  = listOf(
            R.id.btnAddition, R.id.btnSubstr,
            R.id.btnMultiply, R.id.btnDivision,
        ).map{
            findViewById<TextView>(it)
        }

        for(button in actionButtons){
            button.setOnClickListener {
                if(_num1.isEmpty() && _action == "") {
                    val number = tvDisplay.text.toString()
                    _action = button.text.toString()
                    if(_action != "") {
                        _num1 = number
                        tvDisplay.text = number + _action
                    }
                }
            }

            clearAll()
        }

        val btnClear = findViewById<TextView>(R.id.btnClear)
        val btnEqual = findViewById<TextView>(R.id.btnEqual)

        btnEqual.setOnClickListener {
            val text = tvDisplay.text.toString()
            val num1: Float = _num1.toFloat()
            val num2: Float = text.substring(_num1.length+1).toFloat()

            tvDisplay.text =  when(_action){
                "*"  -> num1 * num2
                "+"  -> num1 + num2
                "-"  -> num1 - num2
                "/"  -> num1 / num2
                else -> 0
            }.toString()

            _freeToClear = true
        }

        btnClear.setOnClickListener  {
            clearAll()
        }
    }

}