package xyz.grazen.year2019

import java.util.*
import kotlin.math.*

fun main() {
    val a = System.`in`.bufferedReader().readLines().map(String::toInt)
    fun fuel(m: Int): Int {
        if (m <= 0) return 0
        return m / 3 - 2 + fuel(m / 3 - 2)
    }
    println(a.sumOf { fuel(it) })
}
