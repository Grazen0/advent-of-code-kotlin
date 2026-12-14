package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val a = readln().split(" ").map(String::toInt)
    var sum = 0

    fun eval(off: Int): Pair<Int, Int> {
        var cur = off
        val n = a[cur++]
        val m = a[cur++]

        val children = Array(n) { Pair(0, 0) }

        for (i in 0..<n) {
            children[i] = eval(cur)
            cur += children[i].first
        }

        var value = 0

        if (n == 0) {
            for (i in 0..<m)
                value += a[cur++]
        } else {
            for (i in 0..<m) {
                val idx = a[cur++] - 1
                if (idx in 0..<n)
                    value += children[idx].second
            }
        }

        return Pair(cur - off, value)
    }

    println(eval(0).second)
}

