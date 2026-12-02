import java.io.File

class Day2 {

    val file = File("input/Day2.txt")

    fun calculateResult(input: List<Int>): Int {

        var last = 0

        return input.sumOf { curr ->
            val wrap = if(curr <= last) 6 else 0
            val jump = curr - last
            last = curr
            jump + wrap
        }
    }

    fun solve() {

        val translationTable = mapOf('r' to 0, 'o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5)

        val partOneInput = file.readText().map { ch -> translationTable[ch]!!}
        val partTwoInput = partOneInput.sortedByDescending { (it + 6) % 7}

        val p1 = calculateResult(partOneInput)
        val p2 = calculateResult(partTwoInput)

        println("Day 2 results:")
        println("Part 1: $p1  part 2: $p2.")
    }
}