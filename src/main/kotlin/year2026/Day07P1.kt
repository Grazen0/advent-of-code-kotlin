package xyz.grazen.year2026

sealed class PosDep {
    data class Immediate(val pos: Pair<Int, Int>) : PosDep()
    data class From(val ref: String, val off: Pair<Int, Int>) : PosDep()
    data class Between(val a: String, val b: String) : PosDep()
}

fun main() {
    val pos = HashMap<String, Pair<Int, Int>>()

    val adj = HashMap<String, ArrayList<String>>()
    val dep = HashMap<String, PosDep>()
    val gin = HashMap<String, Int>()
    val ids = ArrayList<String>()

    while (true) {
        val s = readlnOrNull() ?: break
        val words = s.split(' ')
        val id = words[0]

        ids.add(id)
        gin.putIfAbsent(id, 0)
        adj.computeIfAbsent(id) { ArrayList() }

        if (words[2] == "at") {
            val (x, y) = words[3].split(',').map(String::toInt)
            dep[id] = PosDep.Immediate(Pair(x, y))
        } else if (words[2] == "between") {
            val a = words[3]
            val b = words[5]

            dep[id] = PosDep.Between(a, b)
            adj.getOrPut(a) { ArrayList() }.add(id)
            adj.getOrPut(b) { ArrayList() }.add(id)
            gin[id] = (gin[id] ?: 0) + 2
        } else {
            assert(words[3] == "from")
            val (x, y) = words[2].split(',').map(String::toInt)
            val ref = words[4]

            dep[id] = PosDep.From(ref, Pair(x, y))
            adj.getOrPut(ref) { ArrayList() }.add(id)
            gin[id] = (gin[id] ?: 0) + 1
        }
    }

    val q = ArrayDeque<String>()
    for (id in ids)
        if (gin[id]!! == 0)
            q.addLast(id)

    while (q.isNotEmpty()) {
        val id = q.removeFirst()

        when (val d = dep[id]!!) {
            is PosDep.Immediate -> pos[id] = d.pos
            is PosDep.From -> {
                val from = pos[d.ref]!!
                pos[id] = Pair(from.first + d.off.first, from.second + d.off.second)
            }

            is PosDep.Between -> {
                val a = pos[d.a]!!
                val b = pos[d.b]!!
                pos[id] = Pair((a.first + b.first) / 2, (a.second + b.second) / 2)
            }
        }

        for (other in adj[id]!!) {
            gin[other] = gin[other]!! - 1
            if (gin[other]!! == 0)
                q.addLast(other)
        }
    }

    val p = pos["SHOVEL"]!!
    println("${p.first},${p.second}")
}
