package xyz.grazen.year2026

fun main() {
    val adj = HashMap<Int, ArrayList<Int>>()
    while (true) {
        val s = readlnOrNull() ?: break
        val (srcStr, destsStr) = s.split('-')
        val src = srcStr.toInt()
        val dests = destsStr.split(',').map(String::toInt)

        for (d in dests) {
            adj.putIfAbsent(src, ArrayList())
            adj[src]!!.add(d)
            adj.putIfAbsent(d, ArrayList())
            adj[d]!!.add(src)
        }
    }

    fun bfs(src: Int): HashMap<Int, Int> {
        val q = ArrayDeque<Int>()
        q.addLast(src)

        val dist = HashMap<Int, Int>()
        dist[src] = 0

        while (q.isNotEmpty()) {
            val i = q.removeFirst()
            for (j in adj[i]!!) {
                if (j !in dist) {
                    dist[j] = dist[i]!! + 1
                    q.addLast(j)
                }
            }
        }

        return dist
    }

    val corners = ArrayList<Int>()
    for ((i, l) in adj)
        if (l.size == 2)
            corners.add(i)

    assert(corners.size == 4)

    val dists = corners.map { bfs(it) }

    for ((i, _) in adj) {
        if (dists.all { dist -> dist[i] == dists[0][i] }) {
            println(i)
            return
        }
    }

    throw RuntimeException("unreachable")
}
