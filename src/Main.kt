//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val game = Game()
    game.displayBoard()
    val simpleMoves: List<PieceSimpleMove> = game.getAllowedSimpleMoves()
    println(simpleMoves.size)
    simpleMoves.forEach { simpleMove ->
        print("${simpleMove.piece.position.row}, ${simpleMove.piece.position.column}")
        println(" to ${simpleMove.newPosition.row}, ${simpleMove.newPosition.column}")
    }
}