package xyz.grazen.year2018

import java.util.*
import java.math.*
import kotlin.math.*

fun bpow(b: Int, e: Int): Int {
    var ans = 1
    var bb = b
    var ee = e
    while (ee != 0) {
        if (ee % 2 != 0) ans *= bb
        ee /= 2
        bb *= bb
    }
    return ans
}

fun main() {
    val s = readln().split(" ").last()
    readln()

    val k = 5
    val kp = bpow(2, 5)
    val res = BooleanArray(kp)

    for (s in System.`in`.bufferedReader().lines()) {
        val (cs, _, vs) = s.split(" ")
        val c = cs.replace('#', '1').replace('.', '0').toInt(2)
        res[c] = (vs == "#")
    }

    val n = 1000000
    val mid = n / 2

    var v = BooleanArray(n)

    for ((i, c) in s.withIndex())
        v[mid + i] = (c == '#')

    for (r in 0..<20) {
        val nv = BooleanArray(n)
        for (i in 2..<n - 2) {
            var x = 0
            for (b in -2..2) {
                x = x shl 1
                if (v[i + b]) x = x or 1
            }

            nv[i] = res[x]
        }

        v = nv
    }

    var ans = 0
    for ((i, v) in v.withIndex())
        if (v) ans += i - mid

    println(ans)
}
