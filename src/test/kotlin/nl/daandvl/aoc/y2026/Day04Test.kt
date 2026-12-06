package nl.daandvl.aoc.y2026

import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day04Test {
    private fun solve(vararg barcodes: String) = Day04().solve(barcodes.toList())

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource(
        "rgbrgbrgbr, 3",
        "?rv, 2",
        "o??v???y, 5",
        "??bg?v??, 4",
        "??b?????, 1",
        "???, 1",
    )
    fun `part 1 minimum instructions per barcode`(barcode: String, instructions: Long) {
        assertEquals(instructions, solve(barcode).part1)
    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource(
        "r, 1",
        "rr, 1",
        "rg, 2",
        "rgr, 2",
        "rgbr, 3",
    )
    fun `part 1 minimum instructions for simple barcodes`(barcode: String, instructions: Long) {
        assertEquals(instructions, solve(barcode).part1)
    }

    @Test
    fun `part 1 example sums the instructions of every barcode`() {
        val answer = solve(
            "rgbrgbrgbr",
            "?rv",
            "o??v???y",
            "??bg?v??",
            "??b?????",
            "???",
        )

        assertEquals(16L, answer.part1)
    }

    @Test
    fun `part 2 joins all lines into one barcode`() {
        val answer = solve(
            "rro??",
            "?g",
            "?g???",
            "??r?????",
            "??g?",
            "??",
            "yy?v?o",
            "???v",
            "b?g??",
            "?y??v?or",
            "????r?o",
            "??",
            "?????",
            "?r??v?r",
        )

        assertEquals(16L, answer.part2)
    }
}
