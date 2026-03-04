import android.graphics.Color

open class GameConfig {
    protected var _cols:Int = 0
    protected var _rows:Int = 0
    protected var _colorCtn : MutableMap<Int, Int> = mutableMapOf()
    protected var _levelCallback: MutableMap<Int, ()->Unit> = mutableMapOf()
    protected var _currLevel:Int = 3
    protected val _colorsList: List<Int> = listOf(
        Color.YELLOW,
        Color.RED,
        Color.GREEN,
    )


    public lateinit var setOnVictory:()->Unit
    public lateinit var setOnNextLevel:()->Unit

    public fun getCurrentLevel():Int{
        return _currLevel
    }
    public fun setCols(cols:Int){
        _cols = cols
    }
    public fun getCols():Int{
        return _cols
    }
    public fun setRows(rows:Int){
        _rows = rows
    }
    public fun getRows():Int{
        return _rows
    }
}