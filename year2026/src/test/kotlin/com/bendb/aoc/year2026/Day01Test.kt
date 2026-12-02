package com.bendb.aoc.year2026

import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {
    val sampleInput: String
      get() = """
           |57
           |57
           |55
           |57
           |76
           |78
           |57
           |45
           |43
           |78
           |43
           |76
           |43
           |78
           |57
           |45
           |57
           |76
           |43
           |43
           |76
        """.trimMargin()

    val testInput: String
      get() = javaClass.classLoader.getResource("day01/input.txt")!!.readText()

    @Test
    fun testPartOne() {
        assertEquals(71020800, Day01.partOne(testInput))
    }

    @Test
    fun testPartTwo() {
        assertEquals(31507434, Day01.partTwo(testInput))
    }
}