package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val ids = System.`in`.bufferedReader().readLines()

    val cnt2 = ids.count { it.groupingBy { c -> c }.eachCount().containsValue(2) }
    val cnt3 = ids.count { it.groupingBy { c -> c }.eachCount().containsValue(3) }
    println(cnt2 * cnt3)
}
