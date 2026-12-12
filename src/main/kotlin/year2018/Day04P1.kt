package xyz.grazen.year2018

import java.util.*
import kotlin.math.*

data class Timestamp(val year: Int, val month: Int, val day: Int, val hour: Int, val minute: Int) :
    Comparable<Timestamp> {
    companion object {
        fun parse(s: String): Timestamp {
            val res = Regex("""\[(\d{4})-(\d{2})-(\d{2}) (\d{2}):(\d{2})\]""").matchEntire(s)
                ?: throw IllegalArgumentException()

            val (year, month, day, hour, minute) = res.groupValues.drop(1).map(String::toInt)
            return Timestamp(year, month, day, hour, minute)
        }

        fun fromMinutes(mins: Long): Timestamp {
            var m = mins
            val year = mins / (60L * 24L * 30L * 365L)
            m %= (60L * 24L * 30L * 365L)
            val month = mins / (60L * 24L * 30L)
            m %= (60L * 24L * 30L)
            val day = mins / (60L * 24L)
            m %= (60L * 24L)
            val hour = mins / 60L
            m %= 60L
            return Timestamp(year.toInt(), month.toInt(), day.toInt(), hour.toInt(), m.toInt())
        }
    }

    override fun toString(): String {
        return String.format("[%04d-%02d-%02d %02d:%02d]", year, month, day, hour, minute)
    }

    override fun compareTo(other: Timestamp): Int {
        if (year != other.year) return year.compareTo(other.year)
        if (month != other.month) return month.compareTo(other.month)
        if (day != other.day) return day.compareTo(other.day)
        if (hour != other.hour) return hour.compareTo(other.hour)
        return minute.compareTo(other.minute)
    }

    fun toMinutes(): Long {
        return minute + 60L * (hour + 24L * (day + 30L * (month + 365L * year)))
    }

}

sealed class EventKind {
    data class Begin(val id: Int) : EventKind() {
        override fun toString(): String {
            return "Guard #$id begins shift"
        }
    }

    data object FallAsleep : EventKind() {
        override fun toString(): String {
            return "falls asleep"
        }
    }

    data object WakeUp : EventKind() {
        override fun toString(): String {
            return "wakes up"
        }
    }
}

class Event(val ts: Timestamp, val kind: EventKind) : Comparable<Event> {
    companion object {
        fun parse(s: String): Event {
            val mid = s.indexOf(']') + 1
            if (mid == -1) throw IllegalArgumentException()
            val ts = Timestamp.parse(s.substring(0, mid))
            val act = s.substring(mid + 1)


            var kind: EventKind

            if (act.startsWith("Guard")) {
                val id = act.split(" ")[1].removePrefix("#").toInt()
                kind = EventKind.Begin(id)
            } else if (act == "wakes up") {
                kind = EventKind.WakeUp
            } else if (act == "falls asleep") {
                kind = EventKind.FallAsleep
            } else {
                throw IllegalArgumentException()
            }

            return Event(ts, kind)
        }
    }

    override fun toString(): String {
        return "$ts $kind"
    }

    override fun compareTo(other: Event): Int {
        return ts.compareTo(other.ts)
    }

}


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

    val (id, ts) = times.maxBy { (_, ts) -> ts.size }
    val bestMin = (0..<60).maxBy { m -> ts.count { it.minute == m } }
    println(id * bestMin)
}
