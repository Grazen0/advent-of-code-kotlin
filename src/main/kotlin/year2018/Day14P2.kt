package xyz.grazen.year2018

import java.util.*
import java.math.*
import kotlin.math.*

fun main() {
    val pat = readln().toCharArray().map { it.digitToInt() }.toMutableList()
    pat.add(-1)

    val pi = IntArray(pat.size)
    for (i in 1..<pi.size) {
        var j = pi[i - 1]
        while (j > 0 && pat[i] != pat[j]) j = pi[j - 1]
        if (pat[i] == pat[j]) ++j
        pi[i] = j
    }

    val r = arrayListOf(3, 7)
    var a = 0
    var b = 1

    var j = 0

    fun adv(c: Int) {
        while (j > 0 && c != pat[j]) j = pi[j - 1]
        if (c == pat[j]) ++j
    }

    for (c in r) adv(c)

    while (true) {
        val sum = r[a] + r[b]
        for (d in sum.toString()) {
            r.add(d.digitToInt())
            adv(r.last())

            if (j == pat.size - 1) {
                println(r.size - pat.size + 1)
                return
            }
        }
        a = (a + 1 + r[a]) % r.size
        b = (b + 1 + r[b]) % r.size

    }
}
