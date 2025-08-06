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
    val grid: MutableList<MutableList<Square>>
    val darkPieces: MutableSet<Piece>
    val lightPieces: MutableSet<Piece>

    constructor() {
        grid = mutableListOf<MutableList<Square>>()
        darkPieces = mutableSetOf<Piece>()
        lightPieces = mutableSetOf<Piece>()

        // Initialize an 8-by-8 grid
        for (r in 0..7) {
            val gridRow = mutableListOf<Square>()
            for (c in 0..7)
                gridRow.add(Square.EMPTY)
            grid.add(gridRow)
        }

        // Add the checkers
        for (r in 0..2) {
            for (c in 0..7) {
                if ((r + c) % 2 == 0)
                    addPiece(7 - r, c, false, false)
                else
                    addPiece(r, c, true, false)
            }
        }
    }

    constructor(grid: MutableList<MutableList<Square>>, darkPieces: MutableSet<Piece>, lightPieces: MutableSet<Piece>) {
        this.grid = grid
        this.darkPieces = darkPieces
        this.lightPieces = lightPieces
    }

    private fun addPiece(row: Int, column: Int, darkPiece: Boolean, kingPiece: Boolean) {
        val piece: Piece = Piece(Position(row, column), darkPiece, kingPiece)
        grid[row][column] = piece.getPieceType()
        if (darkPiece)
            darkPieces.add(piece)
        else
            lightPieces.add(piece)
    }

    private fun removePiece(piece: Piece) {
        val position: Position = piece.position
        if (piece.darkPiece)
            darkPieces.remove(piece)
        else
            lightPieces.remove(piece)
        grid[position.row][position.column] = Square.EMPTY
    }

    private fun squareToChar(square: Square): Char {
        return when (square) {
            Square.LIGHT_MAN -> 'l'
            Square.LIGHT_KING -> 'L'
            Square.DARK_MAN -> 'd'
            Square.DARK_KING -> 'D'
            Square.EMPTY -> '-'
        }
    }

    fun display() {
        for (r in 0..7) {
            for (c in 0..7)
                print(squareToChar(grid[r][c]))
            println()
        }
    }

    private fun crownManIfApplicable(piece: Piece, newPosition: Position) {
        if (!piece.kingPiece && ((piece.darkPiece && newPosition.row == 7))
            || (!piece.darkPiece && newPosition.row == 0))
            piece.kingPiece = true
    }

    private fun movePiece(piece: Piece, newPosition: Position) {
        val oldPosition: Position = piece.position
        grid[oldPosition.row][oldPosition.column] = Square.EMPTY
        crownManIfApplicable(piece, newPosition)
        grid[newPosition.row][newPosition.column] = piece.getPieceType()
        piece.position = newPosition
    }

    fun applySimpleMove(simpleMove: PieceSimpleMove) {
        movePiece(simpleMove.piece, simpleMove.newPosition)
    }

    fun applyJump(jump: PieceJump) {
        val piece: Piece = jump.piece
        val jumpedPieces: List<Piece> = jump.jumpedPieces
        var pieceRow: Int = piece.position.row
        var pieceColumn: Int = piece.position.column

        jumpedPieces.forEach { jumpedPiece ->
            removePiece(jumpedPiece)
            pieceRow += 2 * (jumpedPiece.position.row - pieceRow)
            pieceColumn += 2 * (jumpedPiece.position.column - pieceColumn)
        }

        movePiece(piece, Position(pieceRow, pieceColumn))
    }

    fun clone(): Board {
        val newGrid: MutableList<MutableList<Square>> = mutableListOf<MutableList<Square>>()
        grid.forEach { row ->
            val newGridRow: MutableList<Square> = mutableListOf<Square>()
            row.forEach { element ->
                newGridRow.add(element)
            }
            newGrid.add(newGridRow)
        }
        val newDarkPieces: MutableSet<Piece> = mutableSetOf<Piece>()
        darkPieces.forEach { darkPiece -> newDarkPieces.add(darkPiece.clone()) }
        val newLightPieces: MutableSet<Piece> = mutableSetOf<Piece>()
        lightPieces.forEach { lightPiece -> newLightPieces.add(lightPiece.clone()) }
        return Board(newGrid, newDarkPieces, newLightPieces)
    }
}