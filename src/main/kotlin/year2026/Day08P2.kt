package xyz.grazen.year2026

import kotlin.math.*

fun main() {
    var seed = readln().split(" ").last()
    var start = readln().split(" ").last().toLong() + 100000000000000
    var len = readln().split(" ").last().toInt()

    fun getch(idx: Long): Char {
        var l = seed.length.toLong()
        var maxN = 0L
        while (l <= idx) l += ++maxN

        var i = idx
        for (n in maxN downTo 1) {
            l -= n
            if (i < l) continue

            val k = i - l
            assert(k < n)
            i = (2 * n) - 2 - k
        }

        return seed[i.toInt()]
    }

    val ans = CharArray(len) { getch(start - 1 + it) }.concatToString()
    println(ans)
}
