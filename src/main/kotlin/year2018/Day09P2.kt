package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val s = readln().split(" ")
    val nPlayers = s[0].toInt()
    val maxPoints = 100 * s[6].toInt()

    data class Node(val v: Int, var next: Node?, var prev: Node?)

    var cur = Node(0, null, null)
    cur.next = cur
    cur.prev = cur

    val score = LongArray(nPlayers)

    for (i in 1..maxPoints) {
        val p = i % nPlayers
        if (i % 23L == 0L) {
            var n = cur
            for (i in 0..<7)
                n = n.prev!!
            cur = n.next!!
            score[p] += i + n.v
            n.prev!!.next = n.next
            n.next!!.prev = n.prev
        } else {
            val t = cur.next!!
            val n = Node(i, t.next, t)
            t.next!!.prev = n
            t.next = n
            cur = n
        }
    }

    println(score.max())
}

