package xyz.grazen.year2026

import java.util.*
import kotlin.math.*

const val iUp = 0
const val iDown = 1
const val iLeft = 2
const val iRight = 3


fun main() {
    val inf = 1000000000000000000L

    fun getConn(d: Int, n: Int, m: Int): Pii {
        return when (d) {
            iUp -> Pii(0, m / 2)
            iDown -> Pii(n - 1, m / 2)
            iLeft -> Pii(n / 2, 0)
            iRight -> Pii(n / 2, m - 1)
            else -> throw IllegalArgumentException()
        }
    }

    fun calcDists(s: List<CharArray>): Array<Array<Long>> {
        val n = s.size
        val m = s[0].size
        for (d in 0..<4) {
            val (i, j) = getConn(d, n, m)
            assert(s[i][j] == '.')
        }

        val allDists = Array(4) { Array(4) { -1L } }

        for (d in 0..<4) {
            val dist = Array(n) { Array(m) { inf } }

            val q = ArrayDeque<Pii>()
            val (si, sj) = getConn(d, n, m)
            q.addLast(Pii(si, sj))
            dist[si][sj] = 0

            while (q.isNotEmpty()) {
                val (i, j) = q.removeFirst()
                if (i !in 0..<n || j !in 0..<m || s[i][j] == '#') continue
                assert(dist[i][j] != inf)

                for ((di, dj) in dirs) {
                    if (i + di in 0..<n && j + dj in 0..<m && dist[i + di][j + dj] == inf) {
                        dist[i + di][j + dj] = dist[i][j] + 1
                        q.addLast(Pii(i + di, j + dj))
                    }
                }
            }

            for (d2 in 0..<4) {
                val (i, j) = getConn(d2, n, m)
                allDists[d][d2] = dist[i][j]
            }
        }

        return allDists
    }

    data class Room(val rec: List<CharArray>, val mun: List<CharArray>) {
        val munDists = calcDists(mun)
    }


    fun parseRooms(): HashMap<Char, Room> {
        val rooms = HashMap<Char, Room>()

        var done = false
        while (!done) {
            val l = readln()
            val res = Regex("""Room "(.)":""").matchEntire(l)!!
            val id = res.groupValues[1][0]
            assert(readln().isEmpty())

            val rec = ArrayList<CharArray>()
            while (true) {
                val l = readln()
                if (l.isEmpty()) break
                rec.add(l.toCharArray())
            }

            val mun = ArrayList<CharArray>()
            while (true) {
                var l = readlnOrNull()
                if (l == null) {
                    done = true
                    break
                }
                if (l.isEmpty()) {
                    readln()
                    break
                }

                mun.add(l.toCharArray())
            }

            rooms[id] = Room(rec, mun)
        }

        return rooms
    }

    val expansions = 9

    val rooms = parseRooms()

    val dists = HashMap<Char, Array<Array<Array<Long>>>>()
    for ((r, room) in rooms) {
        dists[r] = Array(expansions + 1) { Array(0) { Array(0) { inf } } }
        dists[r]!![0] = room.munDists
    }

    val n = rooms['T']!!.mun.size
    val m = rooms['T']!!.mun[0].size

    fun inBounds(i: Int, j: Int): Boolean {
        return i in 0..<n && j in 0..<m
    }

    for (lvl in 1..expansions) {
        for ((r, room) in rooms) {
            val allDists = Array(4) { Array(4) { -1L } }

            for (sd in 0..<4) {
                val dist = Array(n) { Array(m) { Array(4) { inf } } }

                val q = PriorityQueue<Triple<Long, Pii, Int>> { a, b -> a.first.compareTo(b.first) }

                val (si, sj) = getConn(sd, n, m)
                dist[si][sj][sd] = 0
                q.add(Triple(0, Pii(si, sj), sd))

                while (q.isNotEmpty()) {
                    val (ds, p, d) = q.remove()
                    val dOpp = when (d) {
                        iUp -> iDown
                        iDown -> iUp
                        iLeft -> iRight
                        iRight -> iLeft
                        else -> throw IllegalArgumentException()
                    }
                    val (i, j) = p

                    assert(inBounds(i, j))
                    assert(ds != inf)

                    if (ds != dist[i][j][d]) continue

                    // go across cell
                    val (di, dj) = dirs[d]
                    if (inBounds(i + di, j + dj) && ds + 1 < dist[i + di][j + dj][dOpp]) {
                        dist[i + di][j + dj][dOpp] = ds + 1
                        q.add(Triple(dist[i + di][j + dj][dOpp], Pii(i + di, j + dj), dOpp))
                    }

                    val tRoomDists = dists[room.rec[i][j]]!![lvl - 1]
                    for (d2 in 0..<4) {
                        if (ds + tRoomDists[d][d2] < dist[i][j][d2]) {
                            dist[i][j][d2] = dist[i][j][d] + tRoomDists[d][d2]
                            q.add(Triple(dist[i][j][d2], Pii(i, j), d2))
                        }
                    }
                }

                for (d2 in 0..<4) {
                    val (i, j) = getConn(d2, n, m)
                    allDists[sd][d2] = dist[i][j][d2]
                }
            }

            dists[r]!![lvl] = allDists
        }


    }

    println(dists['T']!![expansions][iLeft][iRight])
}
