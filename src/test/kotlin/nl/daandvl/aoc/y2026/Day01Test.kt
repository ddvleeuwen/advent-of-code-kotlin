package nl.daandvl.aoc.y2026

import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {
    private val example = """
        57
        57
        55
        57
        76
        78
        57
        45
        43
        78
        43
        76
        43
        78
        57
        45
        57
        76
        43
        43
        76
    """.trimIndent().lines()

    @Test
    fun `example answers`() {
        val answer = Day01().solve(example)

        assertEquals(186276L, answer.part1)
        assertEquals(193050L, answer.part2)
    }
}
