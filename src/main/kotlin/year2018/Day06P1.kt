package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

val up = Pii(-1, 0)
val left = Pii(0, -1)
val down = Pii(1, 0)
val right = Pii(0, 1)

val dirs = arrayOf(up, left, down, right)

fun main() {
    val pts = System.`in`.bufferedReader().readAllLines().map { s ->
        val (i, j) = s.split(", ").map(String::toInt)
        Pair(i, j)
    }

    val minI = pts.minOf { it.first } - 10
    val maxI = pts.maxOf { it.first } + 10
    val minJ = pts.minOf { it.second } - 10
    val maxJ = pts.maxOf { it.second } + 10

    val q = ArrayDeque<Pair<Pii, Int>>()
    val dist = HashMap<Pii, Int>()
    val owner = HashMap<Pii, HashSet<Int>>()

    for ((id, p) in pts.withIndex()) {
        q.addLast(Pair(p, id))
        dist[p] = 0
        owner[p] = hashSetOf(id)
    }

    fun inBounds(i: Int, j: Int): Boolean {
        return i in minI..maxI && j in minJ..maxJ
    }

    while (q.isNotEmpty()) {
        val (p, id) = q.removeFirst()

        for ((di, dj) in dirs) {
            if (!inBounds(p.first + di, p.second + dj)) continue

            val np = Pii(p.first + di, p.second + dj)

            if (np !in dist || dist[p]!! + 1 == dist[np]) {
                if (np !in dist)
                    q.addLast(Pair(np, id))

                dist[np] = dist[p]!! + 1
                owner.computeIfAbsent(np) { HashSet() }.add(id)
            }
        }
    }

    val cnt = IntArray(pts.size) { 0 }
    for (i in minI..maxI) {
        for (j in minJ..maxJ) {
            val p = Pair(i, j)
            assert(owner[p]!!.isNotEmpty())
            if (owner[p]!!.size == 1) {
                ++cnt[owner[p]!!.first()]
            }
        }
    }

    val valid = BooleanArray(pts.size) { true }

    for (i in minI..maxI) {
        val p1 = Pair(i, minJ)
        val p2 = Pair(i, maxJ)
        for (id in owner[p1]!!) valid[id] = false
        for (id in owner[p2]!!) valid[id] = false
    }

    for (j in minJ..maxJ) {
        val p1 = Pair(minI, j)
        val p2 = Pair(maxI, j)
        for (id in owner[p1]!!) valid[id] = false
        for (id in owner[p2]!!) valid[id] = false
    }

    println(cnt.filterIndexed { i, _ -> valid[i] }.max())

    // for (i in 0..9) {
    //     for (j in 0..9) {
    //         val p = Pair(i, j)
    //         if (dist[p]!! == 0)
    //             print(if (owner[p]!!.size == 1) 'A' + owner[p]!!.first() else '.')
    //         else
    //             print(if (owner[p]!!.size == 1) 'a' + owner[p]!!.first() else '.')
    //     }
    //     println()
    // }
}

