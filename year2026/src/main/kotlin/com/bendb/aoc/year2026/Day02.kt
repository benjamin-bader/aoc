package com.bendb.aoc.year2026

import kotlin.math.absoluteValue

object Day02 {
  private fun letterToNumber(letter: Char): Long = when (letter) {
    'r' -> 1
    'o' -> 2
    'y' -> 3
    'g' -> 4
    'b' -> 5
    'v' -> 6
    else ->
      error("not roygbv: $letter")
  }

  private fun distance(from: Char, to: Char): Long {
    val x = letterToNumber(from)
    val y = letterToNumber(to)

    return when {
      x == y -> 6L
      x < y -> y - x
      else -> 6 - (x - y)
    }
  }

  private fun traverse(path: Sequence<Char>): Long {
    var at = 'r'
    var sum = 0L
    for (letter in path) {
      val dist = distance(at, letter)
      sum += dist
      at = letter
    }
    return sum
  }

  fun partOne(input: String): Long {
    return traverse(input.asSequence())
  }

  fun partTwo(input: String): Long {
    val counts = input.groupingBy { it }.eachCount()
    val path = sequence {
      for (c in "rvbgyo") {
        val count = counts[c] ?: continue
        for (i in 0 until count) {
          yield(c)
        }
      }
    }
    return traverse(path)
  }
}
