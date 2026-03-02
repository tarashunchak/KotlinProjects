import android.graphics.drawable.ColorDrawable
import android.view.View
import android.widget.TextView

class ColorGridGame : GameConfig(){
    public fun isColSameColored(tiles:List<TextView>, col: Int = 0):Boolean{
        if(col != 0)
            for(i in 1.._rows-1)
                if((tiles[i * _cols + (col-1)].background as ColorDrawable).color
                    != (tiles[(i-1) * _cols + (col-1)].background as ColorDrawable).color)
                    return false
        return true
    }

    public fun isRowSameColored(tiles:List<TextView>, row: Int = 0):Boolean{
        if(row != 0)
            for(i in 1.._cols-1)
                if((tiles[i + (_cols * (row-1))].background as ColorDrawable).color
                    != (tiles[(i-1) + (_cols * (row-1))].background as ColorDrawable).color)
                    return false
        return true
    }

    public fun rowColorCount(tiles: List<TextView>, row:Int, color:Int):Int{
        var cnt = 0
        val fromIdx = (row-1) * _cols
        val toIdx = row * _cols
        for(i in fromIdx .. toIdx -1){
            if((tiles[i].background as ColorDrawable).color == color)
                ++cnt
        }

        return cnt
    }

    public fun columnColorCount(tiles: List<TextView>,col:Int, color:Int):Int{
        var cnt = 0
        for(i in 0.. _rows-1){
            if((tiles[i].background as ColorDrawable).color == color)
                ++cnt
        }
        return cnt
    }

    public fun getRowColorsList(tiles:List<TextView>, row:Int):List<Int>{
        if(row <= 0 || row > _rows) return emptyList()
        val fromIdx = (row-1) * _cols
        val toIdx = row * _cols
        return tiles.subList(fromIdx, toIdx).map{
                    (it.background as ColorDrawable).color
                }
    }
    public fun setLevelCallback(level: Int, callback:()->Unit){
        _levelCallback[level] = callback
    }

    private fun randomColor(oldColor:Int = 0):Int{
        return _colorsList.filter{it != oldColor}.random()
    }

    fun fillRandom(tiles:List<TextView>){
        tiles.forEach{
            val color:Int = randomColor(0)
            it.setBackgroundColor(color)
            _colorCtn[color] = (_colorCtn[color] ?: 0) + 1
        }
    }

    fun goToNextLevel(tiles:List<TextView>){
        if(_levelCallback[_currLevel+1] != null) {
            _currLevel += 1
            setOnNextLevel()
            setOnVictory()
        }else {
            _currLevel = 1
            setOnVictory()
        }
    }

    public fun changeRandomColor(tile: View){
        val oldColor:Int = (tile.background as ColorDrawable).color
        val newColor = randomColor(oldColor)
        _colorCtn[oldColor] = (_colorCtn[oldColor] ?: 1) - 1
        _colorCtn[newColor] = (_colorCtn[newColor] ?: 0) + 1
        tile.setBackgroundColor(newColor)
        _levelCallback[_currLevel]?.let { it() }
    }

    public fun startGame(tiles: List<TextView>){
        _colorCtn = mutableMapOf()
        fillRandom(tiles)
    }

    public fun checkColsCondition(tiles: List<TextView>, condition:(List<TextView>, Int) -> Boolean):Boolean{
        for(i in 0 .. _cols-1)
            if(!condition(tiles,i))
                return false

        return true
    }

    public fun checkRowsCondition(tiles: List<TextView>, condition:(List<TextView>, Int) -> Boolean):Boolean{
        for(i in 0 .. _rows-1)
            if(!condition(tiles, i))
                return false

        return true
    }

    private fun onVictory(){
        setOnVictory()
    }
}