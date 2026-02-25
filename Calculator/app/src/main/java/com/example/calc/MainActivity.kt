package com.example.calc

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var _num1:String = ""
    private var _action:Char = ' '

    private val _calculator: Calculator = Calculator()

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
            _action = ' '
        }

        val digitalButtons = listOf(
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
            R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9,
        ).map {
            findViewById<TextView>(it)
        }

        for(button  in digitalButtons){
            button.setOnClickListener {
                val number = tvDisplay.text.toString()
                tvDisplay.text = number + button.text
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
                if(_num1.isEmpty() && _action == ' ') {
                    val number = tvDisplay.text.toString()
                    val action = button.text.toString()
                    _num1 = number
                    _action = action.toCharArray()[0]
                    val someChar = _action
                    tvDisplay.text = number + action
                }
            }

            clearAll()
        }

        val btnClear = findViewById<TextView>(R.id.btnClear)
        val btnEqual = findViewById<TextView>(R.id.btnEqual)

        btnEqual.setOnClickListener {
            val text = tvDisplay.text.toString()
            val num1 = _num1.toInt()
            val num2:Int = text.substring(_num1.length-1, text.length).toInt()
            val someInt = num2

            tvDisplay.text =  when(_action){
                '*'  -> num1 * num2
                '+'  -> num1 + num2
                '-'  -> num1 - num2
                '/'  -> num1 / num2
                else -> 0
            }.toString()
        }

        btnEqual.setOnClickListener {
            _onEqual()
        }

        btnClear.setOnClickListener  {
            clearAll()
        }
    }

    private fun _onDigitClick(){
        /*val number = tvDisplay.text.toString()
        tvDisplay.text = number + button.text*/
    }

    private fun _onActionClick(){

    }

    private fun _onEqual(){

    }

    private fun _onClear(){
        //tvDisplay.text = ""
        _num1 = ""
        _action = ' '
    }
}