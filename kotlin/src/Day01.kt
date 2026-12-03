class Day01 : Day(1) {
    override fun part1(): Number {
        val ids = readInput().map { it.toInt() }
        val mostFrequent = ids.toSet().sortedByDescending { uniqueId -> ids.count { it == uniqueId } }.take(3)
        return mostFrequent.reduceRight { id, acc -> acc * id }
    }

    override fun part2(): Number {
        val ids = readInput().map { it.toInt() }
        val mostFrequent = ids.toSet().sortedBy { uniqueId -> ids.count { it == uniqueId } }.take(3)
        return mostFrequent.reduceRight { id, acc -> acc * id }
    }
}
