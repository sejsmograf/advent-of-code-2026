import java.nio.file.Path

abstract class Day(
    private val dayNumber: Int,
) {
    abstract fun part1(): Number

    abstract fun part2(): Number

    fun run() {
        println("silver: ${part1()}")
        println("gold:   ${part2()}")
    }

    fun readInput(isSampleInput: Boolean = false): List<String> {
        val inputDir: Path = Path.of("../input")
        return inputDir.resolve(inputFileName(isSampleInput)).toFile().readLines()
    }

    private fun inputFileName(isSampleInput: Boolean) = if (isSampleInput) "${paddedDay()}-sample.txt" else "${paddedDay()}.txt"

    private fun paddedDay() = if (dayNumber < 10) "0$dayNumber" else "$dayNumber"
}
