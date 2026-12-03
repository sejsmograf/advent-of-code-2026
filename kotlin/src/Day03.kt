class Day03 : Day(3) {
    override fun part1(): Number {
        val coords = treeCoordinates(readInput(false))

        return coords.sumOf { topLeft ->
            coords.filter { it.first == topLeft.first && it.second > topLeft.second }.sumOf { topRight ->
                val distance = topRight.second - topLeft.second
                val bottomLeft = coords.find { it.first == topLeft.first + distance && it.second == topLeft.second }
                val bottomRight = coords.find { it.first == topLeft.first + distance && it.second == topRight.second }
                if (bottomLeft != null && bottomRight != null) 1 else 0
            }
        }
    }

    private fun treeCoordinates(input: List<String>) =
        input.flatMapIndexed { lineIndex, line -> treesInLine(line).map { Pair(lineIndex, it) } }

    private fun treesInLine(line: String) = line.mapIndexedNotNull { charIndex, char -> charIndex.takeIf { char == '#' } }

    override fun part2(): Number = 0
}
