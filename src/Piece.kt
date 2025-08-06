/*
A piece has a position, can be either dark or light (does not change) and can be a king or a man.
*/
data class Piece(var position: Position, val darkPiece: Boolean, var kingPiece: Boolean) {
    fun getPieceType(): Square {
        return if (darkPiece) {
            if (kingPiece) Square.DARK_KING else Square.DARK_MAN
        } else {
            if (kingPiece) Square.LIGHT_KING else Square.LIGHT_MAN
        }
    }

    fun clone(): Piece {
        return Piece(position.clone(), darkPiece, kingPiece)
    }
}