fun main() {
    val game: Game = Game()
    game.displayBoard()
    val allowedMoves: Game.AllowedMoves = game.getAllowedMoves()
    println("SIMPLE MOVES:")
    for (simpleMove in allowedMoves.pieceSimpleMoves) {
        val simpleMovePiece: Piece = simpleMove.piece
        print("${simpleMovePiece.row}, ${simpleMovePiece.column} MOVE ")
        when (simpleMove.direction) {
            Direction.UP_LEFT -> println("UP LEFT")
            Direction.UP_RIGHT -> println("UP RIGHT")
            Direction.DOWN_LEFT -> println("DOWN LEFT")
            Direction.DOWN_RIGHT -> println("DOWN RIGHT")
        }
    }
    println("JUMPS:")
    for (jump in allowedMoves.pieceJumps) {
        val jumpPiece: Piece = jump.piece
        print("${jumpPiece.row}, ${jumpPiece.column} JUMP ")
        val jumpDirections: List<Direction> = jump.jumpDirections
        for (i in 0..jumpDirections.size-1) {
            val jumpDirection: Direction = jumpDirections[i]
            when (jumpDirection) {
                Direction.UP_LEFT -> print("UP LEFT")
                Direction.UP_RIGHT -> print("UP RIGHT")
                Direction.DOWN_LEFT -> print("DOWN LEFT")
                Direction.DOWN_RIGHT -> print("DOWN RIGHT")
            }
            if (i == jumpDirections.size - 1)
                println("")
            else
                print(" ")
        }
    }
}