class Day03: Day(3) {

    override fun part1(): Number {
        val treePairsGrid = readInput().map { line -> treePairsInHorizontalLine(treesInHorizontalLine(line)) }

        return treePairsGrid.flatMapIndexed { lineIndex, treePairsInLine -> 
            treePairsInLine.map { treePair ->
                val treeDistance = treePair.second - treePair.first
                val lookUpLineIndex = lineIndex + treeDistance
                treePairsGrid.getOrNull(lookUpLineIndex)?.count { pair -> pair == treePair } ?: 0
            }
        }.sum()
    }

    private fun treePairsInHorizontalLine(treeLine: List<Int>) =
        treeLine.flatMapIndexed { i, treeIndex ->
            (i+1).rangeUntil(treeLine.size).map { j ->
                Pair(treeIndex, treeLine[j])
            }
        }

    private fun treesInHorizontalLine(line: String) = 
        line.mapIndexedNotNull { charIndex, char -> charIndex.takeIf { char == '#' } }



    override fun part2(): Number {
        return 0
    }
} 
