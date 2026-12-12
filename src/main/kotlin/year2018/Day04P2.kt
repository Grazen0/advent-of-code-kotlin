package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

fun main() {
    val events = System.`in`.bufferedReader().readAllLines().map(Event::parse).sorted()
    val times = HashMap<Int, ArrayList<Timestamp>>()

    var cur: Int? = null
    var sleepBegin: Long? = null

    for (ev in events) {
        when (ev.kind) {
            is EventKind.Begin -> {
                assert(sleepBegin == null)
                cur = ev.kind.id
                times.computeIfAbsent(cur) { ArrayList() }
            }

            is EventKind.FallAsleep -> {
                assert(sleepBegin == null)
                sleepBegin = ev.ts.toMinutes()
            }

            is EventKind.WakeUp -> {
                assert(sleepBegin != null)
                for (t in sleepBegin!!..<ev.ts.toMinutes())
                    times[cur!!]!!.add(Timestamp.fromMinutes(t))

                sleepBegin = null
            }
        }
    }

    val bestMins =
        times.mapValues { (id, ts) -> (0..<60).map { m -> Pair(m, ts.count { it.minute == m }) }.maxBy { it.second } }
    val (id, min) = bestMins.maxBy { it.value.second }
    println(id.toLong() * min.first)
}
