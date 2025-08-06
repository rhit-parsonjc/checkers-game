class Game {
    private val board: Board = Board()
    private var darkPlayerTurn: Boolean = true

    fun getAllowedSimpleMoves(): List<PieceSimpleMove> {
        val pieces: Set<Piece> = if (darkPlayerTurn) board.darkPieces else board.lightPieces
        val simpleMoves: MutableList<PieceSimpleMove> = mutableListOf<PieceSimpleMove>()
        pieces.forEach { piece ->
            // Figure out which positions would be available if they were empty
            val newPositions: MutableList<Position> = mutableListOf<Position>()
            if (piece.position.row > 0 && (!darkPlayerTurn || piece.kingPiece)) {
                if (piece.position.column > 0)
                    newPositions.add(Position(piece.position.row - 1, piece.position.column - 1))
                if (piece.position.column < 7)
                    newPositions.add(Position(piece.position.row - 1, piece.position.column + 1))
            }
            if (piece.position.row < 7 && (darkPlayerTurn || piece.kingPiece)) {
                if (piece.position.column > 0)
                    newPositions.add(Position(piece.position.row + 1, piece.position.column - 1))
                if (piece.position.column < 7)
                    newPositions.add(Position(piece.position.row + 1, piece.position.column + 1))
            }

            // Only the unoccupied positions can be moved to
            newPositions.forEach { newPosition ->
                if (board.grid[newPosition.row][newPosition.column] == Square.EMPTY)
                    simpleMoves.add(PieceSimpleMove(piece, newPosition))
            }
        }
        return simpleMoves
    }

    fun displayBoard() {
        board.display()
    }
}