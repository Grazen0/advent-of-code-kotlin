package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val changes = System.`in`.bufferedReader().readLines().map(String::toInt)
    val s = HashSet<Int>()
    var f = 0
    while (true) {
        for (x in changes) {
            if (f in s) {
                println(f)
                return
            }

            s.add(f)
            f += x
        }
    }
}
