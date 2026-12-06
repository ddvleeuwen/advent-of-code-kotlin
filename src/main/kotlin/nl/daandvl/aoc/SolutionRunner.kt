package nl.daandvl.aoc

import nl.daandvl.aoc.y2026.Day01
import nl.daandvl.aoc.y2026.Day02
import nl.daandvl.aoc.y2026.Day03
import nl.daandvl.aoc.y2026.Day04
import nl.daandvl.aoc.y2026.Day05
import kotlin.io.path.Path
import kotlin.io.path.absolute
import kotlin.io.path.createFile
import kotlin.io.path.createParentDirectories
import kotlin.io.path.exists
import kotlin.io.path.readLines

object SolutionRunner {
    private const val INPUT_DIR = "input"

    private val solutions: List<Solution> = listOf(
        Day01(),
        Day02(),
        Day03(),
        Day04(),
        Day05()
    )

    fun runAll() {
        solutions.forEach(::run)
    }

    fun run(solution: Solution) {
        val file = Path(INPUT_DIR, "${solution.year}-day-${solution.day}.txt")
        if (!file.exists()) {
            file.createParentDirectories().createFile()
            println("Input file not found, created empty file: ${file.absolute()}")
            println("Paste your input into it and run again.")
            return
        }

        val answer = solution.solve(file.readLines())

        println("-".repeat(48))
        println("# ${solution.year} Day ${solution.day}")
        answer.part1?.let { println("Part 1: $it") }
        answer.part2?.let { println("Part 2: $it") }
    }
}
