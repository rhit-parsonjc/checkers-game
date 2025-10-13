class ErrorResult {
    private val errorMessage: String
    private val successful: Boolean
    private constructor(errorMessage: String, successful: Boolean) {
        this.errorMessage = errorMessage
        this.successful = successful
    }

    fun getErrorMessage(): String {
        return errorMessage
    }

    fun getSuccessful(): Boolean {
        return successful
    }

    companion object {
        fun errorBeginsOutOfBounds(): ErrorResult {
            return ErrorResult("Beginning square out of bounds", false)
        }

        fun errorMovesOutOfBounds(): ErrorResult {
            return ErrorResult("Moves out of bounds", false)
        }

        fun errorPieceNotFound(): ErrorResult {
            return ErrorResult("Piece to move not found", false)
        }

        fun errorMoveDarkManUp(): ErrorResult {
            return ErrorResult("Cannot move a dark man up", false)
        }

        fun errorMoveLightManDown(): ErrorResult {
            return ErrorResult("Cannot move a light man down", false)
        }

        fun errorMoveOntoOccupiedSpace(): ErrorResult {
            return ErrorResult("Cannot move onto an occupied space", false)
        }

        fun success(): ErrorResult {
            return ErrorResult("", true)
        }
    }
}