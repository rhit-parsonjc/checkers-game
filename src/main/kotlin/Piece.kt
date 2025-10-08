/*
A piece has a position, can be either dark or light (does not change) and can be a king or a man.
*/
data class Piece(var row: Int, var column: Int, val darkPiece: Boolean, var kingPiece: Boolean) {
    override fun toString(): String {
        return if (darkPiece) {
            if (kingPiece) "D" else "d"
        } else {
            if (kingPiece) "L" else "l"
        }
    }

    // Create another Piece with the same properties as this object.
    fun clone(): Piece {
        return Piece(row, column, darkPiece, kingPiece)
    }
}