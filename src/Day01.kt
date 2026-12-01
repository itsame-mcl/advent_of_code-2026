fun main() {
    fun part1(input: List<String>): Int {
        val frequenciesByValue = input.groupingBy { it }.eachCount().toList().sortedBy { (_, value) -> value }
        return frequenciesByValue.takeLast(3).map { (key, _) -> key.toInt() }.reduce { acc, i -> acc*i }
    }

    fun part2(input: List<String>): Int {
        val frequenciesByValue = input.groupingBy { it }.eachCount().toList().sortedBy { (_, value) -> value }
        return frequenciesByValue.take(3).map { (key, _) -> key.toInt() }.reduce { acc, i -> acc*i }
    }

    // Test if implementation meets criteria from the description, like:
    // check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    // val testInput = readInput("Day01_test")
    // check(part1(testInput) == 1)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
