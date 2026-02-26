import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.View
import android.widget.TextView
import org.w3c.dom.Text
import kotlin.random.Random

class ColorGridGame{
    init{
        setLevelCallback(1, fun(){
            _colorCtn.forEach{ key, value -> if(value == 15) onVictory() }
        })
    }

    private var _colorCtn : MutableMap<Int, Int> = mutableMapOf()
    private var _levelCallback: MutableMap<Int, ()->Unit> = mutableMapOf()
    private var _currLevel:Int = 2
    private val _colorsList: List<Int> = listOf(
        Color.YELLOW,
        Color.RED,
        Color.GREEN,
    )

    public lateinit var setOnVictory:()->Unit

    public fun getCurrentLevel():Int{
        return _currLevel
    }

    public fun setLevelCallback(level: Int, callback:()->Unit){
        _levelCallback[level] = callback
    }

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

    fun goToNextLevel(tiles:List<TextView>){
        _currLevel += 1
        _levelCallback[_currLevel]?: return
        fillRandom(tiles)
    }

    public fun changeRandomColor(tile: View){
        val oldColor:Int = (tile.background as ColorDrawable).color
        val newColor = randomColor()
        _colorCtn[oldColor] = (_colorCtn[oldColor] ?: 1) - 1
        _colorCtn[newColor] = (_colorCtn[newColor] ?: 0) + 1
        tile.setBackgroundColor(newColor)
    }

    public fun startGame(tiles: List<TextView>){
        _colorCtn = mutableMapOf()
        fillRandom(tiles)
    }

    private fun onVictory(){
        setOnVictory()
    }
}