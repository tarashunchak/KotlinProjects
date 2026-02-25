import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.View
import android.widget.TextView
import org.w3c.dom.Text
import kotlin.random.Random

class ColorGridGame{
    private var _colorCtn : MutableMap<Int, Int> = mutableMapOf()
    private val _colorsList: List<Int> = listOf(
        Color.YELLOW,
        Color.RED,
        Color.GREEN,
    )
    public lateinit var setOnVictory:()->Unit

    private fun randomColor(oldColor:Int = 0):Int{
        return _colorsList.filter{it != oldColor}.random()
    }

    fun fillRandom(tiles:List<TextView>){
        tiles.forEach{
            val color = randomColor()
            it.setBackgroundColor(color)
            _colorCtn[color] = (_colorCtn[color] ?: 0) + 1
        }
    }

    public fun changeRandomColor(tile: View){
        val oldColor:Int = (tile.background as ColorDrawable).color
        val newColor = randomColor()
        _colorCtn[oldColor] = (_colorCtn[oldColor] ?: 1) - 1
        _colorCtn[newColor] = (_colorCtn[newColor] ?: 0) + 1
        tile.setBackgroundColor(newColor)
        _colorCtn.forEach{ key, value -> if(value == 15) onVictory() }
    }

    public fun startGame(tiles: List<TextView>){
        _colorCtn = mutableMapOf()
        fillRandom(tiles)
    }

    private fun onVictory(){
        setOnVictory()
    }
}