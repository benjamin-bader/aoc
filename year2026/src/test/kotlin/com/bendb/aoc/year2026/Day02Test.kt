package com.bendb.aoc.year2026

import kotlin.test.Test
import kotlin.test.assertEquals

class Day02Test {
    val sampleInput: String
      get() = "roygbvroygbvroygbv".trim()

    val testInput: String
      get() = javaClass.classLoader.getResource("day02/input.txt")!!.readText()

    @Test
    fun testPartOne() {
        assertEquals(3660, Day02.partOne(testInput))
    }

    @Test
    fun testPartTwo() {
        assertEquals(6067, Day02.partTwo(testInput))
    }
}
