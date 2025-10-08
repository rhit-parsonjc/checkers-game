import kotlin.math.abs

class Game {
    private val board: Board = Board()
    private var darkPlayerTurn: Boolean = true

    private fun getAllowedDirections(piece: Piece): List<Direction> {
        val directions: MutableList<Direction> = mutableListOf<Direction>()
        if (piece.darkPiece || piece.kingPiece) {
            directions.add(Direction.DOWN_LEFT)
            directions.add(Direction.DOWN_RIGHT)
        }
        if (!piece.darkPiece || piece.kingPiece) {
            directions.add(Direction.UP_LEFT)
            directions.add(Direction.UP_RIGHT)
        }
        return directions
    }

    private fun getAllowedSimpleMoves(): List<PieceSimpleMove> {
        val pieces: Set<Piece> = if (darkPlayerTurn) board.darkPieces else board.lightPieces
        val simpleMoves: MutableList<PieceSimpleMove> = mutableListOf<PieceSimpleMove>()
        for (piece in pieces) {
            val directions: List<Direction> = getAllowedDirections(piece)
            for (direction in directions) {
                val newRow = Board.applyDirectionRow(piece.row, 1, direction)
                val newColumn = Board.applyDirectionColumn(piece.column, 1, direction)
                if (board.withinBounds(newRow, newColumn).successful && board.getGridPiece(newRow, newColumn) == null)
                    simpleMoves.add(PieceSimpleMove(piece, direction))
            }
        }
        return simpleMoves
    }

    private fun jumpPiece(board: Board, piece: Piece, direction: Direction): BoardPieceKing {
        val newBoardPiece: BoardPiece = board.clone(piece)
        val newBoard: Board = newBoardPiece.board
        val newPiece: Piece = newBoardPiece.piece
        val pieceOriginallyKing: Boolean = newPiece.kingPiece
        newBoard.applySingleJump(newPiece, direction)
        val pieceNowKing: Boolean = newPiece.kingPiece
        return BoardPieceKing(newBoard, newPiece, !pieceOriginallyKing && pieceNowKing)
    }

    private fun isJumpValid(board: Board, piece: Piece, newRow: Int, newColumn: Int): Result {
        val withinBounds: Result = board.withinBounds(newRow, newColumn)
        if (!withinBounds.successful)
            return Result(false, withinBounds.errorMessage)
        val middleRow: Int = (piece.row + newRow) / 2
        val middleColumn: Int = (piece.column + newColumn) / 2
        val middlePiece: Piece? = board.getGridPiece(middleRow, middleColumn)
        if (middlePiece == null)
            return Result(false, "No piece to jump over at ${middleRow}, ${middleColumn}")
        if (piece.darkPiece == middlePiece.darkPiece)
            return Result(false, "Jumped piece at ${middleRow}, ${middleColumn} must be different color")
        return Result(true, "")
    }

    private fun getAllowedJumpsHelper(originalPiece: Piece, boardPieceJumps: BoardPieceJumps,
                                      pieceJumps: MutableList<PieceJump>) {
        val currentBoard: Board = boardPieceJumps.board
        val currentPiece: Piece = boardPieceJumps.piece
        val currentJumps: List<Direction> = boardPieceJumps.jumps
        val directions: List<Direction> = getAllowedDirections(currentPiece)
        var canJumpAgain: Boolean = false
        for (direction in directions) {
            val newRow: Int = Board.applyDirectionRow(currentPiece.row, 2, direction)
            val newColumn: Int = Board.applyDirectionColumn(currentPiece.column, 2, direction)
            if (isJumpValid(currentBoard, currentPiece, newRow, newColumn).successful) {
                canJumpAgain = true
                val newBoardPieceKing: BoardPieceKing = jumpPiece(currentBoard, currentPiece, direction)
                val newJumps: MutableList<Direction> = mutableListOf<Direction>()
                for (jump in currentJumps)
                    newJumps.add(jump)
                newJumps.add(direction)
                if (newBoardPieceKing.madeKing) {
                    val newPieceJump: PieceJump = PieceJump(originalPiece, newJumps)
                    pieceJumps.add(newPieceJump)
                } else {
                    val newBoard: Board = newBoardPieceKing.board
                    val newPiece: Piece = newBoardPieceKing.piece
                    val newBoardPieceJumps: BoardPieceJumps = BoardPieceJumps(newBoard, newPiece, newJumps)
                    getAllowedJumpsHelper(originalPiece, newBoardPieceJumps, pieceJumps)
                }
            }
        }
        if (!canJumpAgain && !currentJumps.isEmpty()) {
            val currentPieceJump: PieceJump = PieceJump(originalPiece, currentJumps)
            pieceJumps.add(currentPieceJump)
        }
    }

    private fun getAllowedJumps(): List<PieceJump> {
        val pieces: Set<Piece> = if (darkPlayerTurn) board.darkPieces else board.lightPieces
        val pieceJumps: MutableList<PieceJump> = mutableListOf<PieceJump>()
        for (piece in pieces) {
            val emptyJumpsList: MutableList<Direction> = mutableListOf<Direction>()
            val boardPieceJumps: BoardPieceJumps = BoardPieceJumps(board, piece, emptyJumpsList)
            getAllowedJumpsHelper(piece, boardPieceJumps, pieceJumps)
        }
        return pieceJumps
    }

    data class AllowedMoves(val pieceSimpleMoves: List<PieceSimpleMove>, val pieceJumps: List<PieceJump>)

    fun getAllowedMoves(): AllowedMoves {
        val pieceSimpleMoves: List<PieceSimpleMove> = getAllowedSimpleMoves()
        val pieceJumps: List<PieceJump> = getAllowedJumps()
        if (pieceJumps.isEmpty())
            return AllowedMoves(pieceSimpleMoves, pieceJumps)
        else {
            val emptyPieceSimpleMoves: List<PieceSimpleMove> = listOf<PieceSimpleMove>()
            return AllowedMoves(emptyPieceSimpleMoves, pieceJumps)
        }
    }

    // A move is a list of positions of a piece, with each position being represented by a row, then a column
    // These numbers are one-indexed for user ease
    fun validateMove(numbers: List<Int>): Result {
        if (numbers.size < 4)
            return Result(false, "Must have at least starting and ending position")
        if (numbers.size % 2 == 1)
            return Result(false, "Must have row/column pairs")
        val numbersSize = numbers.size
        val positions = numbersSize / 2
        for (i in 0..positions-1) {
            val validPosition: Result = board.withinBounds(numbers[2 * i], numbers[2 * i + 1])
            if (!validPosition.successful)
                return Result(false, validPosition.errorMessage)
        }
        val startRow: Int = numbers[0]
        val startColumn: Int = numbers[1]
        val startingPiece: Piece? = board.getGridPiece(startRow - 1, startColumn - 1)
        if (startingPiece == null)
            return Result(false, "There is no piece at row ${startRow}, column ${startColumn}")
        if (startingPiece.darkPiece != darkPlayerTurn)
            return Result(false, "The wrong type of piece (light/dark) is selected")

        var isSimpleMove: Boolean = false

        if (positions > 2) {
            for (i in 0..positions - 2) {
                val startRow: Int = numbers[2 * i]
                val startColumn: Int = numbers[2 * i + 1]
                val endRow: Int = numbers[2 * i + 2]
                val endColumn: Int = numbers[2 * i + 3]
                val rowDiff: Int = abs(startRow - endRow)
                val columnDiff: Int = abs(startColumn - endColumn)
                if (rowDiff != 2)
                    return Result(false, "Jumped piece must change row by 2")
                if (columnDiff != 2)
                    return Result(false, "Jumped piece must change column by 2")
            }
        } else {
            val startRow: Int = numbers[0]
            val startColumn: Int = numbers[1]
            val endRow: Int = numbers[2]
            val endColumn: Int = numbers[3]
            val rowDiff: Int = abs(startRow - endRow)
            val columnDiff: Int = abs(startColumn - endColumn)
            if (!(rowDiff == 1 && columnDiff == 1) && !(rowDiff == 2 && columnDiff == 2))
                return Result(false, "Must change row/column by 1 or 2")
            isSimpleMove = rowDiff == 1
        }

        if (isSimpleMove) {
            val endRow: Int = numbers[2]
            val endColumn: Int = numbers[3]
            if (board.getGridPiece(endRow, endColumn) != null)
                return Result(false, "Simple move must be to an unoccupied square")
            else {
                val allowedJumps: List<PieceJump> = getAllowedJumps()
                if (!allowedJumps.isEmpty())
                    return Result(false, "A jump can be made")
                else
                    return Result(true, "")
            }
        } else {
            var updatedBoard: Board = board
            var updatedPiece: Piece = startingPiece
            for (i in 0..positions - 2) {
                val currentRow: Int = numbers[i * 2]
                val currentColumn: Int = numbers[i * 2 +1]
                val newRow: Int = numbers[i * 2 + 2]
                val newColumn: Int = numbers[i * 2 + 3]
                val isValid: Result = isJumpValid(updatedBoard, updatedPiece, newRow, newColumn)
                if (!isValid.successful)
                    return Result(false, "Cannot jump to ${newRow}, ${newColumn}: ${isValid.errorMessage}")
                else {
                    val deltaRow: Int = newRow - currentRow
                    val deltaColumn: Int = newColumn - currentColumn
                    val direction: Direction = if (deltaRow > 0) {
                        if (deltaColumn > 0) Direction.DOWN_RIGHT else Direction.DOWN_LEFT
                    } else {
                        if (deltaColumn > 0) Direction.UP_RIGHT else Direction.UP_LEFT
                    }
                    val newBoardPieceKing: BoardPieceKing = jumpPiece(updatedBoard, updatedPiece, direction)
                    updatedBoard = newBoardPieceKing.board
                    updatedPiece = newBoardPieceKing.piece
                    if (newBoardPieceKing.madeKing && i != positions - 2)
                        return Result(false, "Cannot jump upon reaching last row")
                }
            }
            val boardPieceJumps: BoardPieceJumps = BoardPieceJumps(updatedBoard, updatedPiece, listOf<Direction>())
            val futurePieceJumps: MutableList<PieceJump> = mutableListOf<PieceJump>()
            getAllowedJumpsHelper(updatedPiece, boardPieceJumps, futurePieceJumps)
            if (!futurePieceJumps.isEmpty())
                return Result(false, "Further jumps can be done with this piece")
            else
                return Result(true, "")
        }
    }

    fun displayBoard() {
        board.display()
    }
}