import java.io.File

class Day5 {

    val file = File("input/Day5.txt")

    fun processCommand(command: String, register: Int): Int {

        if(command == "oct") {
            return register.toString(8).toInt()
        }

        if(command == "bksp") {
            return register / 10
        }

        if(command.contains("->")) {
            val (left, right) = command.split("->")
            return register.toString().replace(left,right).toInt()
        }

        if(command[0] == '*') {
            return register * command.substring(1).toInt()
        }

        if(command[0] == '/') {
            return register / command.substring(1).toInt()
        }

        if(register == 0) {
            return command.toInt()
        }

        return (register.toString() + command).toInt()
    }

    fun calculateResult(commands: List<String>, partOne: Boolean): Int {
        val visited = hashSetOf<Int>()

        val queue = ArrayDeque<Pair<Int, Int>>()

        queue.add(Pair(0,3))

        while (queue.isNotEmpty()) {
            val (floor, actions) = queue.removeFirst()

            if(visited.contains(floor)) {
                continue
            } else {
                visited.add(floor)
            }

            if(actions == 0) {
                continue
            }

            for(command in commands) {
                if(partOne) {
                    queue.add(Pair(processCommand(command,floor), actions-1))
                } else {
                    val newFloor = processCommand(command, floor)
                    if (newFloor < 10000) {
                        queue.add(Pair(newFloor, actions))
                    }
                }
            }
        }
        return visited.sum()
    }

    fun solve() {

        val commandRegex = """\[(.*?)\]""".toRegex()
        val commands = commandRegex.findAll(file.readLines()[0]).map {it.groupValues[1]}.toList()

        val p1 = calculateResult(commands, partOne = true)
        val p2 = calculateResult(commands, partOne = false)

        println("Day 5 results:")
        println("Part 1: $p1,  part 2: $p2.")
    }
}