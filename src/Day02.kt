import kotlin.math.max

@OptIn(ExperimentalStdlibApi::class)
fun main() {
    fun part1(input: List<String>): Int {
        var position = 0
        val program = input.first().toCharArray()
        for (instruction in program) {
            val waypoint: Waypoint? = Waypoint.fromSymbol(instruction)
            val increment: Int = 6 - ((waypoint?.decrement?.plus(position.mod(6)))?.mod(6) ?: TODO())
            position += increment
        }
        return position
    }

    fun part2(input: List<String>): Int {
        val program = input.first().toCharArray().toList().groupingBy { it }.eachCount()
        var distance = 0
        for(waypoint in Waypoint.entries) {
            val iterations = program.getOrElseIfMissing(waypoint.symbol) { 0 }
            if (iterations > 0) {
                distance += 6 - (waypoint.decrement.plus(distance.mod(6))).mod(6) + 6.times(max(0, iterations-1))
            }
        }
        return distance
    }

    // Test if implementation meets criteria from the description:
    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)

    check(part2(listOf("vrvbvg")) == 33)
    check(part2(listOf("groovyyoyo")) == 55)
    check(part2(listOf("roygbvroygbvroygbv")) == 103)

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}

enum class Waypoint(val symbol: Char, val decrement: Int) {
    RED('r',0),
    VIOLET('v',1),
    BLUE('b',2),
    GREEN('g',3),
    YELLOW('y',4),
    ORANGE('o',5);

    companion object {
        fun fromSymbol(symbol: Char): Waypoint? =
            entries.find { it.symbol == symbol }
    }
}