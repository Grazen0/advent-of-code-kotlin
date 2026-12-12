package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val ids = System.`in`.bufferedReader().readLines()

    for (i in ids.indices) {
        for (j in i + 1..<ids.size) {
            var d = 0
            for (k in ids[i].indices)
                if (ids[i][k] != ids[j][k])
                    ++d

            if (d == 1) {
                var ans = ""
                for (k in ids[i].indices)
                    if (ids[i][k] == ids[j][k])
                        ans += ids[i][k]
                println(ans)
                return
            }
        }
    }
}
