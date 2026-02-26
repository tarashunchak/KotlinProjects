package com.example.colortiles

import ColorGridGame
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var gridGame: ColorGridGame =  ColorGridGame()
    private lateinit var tiles: List<TextView>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        this.tiles = listOf(
            R.id.btnR1C1, R.id.btnR1C2,R.id.btnR1C3,
            R.id.btnR2C1, R.id.btnR2C2,R.id.btnR2C3,
            R.id.btnR3C1, R.id.btnR3C2,R.id.btnR3C3,
            R.id.btnR4C1, R.id.btnR4C2,R.id.btnR4C3,
            R.id.btnR5C1, R.id.btnR5C2,R.id.btnR5C3,
        ).map{ findViewById<TextView>(it) }

        gridGame.startGame(tiles)

        tiles.forEach {
            it.setOnClickListener {
                gridGame.changeRandomColor(it)
            }
        }

        gridGame.setOnVictory = {
            showDialog()
            gridGame.goToNextLevel(tiles)
        }

        setLevelsCallback()
    }

    private fun setLevelsCallback(){
        gridGame.setLevelCallback(2, fun(){
            val arr: MutableMap<Int, Int> = mutableMapOf()

            for(i in 0..5)
                for(j in 0..3)
                    arr.set(j , (tiles[j].background as ColorDrawable).color)

            if(arr[0] == Color.RED *5) gridGame.goToNextLevel(tiles)
            else if(arr[1] == Color.YELLOW*5) gridGame.goToNextLevel(tiles)
            else if(arr[2] == Color.GREEN*5) gridGame.goToNextLevel(tiles)
        })

        gridGame.setLevelCallback(3, fun(){

        })
    }

    private fun showDialog(){
        val dialogBuilder = AlertDialog.Builder(this)

        dialogBuilder.setTitle("Victory!!!")
        dialogBuilder.setMessage("Play again?")

        dialogBuilder.setPositiveButton("Yes"){dialog, which ->
            gridGame.startGame(tiles)
            dialog.dismiss()
        }

        dialogBuilder.setNegativeButton("No"){dialog, which ->
            dialog.dismiss()
        }

        dialogBuilder.show()
    }
}