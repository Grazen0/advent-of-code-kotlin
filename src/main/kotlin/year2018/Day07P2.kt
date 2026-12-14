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

    val nWorkers = 5
    val baseDuration = 60

    val workers = Array(nWorkers) { Pair(-1, ' ') }

    var t = 0
    while (ans.size < ids.size) {
        for (i in workers.indices) {
            val (wt, id) = workers[i]

            if (wt != -1 && wt <= t) {
                workers[i] = Pair(-1, ' ')
                ans.add(id)

                if (id in adj) {
                    for (o in adj[id]!!) {
                        gin[o] = gin[o]!! - 1
                        if (gin[o] == 0)
                            q.add(o)
                    }
                }
            }
        }

        for (i in workers.indices) {
            if (workers[i].first <= t && q.isNotEmpty()) {
                val c = q.remove()
                val duration = baseDuration + 1 + c.code - 'A'.code
                workers[i] = Pair(t + duration, c)
            }
        }

        ++t
    }

    assert(q.isEmpty())
    assert(ans.size == ids.size)
    println(t - 1)
}

