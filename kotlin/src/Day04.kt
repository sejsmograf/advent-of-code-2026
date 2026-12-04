class Day04 : Day(4) {
    override fun part1(): Number =
        readInput().sumOf { barCode ->
            barCodeCost(barCode)
        }

    override fun part2(): Number = barCodeCost(readInput().joinToString(""))

    private fun barCodeCost(barCode: String): Int {
        for (i in 1.rangeUntil(barCode.length)) {
            if (findRepeatingPattern(barCode, i)) {
                return i
            }
        }
        return barCode.length
    }

    private fun findRepeatingPattern(
        barCode: String,
        patternSize: Int,
    ): Boolean {
        val extendedBarCode = barCode + "?".repeat(patternSize)
        val windows = extendedBarCode.windowed(patternSize)

        var requiredWindow = "?".repeat(patternSize).toMutableList()
        for (i in windows.indices step patternSize) {
            val atIndex = windows[i]
            atIndex.forEachIndexed { index, ch ->
                if (ch != '?') {
                    val requiredAt = requiredWindow[index]
                    if (requiredAt != '?' && requiredAt != ch) {
                        return false
                    }
                    requiredWindow[index] = ch
                }
            }
        }

        return true
    }
}
