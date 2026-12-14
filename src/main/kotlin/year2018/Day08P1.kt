package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val a = readln().split(" ").map(String::toInt)
    var sum = 0

    fun eval(off: Int): Int {
        var cur = off
        val n = a[cur++]
        val m = a[cur++]

        for (i in 0..<n)
            cur += eval(cur)

        for (i in 0..<m)
            sum += a[cur++]

        return cur - off
    }

    eval(0)
    println(sum)
}

