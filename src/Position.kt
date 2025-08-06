/*
Position is a read-only class that represents a set of coordinates for a square on the board.
The row can range from 0 to 7, and the column can also range from 0 to 7
*/
class Position {
    val row: Int
    val column: Int

    constructor(row: Int, column: Int) {
        if (row !in 0..7)
            throw IllegalArgumentException("Invalid row number")
        if (column !in 0..7)
            throw IllegalArgumentException("Invalid column number")
        this.row = row
        this.column = column
    }

    fun clone(): Position {
        return Position(row, column)
    }
}