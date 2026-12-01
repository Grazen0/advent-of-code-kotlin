package xyz.grazen.year2026

import java.util.TreeMap

fun main() {
    val nums = System.`in`.bufferedReader().readText().trim().lines().map(String::toInt)
    val freq = nums.groupingBy { it }.eachCount()
    val ans = freq.entries
        .sortedByDescending { it.value }
        .take(3)
        .fold(1) { acc, entry -> acc * entry.key }

    println(ans)
}
