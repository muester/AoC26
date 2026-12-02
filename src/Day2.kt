import java.io.File

class Day2 {

    val file = File("input/Day2.txt")

    fun translateChar(char: Char): Int = when (char) {
        'r' -> 0
        'o' -> 1
        'y' -> 2
        'g' -> 3
        'b' -> 4
        'v' -> 5
        else -> throw IllegalArgumentException("Unknown color $char!")
    }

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

        val partOneInput = file.readText().map { ch -> translateChar(ch) }
        val partTwoInput = partOneInput.sortedByDescending { (it + 6) % 7}

        val p1 = calculateResult(partOneInput)
        val p2 = calculateResult(partTwoInput)

        println("Day 2 results:")
        println("Part 1: $p1  part 2: $p2.")
    }
}