/*
A Board object represents a state of the pieces on the board.
*/
class Board {
    /*
    Data is stored in two separate ways:
    - grid, a 2D list mapping coordinates to pieces
    - darkPieces/lightPieces: a set of pieces, each with their own coordinates

    This allows each piece type to be iterated over without searching through the entire grid.
    It also allows a question about what piece is at a spot on the grid to be quickly resolved.
    */
    private val grid: MutableList<MutableList<Piece?>>
    val darkPieces: MutableSet<Piece>
    val lightPieces: MutableSet<Piece>
    private val gridSize: Int = 8
    private val checkerRows: Int = 3

    constructor() {
        grid = mutableListOf<MutableList<Piece?>>()
        darkPieces = mutableSetOf<Piece>()
        lightPieces = mutableSetOf<Piece>()

        // Initialize an 8-by-8 grid
        for (r in 1..gridSize) {
            val gridRow = mutableListOf<Piece?>()
            for (c in 1..gridSize)
                gridRow.add(null)
            grid.add(gridRow)
        }

        // Add the checkers
        for (r in 1..checkerRows) {
            for (c in 1..gridSize) {
                if ((r + c) % 2 == 0)
                    addPiece(gridSize + 1 - r, c, false, false)
                else
                    addPiece(r, c, true, false)
            }
        }
    }

    constructor(grid: MutableList<MutableList<Piece?>>, darkPieces: MutableSet<Piece>, lightPieces: MutableSet<Piece>) {
        this.grid = grid
        this.darkPieces = darkPieces
        this.lightPieces = lightPieces
    }

    fun getGridPiece(row: Int, column: Int): Piece? {
        return grid[row - 1][column - 1]
    }

    private fun setGridPiece(row: Int, column: Int, piece: Piece?) {
        grid[row - 1][column - 1] = piece
    }

    private fun addPiece(row: Int, column: Int, darkPiece: Boolean, kingPiece: Boolean) {
        val piece: Piece = Piece(row, column,darkPiece, kingPiece)
        grid[row - 1][column - 1] = piece
        if (darkPiece)
            darkPieces.add(piece)
        else
            lightPieces.add(piece)
    }

    private fun removePiece(piece: Piece) {
        if (piece.darkPiece)
            darkPieces.remove(piece)
        else
            lightPieces.remove(piece)
        grid[piece.row - 1][piece.column - 1] = null
    }

    fun display() {
        for (r in 1..gridSize) {
            for (c in 1..gridSize) {
                print(getGridPiece(r, c) ?: "-")
            }
            println()
        }
    }

    fun withinBounds(row: Int, column: Int): Result {
        if (row <= 0)
            return Result(false, "Row must be positive")
        if (row > gridSize)
            return Result(false, "Row cannot be greater than ${gridSize}")
        if (column <= 0)
            return Result(false, "Column must be positive")
        if (column > gridSize)
            return Result(false, "Column cannot be greater than ${gridSize}")
        return Result(true, "")
    }

    private fun crownManIfApplicable(piece: Piece, newRow: Int) {
        if (!piece.kingPiece && ((piece.darkPiece && newRow == 7))
            || (!piece.darkPiece && newRow == 0))
            piece.kingPiece = true
    }

    private fun movePiece(piece: Piece, newRow: Int, newColumn: Int) {
        setGridPiece(piece.row, piece.column, null)
        crownManIfApplicable(piece, newRow)
        setGridPiece(newRow, newColumn, piece)
        piece.row = newRow
        piece.column = newColumn
    }

    companion object {
        fun applyDirectionRow(row: Int, steps: Int, direction: Direction): Int {
            return if (direction == Direction.UP_LEFT || direction == Direction.UP_RIGHT) row - steps
            else row + steps
        }

        fun applyDirectionColumn(column: Int, steps: Int, direction: Direction): Int {
            return if (direction == Direction.UP_LEFT || direction == Direction.DOWN_LEFT) column - steps
            else column + steps
        }

    }

    fun applySimpleMove(simpleMove: PieceSimpleMove) {
        val piece: Piece = simpleMove.piece
        val direction: Direction = simpleMove.direction
        val newRow: Int = applyDirectionRow(piece.row, 1, direction)
        val newColumn: Int = applyDirectionColumn(piece.column, 1, direction)
        movePiece(simpleMove.piece, newRow, newColumn)
    }

    fun applySingleJump(piece: Piece, direction: Direction) {
        val jumpedRow: Int = applyDirectionRow(piece.row, 1, direction)
        val jumpedColumn: Int = applyDirectionColumn(piece.column, 1, direction)
        val jumpedPiece: Piece? = grid[jumpedRow][jumpedColumn]
        if (jumpedPiece == null)
            throw Exception("No piece to jump over")
        removePiece(jumpedPiece)
        val newRow: Int = applyDirectionRow(piece.row, 2, direction)
        val newColumn: Int = applyDirectionColumn(piece.column, 2, direction)
        movePiece(piece, newRow, newColumn)
    }

    fun applyJump(jump: PieceJump) {
        for (jumpDirection in jump.jumpDirections)
            applySingleJump(jump.piece, jumpDirection)
    }

    fun clone(piece: Piece): BoardPiece {
        val newGrid: MutableList<MutableList<Piece?>> = mutableListOf<MutableList<Piece?>>()
        for (row in grid) {
            val newGridRow: MutableList<Piece?> = mutableListOf<Piece?>()
            for (piece in row) {
                if (piece == null)
                    newGridRow.add(null)
                else
                    newGridRow.add(piece.clone())
            }
            newGrid.add(newGridRow)
        }
        val newDarkPieces: MutableSet<Piece> = mutableSetOf<Piece>()
        var newPiece: Piece? = null
        for (darkPiece in darkPieces) {
            val newDarkPiece = darkPiece.clone()
            if (darkPiece === piece)
                newPiece = newDarkPiece
            newDarkPieces.add(newDarkPiece)
        }
        val newLightPieces: MutableSet<Piece> = mutableSetOf<Piece>()
        for (lightPiece in lightPieces) {
            val newLightPiece = lightPiece.clone()
            if (lightPiece === piece)
                newPiece = newLightPiece
            newLightPieces.add(newLightPiece)
        }
        val newBoard: Board = Board(newGrid, newDarkPieces, newLightPieces)
        if (newPiece == null)
            throw Exception("Piece not found")
        return BoardPiece(newBoard, newPiece)
    }
}