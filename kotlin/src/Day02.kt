class Day02 : Day(2) {
    override fun part1(): Number {
        val programSteps = readInput().single()
        var currentColor = 'r'
        var stepsTaken = 0

        programSteps.forEach { waypoint ->
            val requiredIndex = WAYPOINT_ORDER.indexOf(waypoint)
            stepsTaken += findColorDistance(currentColor, waypoint)
            currentColor = waypoint
        }

        return stepsTaken
    }

    override fun part2(): Number {
        val programSteps = readInput().single()
        val uniqueColors = programSteps.toList().toMutableSet()
        var currentColor = 'r'
        var distanceLost = 0

        for (i in uniqueColors.indices) {
            val colorsByBiggestDistance =
                uniqueColors
                    .map { nextColor ->
                        Pair(nextColor, findColorDistance(currentColor, nextColor))
                    }.sortedByDescending { it.second }
            val (first, second) = colorsByBiggestDistance.first()
            uniqueColors.remove(first)
            distanceLost += (6 - second)
            currentColor = first
        }

        return programSteps.length * 6 - distanceLost
    }

    private fun findColorDistance(
        currentColor: Char,
        nextColor: Char,
    ): Int {
        val currentColorIndex = WAYPOINT_ORDER.indexOf(currentColor)
        val nextColorIndex = WAYPOINT_ORDER.indexOf(nextColor)

        return if (nextColorIndex > currentColorIndex) {
            nextColorIndex - currentColorIndex
        } else {
            WAYPOINT_ORDER.length - (currentColorIndex - nextColorIndex)
        }
    }

    companion object {
        private const val WAYPOINT_ORDER = "roygbv"
    }
}
