package xyz.grazen.year2018

import java.util.*
import java.math.*
import kotlin.math.*

fun main() {
    val n = readln().toInt()

    val r = arrayListOf(3, 7)
    var a = 0
    var b = 1

    while (r.size < n + 10) {
        val sum = r[a] + r[b]
        for (d in sum.toString()) r.add(d.digitToInt())
        a = (a + 1 + r[a]) % r.size
        b = (b + 1 + r[b]) % r.size
    }

    println(r.slice(n..<n + 10).joinToString(""))
}
