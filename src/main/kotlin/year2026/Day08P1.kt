package xyz.grazen.year2026

import kotlin.math.*

fun main() {
    fun step(s: String, n: Int): String {
        return s + s.substring(n - 1, n - 1 + n).reversed()
    }

    var seed = readln().split(" ").last()
    var start = readln().split(" ").last().toInt()
    var len = readln().split(" ").last().toInt()

    var s = seed
    var n = 1
    while (s.length < start + len)
        s = step(s, n++)

    println(s.substring(start - 1, start - 1 + len))
}
