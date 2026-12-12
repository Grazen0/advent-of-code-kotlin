package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val f = HashMap<Pii, Int>()
    val owner = HashMap<Pii, Int>()
    val ov = HashSet<Int>()
    val ids = ArrayList<Int>()

    while (true) {
        val words = (readlnOrNull() ?: break).split(" ")
        val id = words[0].removePrefix("#").toInt()
        ids.add(id)
        val (si, sj) = words[2].removeSuffix(":").split(",").map(String::toInt)
        val (n, m) = words[3].split("x").map(String::toInt)

        for (i in si..<si + n) {
            for (j in sj..<sj + m) {
                val p = Pii(i, j)
                if (p in f) {
                    ov.add(id)
                    ov.add(owner[p]!!)
                } else {
                    f[p] = 1
                    owner[p] = id
                }
            }
        }
    }

    println(ids.find { it !in ov })
}
