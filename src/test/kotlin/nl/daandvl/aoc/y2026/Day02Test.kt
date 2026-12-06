package nl.daandvl.aoc.y2026

import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.assertEquals

class Day02Test {
    private fun solve(program: String) = Day02().solve(listOf(program))

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource(
        "obbvb, 16",
        "roygbv, 11",
        "vbgyor, 30",
        "vvvvvv, 35",
    )
    fun `part 1 distance`(program: String, distance: Long) {
        assertEquals(distance, solve(program).part1)
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource(
        "rybryb, 32",
        "vrvbvg, 33",
        "groovyyoyo, 55",
        "roygbvroygbvroygbv, 103",
    )
    fun `part 2 rearranged distance`(program: String, distance: Long) {
        assertEquals(distance, solve(program).part2)
    }
}
