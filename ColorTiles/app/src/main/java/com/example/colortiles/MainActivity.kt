package com.example.colortiles

import ColorGridGame
import android.graphics.Color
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
    private lateinit var tvLevel: TextView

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

        this.tvLevel = findViewById<TextView>(R.id.tvLevel)

        setLevelsCallback()
        gridGame.setCols(3)
        gridGame.setRows(5)
        gridGame.startGame(tiles)

        tiles.forEach {
            it.setOnClickListener {
                gridGame.changeRandomColor(it)
            }
        }

        gridGame.setOnVictory = {
            showDialog()
            //gridGame.goToNextLevel(tiles)
        }

    }

    private fun setLevelsCallback(){
        gridGame.setOnNextLevel = {
            tvLevel.setText("Level ${gridGame.getCurrentLevel()}")
        }

        gridGame.setLevelCallback(1, fun(){
            if(gridGame.checkColsCondition(tiles,gridGame::isColSameColored)
                && gridGame.checkColsCondition(tiles,gridGame::isRowSameColored))
                gridGame.goToNextLevel(tiles)
        })

        gridGame.setLevelCallback(2, fun(){
            if(!gridGame.checkColsCondition(tiles,gridGame::isColSameColored))
                return

            gridGame.goToNextLevel(tiles)
        })

        gridGame.setLevelCallback(3, fun(){
            if(!gridGame.checkRowsCondition(tiles, fun(tls: List<TextView>, rowIdx: Int):Boolean{
                for(i in 1..gridGame.getRows())
                    if(gridGame.rowColorCount(tiles, i, Color.RED) != 1)
                        return false

                return true
            }))
                return

            gridGame.goToNextLevel(tiles)
        })

        gridGame.setLevelCallback(4, fun(){
            if(!gridGame.checkTilesCondition(tiles, fun(tls:List<TextView>, tileRow:Int, tileCol:Int):Boolean{
               return gridGame.getNeightbourTilesColors(tiles, tileRow, tileCol).contains(Color.RED)
            }))
                return

            gridGame.goToNextLevel(tiles)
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