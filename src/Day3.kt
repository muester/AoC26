import java.io.File

import kotlin.math.min
import kotlin.math.max

class Day3 {

    val file = File("input/Day3.txt")

    fun solve() {

        val grid = file.useLines { lines ->
            lines.map { line -> line.toList()}.toList()
        }

        var p1 = 0
        var p2 = 0

        for (i in grid.indices) {
            for (j in grid[i].indices) {

                if (grid[i][j] != '#') continue

                val kBound = min(grid.size - j + i,grid.size)
                for (k in i+1..< kBound) {

                    val lBound = max(k+j-grid.size+1,0)
                    for(l in j downTo lBound) {

                        if(grid[k][l] == '#' && grid[k+j-l][l+k-i] == '#' && grid[i+j-l][j+k-i] == '#') {
                            if (l == j) ++p1
                            ++p2
                        }
                    }
                }
            }
        }

        println("Day 3 results:")
        println("Part 1: $p1,  part 2: $p2.")
    }
}