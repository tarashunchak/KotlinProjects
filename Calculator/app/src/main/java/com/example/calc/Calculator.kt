package com.example.calc

class Calculator {
    private var _num1: Int = 0
    private var _num2: Int = 0
    private var _action: String = ""

    public fun onEqual(){

    }

    public fun setNum1(num: String){
        try {
            _num1 = num.toInt()
        }catch(){

        }
    }

    public fun Clear(){
        _num1 = 0
        _num2 = 0
        _action = ""
    }
}