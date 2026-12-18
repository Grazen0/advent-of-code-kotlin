package xyz.grazen.year2018

import java.util.*

enum class UnitKind { ELF, GOBLIN }

data class Unit(var pos: Pii, val kind: UnitKind, var hp: Int, val ap: Int)

fun main() {
    val s = System.`in`.bufferedReader().readAllLines().map(String::toCharArray)
    val n = s.size
    val m = s[0].size

    fun isMovable(i: Int, j: Int): Boolean {
        return s[i][j] == '.'
    }

    fun isFloor(i: Int, j: Int): Boolean {
        return s[i][j] != '#'
    }


    fun ord(i: Int, j: Int): Int {
        return (i * m) + j
    }

    fun ord(pos: Pii): Int {
        return ord(pos.first, pos.second)
    }

    val units = ArrayList<Unit>()

    for (i in 0..<n) {
        for (j in 0..<m) {
            if (s[i][j] == 'E') {
                units.add(Unit(Pii(i, j), UnitKind.ELF, 200, 3))
            } else if (s[i][j] == 'G') {
                units.add(Unit(Pii(i, j), UnitKind.GOBLIN, 200, 3))
            }
        }
    }

    fun bfs(src: Pii): Array<IntArray> {
        val dist = Array(n) { IntArray(m) { -1 } }

        val q = ArrayDeque<Pii>()
        dist[src.first][src.second] = 0
        q.add(src)

        while (q.isNotEmpty()) {
            val (i, j) = q.removeFirst()
            assert(dist[i][j] != -1)

            for ((di, dj) in dirs) {
                if (isMovable(i + di, j + dj) && dist[i + di][j + dj] == -1) {
                    dist[i + di][j + dj] = dist[i][j] + 1
                    q.add(Pii(i + di, j + dj))
                }
            }
        }

        return dist
    }

    fun neighbors(pos: Pii): List<Pii> {
        return dirs
            .map { (di, dj) -> Pii(pos.first + di, pos.second + dj) }
            .filter { (i, j) -> isFloor(i, j) }
    }

    val alive = BooleanArray(units.size) { true }

    var rounds = 0L
    main@ while (true) {
        val order = IntArray(units.size) { it }.sortedBy { ord(units[it].pos) }
        for (o in order) {
            if (!alive[o]) continue
            val unit = units[o]

            val targets = units.filterIndexed { i, u -> alive[i] && u.kind != unit.kind }
            if (targets.isEmpty()) break@main

            if (targets.none { tg -> tg.pos in neighbors(unit.pos) }) {
                // move
                val open = targets.flatMap { neighbors(it.pos) }

                val dist = bfs(unit.pos)
                val reachable = open.filter { (i, j) -> dist[i][j] != -1 }
                assert(reachable.all { (i, j) -> isMovable(i, j) })
                if (reachable.isEmpty()) continue

                val dest = reachable.minWith { a, b ->
                    val (i1, j1) = a
                    val (i2, j2) = b
                    if (dist[i1][j1] != dist[i2][j2])
                        dist[i1][j1].compareTo(dist[i2][j2])
                    else
                        ord(i1, j1).compareTo(ord(i2, j2))
                }

                val dist2 = bfs(dest)
                val (ni, nj) = neighbors(unit.pos)
                    .filter { (i, j) -> dist2[i][j] != -1 }
                    .minWith { a, b ->
                        val (i1, j1) = a
                        val (i2, j2) = b
                        if (dist2[i1][j1] != dist2[i2][j2])
                            dist2[i1][j1].compareTo(dist2[i2][j2])
                        else
                            ord(i1, j1).compareTo(ord(i2, j2))
                    }

                val (i, j) = unit.pos
                assert(s[i][j] !in "#.")
                assert(isMovable(ni, nj))
                s[ni][nj] = s[i][j].also { s[i][j] = s[ni][nj] }
                unit.pos = Pii(ni, nj)
            }

            val inRange = targets.filter { tg -> tg.pos in neighbors(unit.pos) }
            if (inRange.isEmpty()) continue

            val target = inRange.minWith { a, b ->
                if (a.hp != b.hp)
                    a.hp.compareTo(b.hp)
                else
                    ord(a.pos).compareTo(ord(b.pos))
            }

            target.hp -= unit.ap
            if (target.hp <= 0) {
                s[target.pos.first][target.pos.second] = '.'
                alive[units.indexOfFirst { it === target }] = false
            }
        }

        ++rounds
    }

    val hpSum = units.filterIndexed { i, _ -> alive[i] }.sumOf { it.hp.toLong() }
    println(rounds * hpSum)
}
