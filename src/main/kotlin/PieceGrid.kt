class PieceGrid {
    private val grid: MutableList<MutableList<PieceType?>> = mutableListOf<MutableList<PieceType?>>()
    private val lightMen: MutableSet<Int> = mutableSetOf<Int>()
    private val lightKings: MutableSet<Int> = mutableSetOf<Int>()
    private val darkMen: MutableSet<Int> = mutableSetOf<Int>()
    private val darkKings: MutableSet<Int> = mutableSetOf<Int>()
    private val gridSize: Int

    // Initialize an empty square grid with gridSize rows and gridSize columns
    constructor(gridSize: Int = 8) {
        this.gridSize = gridSize
        for (r in 0..gridSize - 1) {
            val gridRow: MutableList<PieceType?> = mutableListOf<PieceType?>()
            for (c in 0..gridSize - 1)
                gridRow.add(null)
            grid.add(gridRow)
        }
    }

    // Gets the size of the grid
    fun getGridSize(): Int {
        return this.gridSize
    }

    // Verifies that the position (zero-indexed) is valid
    fun isValid(row: Int, column: Int): Boolean {
        return row >= 0 && row < gridSize && column >= 0 && column < gridSize
    }

    private fun getSquare(row: Int, column: Int): Int {
        return row * gridSize + column
    }

    private fun getRow(square: Int): Int {
        return square / gridSize
    }

    private fun getColumn(square: Int): Int {
        return square % gridSize
    }

    private fun mapSetToCoordinateList(squareSet: Set<Int>): List<List<Int>> {
        val result: MutableList<List<Int>> = mutableListOf<List<Int>>()
        for (square in squareSet) {
            val pieceRow: Int = getRow(square)
            val pieceColumn: Int = getColumn(square)
            val pieceCoordinates: List<Int> = listOf<Int>(pieceRow, pieceColumn)
            result.add(pieceCoordinates)
        }
        return result
    }

    // Gets the light men locations
    fun getLightMen(): List<List<Int>> {
        return mapSetToCoordinateList(lightMen)
    }

    // Get the light king locations
    fun getLightKings(): List<List<Int>> {
        return mapSetToCoordinateList(lightKings)
    }

    // Get the dark men locations
    fun getDarkMen(): List<List<Int>> {
        return mapSetToCoordinateList(darkMen)
    }

    // Get the dark king locations
    fun getDarkKings(): List<List<Int>> {
        return mapSetToCoordinateList(darkKings)
    }

    // Gets the piece type at the row and column (zero-indexed)
    // If the row and column is not valid, returns null
    fun get(row: Int, column: Int): PieceType? {
        if (!isValid(row, column))
            return null
        return grid[row][column]
    }

    // Adds a piece at the row and column
    // Returns true if the spot is valid and empty, false otherwise
    fun add(row: Int, column: Int, pieceType: PieceType): Boolean {
        if (!isValid(row, column))
            return false
        if (get(row, column) != null)
            return false
        grid[row][column] = pieceType
        val square: Int = getSquare(row, column)
        when (pieceType) {
            PieceType.LIGHT_MAN -> lightMen.add(square)
            PieceType.LIGHT_KING -> lightKings.add(square)
            PieceType.DARK_MAN -> darkMen.add(square)
            PieceType.DARK_KING -> darkKings.add(square)
        }
        return true
    }

    // Removes a piece at the row and column
    // Returns true if the spot is valid and non-empty, false otherwise
    fun remove(row: Int, column: Int): Boolean {
        if (!isValid(row, column))
            return false
        val pieceType: PieceType? = get(row, column)
        if (pieceType == null)
            return false
        grid[row][column] = null
        val square: Int = getSquare(row, column)
        when (pieceType) {
            PieceType.LIGHT_MAN -> lightMen.remove(square)
            PieceType.LIGHT_KING -> lightKings.remove(square)
            PieceType.DARK_MAN -> darkMen.remove(square)
            PieceType.DARK_KING -> darkKings.remove(square)
        }
        return true
    }

    // Replaces the piece type at the row and column with a new piece
    fun replace(row: Int, column: Int, pieceType: PieceType): Boolean {
        return remove(row, column) && add(row, column, pieceType)
    }

    // Create a clone of this PieceGrid
    fun clone(): PieceGrid {
        val pieceGridClone = PieceGrid(gridSize)
        for (lightMan in lightMen) {
            val row: Int = getRow(lightMan)
            val column: Int = getColumn(lightMan)
            pieceGridClone.add(row, column, PieceType.LIGHT_MAN)
        }
        for (lightKing in lightKings) {
            val row: Int = getRow(lightKing)
            val column: Int = getColumn(lightKing)
            pieceGridClone.add(row, column, PieceType.LIGHT_KING)
        }
        for (darkMan in darkMen) {
            val row: Int = getRow(darkMan)
            val column: Int = getColumn(darkMan)
            pieceGridClone.add(row, column, PieceType.DARK_MAN)
        }
        for (darkKing in darkKings) {
            val row: Int = getRow(darkKing)
            val column: Int = getColumn(darkKing)
            pieceGridClone.add(row, column, PieceType.DARK_KING)
        }
        return pieceGridClone
    }
}