import java.io.File
import kotlin.math.sqrt


class Day4 {

    val file = File("input/Day4.txt")

    fun divisors(num: Int) : Pair<Int,Int> {
        for(d in 2..sqrt(num.toDouble()).toInt()) {
            if(num % d == 0) {
                return Pair(d,num/d)
            }
        }
        return Pair(num, num)
    }

    fun gradeLine(line: String): Int {

        var minimum = line.toSet().size
        if('?' in line) {
            --minimum
            if(minimum == 0) {
                return 1
            }
        }

        val steps = hashSetOf<Int>()

        for (i in line.indices) {
            if(line[i] == '?') continue
            for(j in i+1..< line.length) {

                if(steps.contains(j-i)) continue

                if(line[j] == '?') continue
                if (line[i] != line[j]) {
                    val queue = ArrayDeque<Int>()
                    queue.add(j-i)

                    while(queue.isNotEmpty()) {

                        val current = queue.removeFirst()

                        if(steps.contains(current)) continue
                        else steps.add(current)

                        val (first, second) = divisors(current)
                        queue.add(first)
                        queue.add(second)
                    }
                }
            }
        }

        for(length in minimum..< line.length) {
            if(length !in steps) return length
        }
        return line.length
    }

    fun solve() {
        val lines = file.readLines()

        val p1 = lines.sumOf { gradeLine(it) }
        val p2 = gradeLine(lines.reduce { acc, i -> acc + i })

        println("Day 4 results:")
        println("Part 1: $p1,  part 2: $p2.")
    }
}