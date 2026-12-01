import java.io.File

class Day1 {

    val file = File("input/Day1.txt")

    fun solve() {

        val sortedData = file.useLines { lines ->
            lines.map { line -> line.toInt() }.groupingBy { it }.eachCount()
        }.entries.sortedByDescending { it.value }.map { it.key }

        val p1 = sortedData.take(3).reduce { acc, i -> acc * i }
        val p2 = sortedData.takeLast(3).reduce { acc, i -> acc * i }


        println("Day 1 results:")
        println("Part 1: $p1  part 2: $p2.")
    }
}
