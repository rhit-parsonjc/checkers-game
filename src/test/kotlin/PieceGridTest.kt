import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class PieceGridTest {
    @Test
    fun constructsGridWithDefaultSize() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        */

        assertEquals(8, pieceGrid.getGridSize())
    }

    @Test
    fun constructsGridWithCustomSize() {
        val pieceGrid: PieceGrid = PieceGrid(5)
        /*
        -----
        -----
        -----
        -----
        -----
        */

        assertEquals(5, pieceGrid.getGridSize())
    }

    @Test
    fun squareOnGridIsValid() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
        --------
        --------
        -----X--
        --------
        --------
        --------
        --------
        --------
        */

        assertTrue(pieceGrid.isValid(2, 5))
    }

    @Test
    fun zeroRowIsValid() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
        ---X----
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        */

        assertTrue(pieceGrid.isValid(0, 3))
    }

    @Test
    fun zeroColumnIsValid() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        X-------
        --------
        */

        assertTrue(pieceGrid.isValid(6, 0))
    }

    @Test
    fun negativeRowIsInvalid() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
               X
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        */

        assertFalse(pieceGrid.isValid(-1, 7))
    }

    @Test
    fun negativeColumnIsInvalid() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
         --------
         --------
         --------
         --------
        X--------
         --------
         --------
         --------
        */

        assertFalse(pieceGrid.isValid(4, -1))
    }

    @Test
    fun lastRowIsValid() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        --X-----
        */

        assertTrue(pieceGrid.isValid(7, 2))
    }

    @Test
    fun lastColumnIsValid() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
        --------
        -------X
        --------
        --------
        --------
        --------
        --------
        --------
        */

        assertTrue(pieceGrid.isValid(1, 7))
    }

    @Test
    fun gridSizeRowIsInvalid() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        --------
             X
        */

        assertFalse(pieceGrid.isValid(8, 5))
    }

    @Test
    fun gridSizeColumnIsInvalid() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
        --------
        --------
        --------
        --------
        --------
        --------X
        --------
        --------
        */

        assertFalse(pieceGrid.isValid(5, 8))
    }

    @Test
    fun constructsEmptyGrid() {
        val pieceGrid: PieceGrid = PieceGrid(3)
        /*
        ---
        ---
        ---
        */

        for (r in 0..2) {
            for (c in 0..2) {
                assertNull(pieceGrid.get(r, c))
            }
        }
        assertTrue(pieceGrid.getLightMen().isEmpty())
        assertTrue(pieceGrid.getLightKings().isEmpty())
        assertTrue(pieceGrid.getDarkMen().isEmpty())
        assertTrue(pieceGrid.getDarkKings().isEmpty())
    }

    @Test
    fun addLightMan() {
        val pieceGrid: PieceGrid = PieceGrid()

        val success: Boolean = pieceGrid.add(1, 4, PieceType.LIGHT_MAN)
        /*
        --------
        ----l---
        --------
        --------
        --------
        --------
        --------
        --------
        */

        assertTrue(success)
        assertEquals(PieceType.LIGHT_MAN, pieceGrid.get(1, 4))
        val lightMen: List<List<Int>> = pieceGrid.getLightMen()
        assertEquals(1, lightMen.size)
        assertEquals(1, lightMen[0][0])
        assertEquals(4, lightMen[0][1])
    }

    @Test
    fun addLightKing() {
        val pieceGrid: PieceGrid = PieceGrid()

        val success: Boolean = pieceGrid.add(5, 5, PieceType.LIGHT_KING)
        /*
        --------
        --------
        --------
        --------
        --------
        -----L--
        --------
        --------
        */

        assertTrue(success)
        assertEquals(PieceType.LIGHT_KING, pieceGrid.get(5, 5))
        val lightKings: List<List<Int>> = pieceGrid.getLightKings()
        assertEquals(1, lightKings.size)
        assertEquals(5, lightKings[0][0])
        assertEquals(5, lightKings[0][1])
    }

    @Test
    fun addDarkMan() {
        val pieceGrid: PieceGrid = PieceGrid()

        val success: Boolean = pieceGrid.add(7, 3, PieceType.DARK_MAN)
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        ---d----
        */

        assertTrue(success)
        assertEquals(PieceType.DARK_MAN, pieceGrid.get(7, 3))
        val darkMen: List<List<Int>> = pieceGrid.getDarkMen()
        assertEquals(1, darkMen.size)
        assertEquals(7, darkMen[0][0])
        assertEquals(3, darkMen[0][1])
    }

    @Test
    fun addDarkKing() {
        val pieceGrid: PieceGrid = PieceGrid()

        val success: Boolean = pieceGrid.add(2, 6, PieceType.DARK_KING)
        /*
        --------
        --------
        ------D-
        --------
        --------
        --------
        --------
        --------
        */

        assertTrue(success)
        assertEquals(PieceType.DARK_KING, pieceGrid.get(2, 6))
        val darkKings: List<List<Int>> = pieceGrid.getDarkKings()
        assertEquals(1, darkKings.size)
        assertEquals(2, darkKings[0][0])
        assertEquals(6, darkKings[0][1])
    }

    @Test
    fun cannotAddPieceToInvalidSquare() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
           X




        --------
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        */

        val success: Boolean = pieceGrid.add(-5, 3, PieceType.DARK_MAN)

        assertFalse(success)
    }

    @Test
    fun cannotAddPieceToNonemptySquare() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(7, 5, PieceType.DARK_KING)
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        -----D--
        */

        val success: Boolean = pieceGrid.add(7, 5, PieceType.LIGHT_MAN)

        assertFalse(success)
    }

    @Test
    fun cannotGetPieceAtInvalidSquare() {
        val pieceGrid: PieceGrid = PieceGrid()
        /*
        --------
        --------
        --------X
        --------
        --------
        --------
        --------
        --------
        */

        val piece: PieceType? = pieceGrid.get(2, 8)

        assertNull(piece)
    }

    @Test
    fun removeLightMan() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(2, 7, PieceType.LIGHT_MAN)
        pieceGrid.add(4, 6, PieceType.LIGHT_MAN)
        pieceGrid.add(3, 2, PieceType.LIGHT_MAN)

        val success: Boolean = pieceGrid.remove(4, 6)
        /*
        --------
        --------
        -------l
        --l-----
        ------x-
        --------
        --------
        --------
        */

        assertTrue(success)
        assertNull(pieceGrid.get(4, 6))
        val lightMen: List<List<Int>> = pieceGrid.getLightMen()
        assertEquals(2, lightMen.size)
    }

    @Test
    fun removeLightKing() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(7, 3, PieceType.LIGHT_KING)

        val success: Boolean = pieceGrid.remove(7, 3)
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        ---x----
        */

        assertTrue(success)
        assertNull(pieceGrid.get(7, 3))
        val lightKings: List<List<Int>> = pieceGrid.getLightKings()
        assertTrue(lightKings.isEmpty())
    }

    @Test
    fun removeDarkMan() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(0, 0, PieceType.DARK_MAN)
        pieceGrid.add(7, 7, PieceType.DARK_MAN)

        val success: Boolean = pieceGrid.remove(0, 0)
        /*
        x-------
        --------
        --------
        --------
        --------
        --------
        --------
        -------d
        */

        assertTrue(success)
        assertNull(pieceGrid.get(0, 0))
        val darkMen: List<List<Int>> = pieceGrid.getDarkMen()
        assertEquals(1, darkMen.size)
    }

    @Test
    fun removeDarkKing() {
        val pieceGrid: PieceGrid = PieceGrid()

        pieceGrid.add(3, 3, PieceType.DARK_KING)
        pieceGrid.add(3, 4, PieceType.DARK_KING)
        pieceGrid.add(4, 3, PieceType.DARK_KING)
        pieceGrid.add(4, 4, PieceType.DARK_KING)

        val success: Boolean = pieceGrid.remove(4, 3)
        /*
        --------
        --------
        --------
        ---DD---
        ---xD---
        --------
        --------
        --------
        */

        assertTrue(success)
        assertNull(pieceGrid.get(4, 3))
        val darkKings: List<List<Int>> = pieceGrid.getDarkKings()
        assertEquals(3, darkKings.size)
    }

    @Test
    fun cannotRemoveFromInvalidSquare() {
        val pieceGrid: PieceGrid = PieceGrid()

        val success: Boolean = pieceGrid.remove(0, 8)
        /*
        --------x
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        */

        assertFalse(success)
    }

    @Test
    fun cannotRemoveNonexistentPiece() {
        val pieceGrid: PieceGrid = PieceGrid()

        val success: Boolean = pieceGrid.remove(5, 7)
        /*
        --------
        --------
        --------
        --------
        --------
        -------x
        --------
        --------
        */

        assertFalse(success)
    }

    @Test
    fun replacePiece() {
        val pieceGrid: PieceGrid = PieceGrid()
        pieceGrid.add(6, 0, PieceType.LIGHT_KING)
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        l-------
        --------
        */

        val success: Boolean = pieceGrid.replace(6, 0, PieceType.LIGHT_MAN)

        assertTrue(success)
    }

    @Test
    fun cannotReplaceOnInvalidSquare() {
        val pieceGrid: PieceGrid = PieceGrid()

        val success: Boolean = pieceGrid.replace(-1, -1, PieceType.DARK_KING)
        /*
        o
         --------
         --------
         --------
         --------
         --------
         --------
         --------
         --------
        */

        assertFalse(success)
    }

    @Test
    fun cannotReplaceNonexistentPiece() {
        val pieceGrid: PieceGrid = PieceGrid()

        val success: Boolean = pieceGrid.replace(7, 3, PieceType.DARK_MAN)
        /*
        --------
        --------
        --------
        --------
        --------
        --------
        --------
        ---o----
        */

        assertFalse(success)
    }

    @Test
    fun createsCloneOfGrid() {
        val pieceGrid: PieceGrid = PieceGrid()

        pieceGrid.add(0, 3, PieceType.LIGHT_MAN)
        pieceGrid.add(1, 1, PieceType.LIGHT_MAN)
        pieceGrid.add(4, 2, PieceType.LIGHT_KING)
        pieceGrid.add(2, 5, PieceType.DARK_MAN)
        pieceGrid.add(3, 3, PieceType.DARK_MAN)
        pieceGrid.add(7, 0, PieceType.DARK_MAN)
        pieceGrid.add(7, 7, PieceType.DARK_KING)
        /*
        ---l----
        -L------
        -----d--
        ---d----
        --L-----
        --------
        --------
        d------D
        */

        val pieceGridClone: PieceGrid = pieceGrid.clone()
        assertNotEquals(pieceGrid, pieceGridClone)
        assertEquals(PieceType.LIGHT_MAN, pieceGridClone.get(0, 3))
        assertEquals(PieceType.LIGHT_MAN, pieceGridClone.get(1, 1))
        assertEquals(PieceType.LIGHT_KING, pieceGridClone.get(4, 2))
        assertEquals(PieceType.DARK_MAN, pieceGridClone.get(2, 5))
        assertEquals(PieceType.DARK_MAN, pieceGridClone.get(3, 3))
        assertEquals(PieceType.DARK_MAN, pieceGridClone.get(7, 0))
        assertEquals(PieceType.DARK_KING, pieceGridClone.get(7, 7))
        assertEquals(2, pieceGridClone.getLightMen().size)
        assertEquals(1, pieceGridClone.getLightKings().size)
        assertEquals(3, pieceGridClone.getDarkMen().size)
        assertEquals(1, pieceGridClone.getDarkKings().size)
    }
}