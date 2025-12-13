package day08

fun main() {

}

fun getAnswer(input: String): Long {
    return 0
}

data class Position(
    val x: Int,
    val y: Int,
    val z: Int
)

fun getPositionFromLine(line: String): Position {
    val values = line.split(",")
    return Position(
        x = values[0].toInt(),
        y = values[1].toInt(),
        z = values[2].toInt()
    )
}