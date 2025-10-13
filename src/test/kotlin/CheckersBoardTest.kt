import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class CheckersBoardTest {
    @Test
    fun lightManMovesDiagonallyForward() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(5, 2, PieceType.LIGHT_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(5, 2)
        /*
        --------
        --------
        --------
        --------
        -*-*----
        --l-----
        --------
        --------
        */
        assertEquals(2, moves.size)
        for (i in 0..1) {
            val move: Move = moves[i]
            assertEquals(5, move.row)
            assertEquals(2, move.column)
            assertNotEquals(Direction.DOWN_LEFT, move.direction)
            assertNotEquals(Direction.DOWN_RIGHT, move.direction)
        }
        assertNotEquals(moves[0].direction, moves[1].direction)
    }

    @Test
    fun lightKingMovesDiagonally() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(1, 4, PieceType.LIGHT_KING)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(1, 4)
        /*
        ---*-*--
        ----L---
        ---*-*--
        --------
        --------
        --------
        --------
        --------
        */
        assertEquals(4, moves.size)
        for (i in 0..3) {
            val move: Move = moves[i]
            assertEquals(1, move.row)
            assertEquals(4, move.column)
        }
        assertNotEquals(moves[0].direction, moves[1].direction)
        assertNotEquals(moves[0].direction, moves[2].direction)
        assertNotEquals(moves[0].direction, moves[3].direction)
        assertNotEquals(moves[1].direction, moves[2].direction)
        assertNotEquals(moves[1].direction, moves[3].direction)
        assertNotEquals(moves[2].direction, moves[3].direction)
    }

    @Test
    fun darkManMovesDiagonallyBackward() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(6, 1, PieceType.DARK_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(6, 1)
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        -d------
        *-*-----
        */
        assertEquals(2, moves.size)
        for (i in 0..1) {
            val move: Move = moves[i]
            assertEquals(6, move.row)
            assertEquals(1, move.column)
            assertNotEquals(Direction.UP_LEFT, move.direction)
            assertNotEquals(Direction.UP_RIGHT, move.direction)
        }
        assertNotEquals(moves[0].direction, moves[1].direction)
    }

    @Test
    fun darkKingMovesDiagonally() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(1, 6, PieceType.DARK_KING)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(1, 6)
        /*
        -----*-*
        ------D-
        -----*-*
        --------
        --------
        --------
        --------
        --------
        */
        assertEquals(4, moves.size)
        for (i in 0..3) {
            val move: Move = moves[i]
            assertEquals(1, move.row)
            assertEquals(6, move.column)
        }
        assertNotEquals(moves[0].direction, moves[1].direction)
        assertNotEquals(moves[0].direction, moves[2].direction)
        assertNotEquals(moves[0].direction, moves[3].direction)
        assertNotEquals(moves[1].direction, moves[2].direction)
        assertNotEquals(moves[1].direction, moves[3].direction)
        assertNotEquals(moves[2].direction, moves[3].direction)
    }

    @Test
    fun lightManCannotGoOffRightEdge() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(6, 7, PieceType.LIGHT_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(6, 7)
        /*
        --------
        --------
        --------
        --------
        --------
        ------*-
        -------l
        --------
        */
        assertEquals(1, moves.size)
        val move: Move = moves[0]
        assertEquals(6, move.row)
        assertEquals(7, move.column)
        assertEquals(Direction.UP_LEFT, move.direction)
    }

    @Test
    fun lightKingCannotGoOffRightOrTopEdge() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(0, 7, PieceType.LIGHT_KING)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(0, 7)
        /*
        -------L
        ------*-
        --------
        --------
        --------
        --------
        --------
        --------
        */
        assertEquals(1, moves.size)
        val move: Move = moves[0]
        assertEquals(0, move.row)
        assertEquals(7, move.column)
        assertEquals(Direction.DOWN_LEFT, move.direction)
    }

    @Test
    fun darkManCannotGoOffLeftEdge() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(5, 0, PieceType.DARK_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(5, 0)
        /*
        --------
        --------
        --------
        --------
        --------
        d-------
        -*------
        --------
        */
        assertEquals(1, moves.size)
        val move: Move = moves[0]
        assertEquals(5, move.row)
        assertEquals(0, move.column)
        assertEquals(Direction.DOWN_RIGHT, move.direction)
    }

    @Test
    fun darkKingCannotGoOffBottomEdge() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(7, 4, PieceType.DARK_KING)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(7, 4)
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        ---*-*--
        ----D---
        */
        assertEquals(2, moves.size)
        for (i in 0..1) {
            val move: Move = moves[i]
            assertEquals(7, move.row)
            assertEquals(4, move.column)
            assertNotEquals(Direction.DOWN_LEFT, move.direction)
            assertNotEquals(Direction.DOWN_RIGHT, move.direction)
        }
        assertNotEquals(moves[0].direction, moves[1].direction)
    }

    /*


    @Test
    fun lightManCannotGoOffRightEdge() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(6, 7, PieceType.LIGHT_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(6, 7)
        /*
        --------
        --------
        --------
        --------
        --------
        ------*-
        -------l
        --------
        */
        assertEquals(1, moves.size)
        val move: Move = moves[0]
        assertEquals(6, move.row)
        assertEquals(7, move.column)
        assertEquals(Direction.UP_LEFT, move.direction)
    }
    */

    @Test
    fun lightManBlockedByPiece() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(4, 3, PieceType.LIGHT_MAN)
        pieceGrid.add(3, 2, PieceType.LIGHT_KING)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(4, 3)
        /*
        --------
        --------
        --------
        --L-*---
        ---l----
        --------
        --------
        --------
        */
        assertEquals(1, moves.size)
        val move: Move = moves[0]
        assertEquals(4, move.row)
        assertEquals(3, move.column)
        assertEquals(Direction.UP_RIGHT, move.direction)
    }

    @Test
    fun lightKingBlockedByOtherPieces() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(3, 2, PieceType.LIGHT_KING)
        pieceGrid.add(4, 1, PieceType.DARK_KING)
        pieceGrid.add(2, 3, PieceType.LIGHT_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(3, 2)
        /*
        --------
        --------
        -*-l----
        --L-----
        -D-*----
        --------
        --------
        --------
        */
        assertEquals(2, moves.size)
        for (i in 0..1) {
            val move: Move = moves[i]
            assertEquals(3, move.row)
            assertEquals(2, move.column)
            assertNotEquals(Direction.UP_RIGHT, move.direction)
            assertNotEquals(Direction.DOWN_LEFT, move.direction)
        }
        assertNotEquals(moves[0].direction, moves[1].direction)
    }

    @Test
    fun darkManBlockedByOtherPieces() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(0, 3, PieceType.DARK_MAN)
        pieceGrid.add(1, 2, PieceType.DARK_MAN)
        pieceGrid.add(1, 4, PieceType.DARK_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(0, 3)
        /*
        ---d----
        --d-d---
        --------
        --------
        --------
        --------
        --------
        --------
        */
        assertTrue(moves.isEmpty())
    }

    @Test
    fun noMovesForPieceNotOnBoard() {
        val pieceGrid: PieceGrid = PieceGrid()
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(0, 0)

        assertTrue(moves.isEmpty())
    }

    @Test
    fun noMovesForInvalidBeginningCoordinates() {
        val pieceGrid: PieceGrid = PieceGrid()
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)

        val moves: List<Move> = checkersBoard.getAllowedMoves(-5, 3)

        assertTrue(moves.isEmpty())
    }

    @Test
    fun moveLightManUpLeft() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(5, 2, PieceType.LIGHT_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)
        val move: Move = Move(5, 2, Direction.UP_LEFT)
        /*
        --------
        --------
        --------
        --------
        -*------
        --l-----
        --------
        --------
        */

        val success: Boolean = checkersBoard.applyMove(move).getSuccessful()

        assertTrue(success)
        assertNull(pieceGrid.get(5, 2))
        assertEquals(PieceType.LIGHT_MAN, pieceGrid.get(4, 1))
    }

    @Test
    fun moveLightKingDownRight() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(0, 5, PieceType.LIGHT_KING)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)
        val move: Move = Move(0, 5, Direction.DOWN_RIGHT)
        /*
        -----L--
        ------*-
        --------
        --------
        --------
        --------
        --------
        --------
        */

        val success: Boolean = checkersBoard.applyMove(move).getSuccessful()

        assertTrue(success)
        assertNull(pieceGrid.get(0, 5))
        assertEquals(PieceType.LIGHT_KING, pieceGrid.get(1, 6))
    }

    @Test
    fun moveDarkManDownLeft() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(1, 7, PieceType.DARK_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)
        val move: Move = Move(1, 7, Direction.DOWN_LEFT)
        /*
        --------
        -------d
        ------*-
        --------
        --------
        --------
        --------
        --------
        */

        val success: Boolean = checkersBoard.applyMove(move).getSuccessful()

        assertTrue(success)
        assertNull(pieceGrid.get(1, 7))
        assertEquals(PieceType.DARK_MAN, pieceGrid.get(2, 6))
    }

    @Test
    fun moveDarkKingUpRight() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(4, 5, PieceType.DARK_KING)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)
        val move: Move = Move(4, 5, Direction.UP_RIGHT)
        /*
        --------
        --------
        --------
        ------*-
        -----D--
        --------
        --------
        --------
        */

        val success: Boolean = checkersBoard.applyMove(move).getSuccessful()

        assertTrue(success)
        assertNull(pieceGrid.get(4, 5))
        assertEquals(PieceType.DARK_KING, pieceGrid.get(3, 6))
    }

    @Test
    fun crownLightManUpRight() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(1, 4, PieceType.LIGHT_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)
        val move: Move = Move(1, 4, Direction.UP_RIGHT)
        /*
        -----*--
        ----l---
        --------
        --------
        --------
        --------
        --------
        --------
        */

        val success: Boolean = checkersBoard.applyMove(move).getSuccessful()

        assertTrue(success)
        assertNull(pieceGrid.get(1, 4))
        assertEquals(PieceType.LIGHT_KING, pieceGrid.get(0, 5))
    }

    @Test
    fun crownDarkManDownLeft() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(6, 1, PieceType.DARK_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)
        val move: Move = Move(6, 1, Direction.DOWN_LEFT)
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        -d------
        *-------
        */

        val success: Boolean = checkersBoard.applyMove(move).getSuccessful()

        assertTrue(success)
        assertNull(pieceGrid.get(6, 1))
        assertEquals(PieceType.DARK_KING, pieceGrid.get(7, 0))
    }

    @Test
    fun doNotPerformInvalidMove() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(7, 0, PieceType.DARK_MAN)
        pieceGrid.add(6, 1, PieceType.DARK_MAN)
        val checkersBoard: CheckersBoard = CheckersBoard(pieceGrid)
        val move: Move = Move(7, 0, Direction.UP_RIGHT)
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        -d------
        d-------
        */

        val success: Boolean = checkersBoard.applyMove(move).getSuccessful()
        assertFalse(success)
        assertEquals(PieceType.DARK_MAN, pieceGrid.get(7, 0))
        assertEquals(PieceType.DARK_MAN, pieceGrid.get(6, 1))
    }
}