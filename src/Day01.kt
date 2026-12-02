

fun main() {
    fun part1(input: List<String>): Long {
        val map = mutableMapOf<Int, Int>()
        input.forEachIndexed { i, s ->
            val intValue = s.toInt()
            if (map.containsKey(intValue)) {
                map[intValue] = map[intValue]?.plus(1) ?: 0
            } else {
                map[intValue] = 1
            }
        }
        var mult = 1L
        val sorted = map.toList()
            .sortedByDescending { (_, value) -> value }
            .toMap().keys.take(3).forEach {
                println(it)
                mult *= it
            }
        println(mult)
        return mult
    }

    fun part2(input: List<String>): Long {
        val map = mutableMapOf<Int, Int>()
        input.forEachIndexed { i, s ->
            val intValue = s.toInt()
            if (map.containsKey(intValue)) {
                map[intValue] = map[intValue]?.plus(1) ?: 0
            } else {
                map[intValue] = 1
            }
        }
        var mult = 1L
        val sorted = map.toList()
            .sortedBy { (_, value) -> value }
            .toMap().keys.take(3).forEach {
                println(it)
                mult *= it
            }
        println(mult)
        return mult
    }


    // Read test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276L)

    check(part2(testInput) == 193050L)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    println("== Part 1 ==")
    part1(input).println()
    println("== Part 2 ==")
    part2(input).println()
}
