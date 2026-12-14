package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val adj = HashMap<Char, ArrayList<Char>>()
    val gin = HashMap<Char, Int>()
    val ids = HashSet<Char>()

    for (line in System.`in`.bufferedReader().lines()) {
        val words = line.split(" ")
        val a = words[1][0]
        val b = words[7][0]
        ids.add(a)
        ids.add(b)
        adj.computeIfAbsent(a) { ArrayList() }.add(b)
        gin[b] = (gin[b] ?: 0) + 1
    }

    val q = PriorityQueue<Char>()

    for (id in ids)
        if (id !in gin)
            q.add(id)

    val ans = ArrayList<Char>()

    val freeAt = Array(2) { 0 }

    while (q.isNotEmpty()) {
        val c = q.remove()
        ans.add(c)

        if (c in adj) {
            for (o in adj[c]!!) {
                gin[o] = gin[o]!! - 1
                if (gin[o]!! == 0)
                    q.add(o)
            }
        }
    }

    println(ans.joinToString(""))

}

