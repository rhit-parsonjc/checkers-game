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

    private fun verifyMove(move: Move): ErrorResult {
        val row: Int = move.row
        val column: Int = move.column
        val direction: Direction = move.direction
        if (!pieceGrid.isValid(row, column))
            return ErrorResult.errorBeginsOutOfBounds()
        val pieceType: PieceType? = pieceGrid.get(row, column)
        if (pieceType == null)
            return ErrorResult.errorPieceNotFound()
        val newRow: Int
        val newColumn: Int
        when (direction) {
            Direction.UP_LEFT -> {
                newRow = row - 1
                newColumn = column - 1
            }
            Direction.UP_RIGHT -> {
                newRow = row - 1
                newColumn = column + 1
            }
            Direction.DOWN_LEFT -> {
                newRow = row + 1
                newColumn = column - 1
            }
            Direction.DOWN_RIGHT -> {
                newRow = row + 1
                newColumn = column + 1
            }
        }
        if (!pieceGrid.isValid(newRow, newColumn))
            return ErrorResult.errorMovesOutOfBounds()
        if (pieceGrid.get(newRow, newColumn) != null)
            return ErrorResult.errorMoveOntoOccupiedSpace()
        if (pieceType == PieceType.DARK_MAN && newRow < row)
            return ErrorResult.errorMoveDarkManUp()
        if (pieceType == PieceType.LIGHT_MAN && newRow > row)
            return ErrorResult.errorMoveLightManDown()
        return ErrorResult.success()
    }

    fun getAllowedMoves(row: Int, column: Int): List<Move> {
        val directions: List<Direction> = listOf<Direction>(
            Direction.UP_LEFT,
            Direction.UP_RIGHT,
            Direction.DOWN_LEFT,
            Direction.DOWN_RIGHT)
        val moves: MutableList<Move> = mutableListOf<Move>()
        for (direction in directions) {
            val move: Move = Move(row, column, direction)
            val errorResult: ErrorResult = verifyMove(move)
            if (errorResult.getSuccessful()) {
                moves.add(move)
            }
        }
        return moves
    }

    fun getAllowedJumps(row: Int, column: Int): List<Jump> {
        return listOf<Jump>()
    }

    fun applyMove(move: Move): ErrorResult {
        val row: Int = move.row
        val column: Int = move.column
        val direction: Direction = move.direction
        val errorResult: ErrorResult = verifyMove(move)
        if (errorResult.getSuccessful()) {
            val pieceType: PieceType = pieceGrid.get(row, column)!!
            pieceGrid.remove(row, column)
            val newRow: Int
            val newColumn: Int
            when (direction) {
                Direction.UP_LEFT -> {
                    newRow = row - 1
                    newColumn = column - 1
                }
                Direction.UP_RIGHT -> {
                    newRow = row - 1
                    newColumn = column + 1
                }
                Direction.DOWN_LEFT -> {
                    newRow = row + 1
                    newColumn = column - 1
                }
                Direction.DOWN_RIGHT -> {
                    newRow = row + 1
                    newColumn = column + 1
                }
            }
            var newPieceType: PieceType = pieceType
            if (newRow == 0 && pieceType == PieceType.LIGHT_MAN) {
                newPieceType = PieceType.LIGHT_KING
            }
            if (newRow == pieceGrid.getGridSize() - 1 && pieceType == PieceType.DARK_MAN) {
                newPieceType = PieceType.DARK_KING
            }
            pieceGrid.add(newRow, newColumn, newPieceType)
        }
        return errorResult
    }

    fun applyJump(jump: Jump) {

    }
}