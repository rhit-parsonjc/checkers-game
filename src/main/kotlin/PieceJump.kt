/*
This represents a move containing one or more jumps.
Make sure that the jumps are valid before constructing an object.
*/
data class PieceJump(val piece: Piece, val jumpDirections: List<Direction>)