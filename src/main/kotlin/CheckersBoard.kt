class CheckersBoard {
    private val pieceGrid: PieceGrid

    constructor(pieceGrid: PieceGrid) {
        this.pieceGrid = pieceGrid
    }

    fun getAllowedMoves(): List<Move> {
        return listOf<Move>()
    }

    fun getAllowedJumps(): List<Jump> {
        return listOf<Jump>()
    }

    fun getAllowedMoves(row: Int, column: Int): List<Move> {
        val pieceType: PieceType? = pieceGrid.get(row, column)
        val moves: MutableList<Move> = mutableListOf<Move>()
        if (pieceType == null) {
            return moves
        }
        if (pieceType != PieceType.DARK_MAN) {
            if (pieceGrid.isValid(row - 1, column - 1) &&
                pieceGrid.get(row - 1, column - 1) == null)
                moves.add(Move(row, column, Direction.UP_LEFT))
            if (pieceGrid.isValid(row - 1, column + 1) &&
                pieceGrid.get(row - 1, column + 1) == null)
                moves.add(Move(row, column, Direction.UP_RIGHT))
        }
        if (pieceType != PieceType.LIGHT_MAN) {
            if (pieceGrid.isValid(row + 1, column - 1) &&
                pieceGrid.get(row + 1, column - 1) == null)
                moves.add(Move(row, column, Direction.DOWN_LEFT))
            if (pieceGrid.isValid(row + 1, column + 1) &&
                pieceGrid.get(row + 1, column + 1) == null)
                moves.add(Move(row, column, Direction.DOWN_RIGHT))
        }
        return moves
    }

    fun getAllowedJumps(row: Int, column: Int): List<Jump> {
        return listOf<Jump>()
    }

    fun applyMove(move: Move) {

    }

    fun applyJump(jump: Jump) {

    }
}