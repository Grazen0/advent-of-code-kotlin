package xyz.grazen.year2026

import java.util.*
import kotlin.math.*

fun main() {
    val stmts = System.`in`.bufferedReader().readLines().map(Stmt::parse)

    fun invert(expr: Expr, t: LongRange): LongRange {
        return when (expr.lhs) {
            is Symbol.Acc -> {
                val n = (expr.rhs as Symbol.Num).n
                when (expr.op) {
                    Op.ADD -> LongRange(t.first - n, t.last - n)
                    Op.SUB -> LongRange(t.first + n, t.last + n)
                }
            }

            is Symbol.Num -> when (expr.op) {
                Op.ADD -> LongRange(t.first - expr.lhs.n, t.last - expr.lhs.n)
                Op.SUB -> LongRange(expr.lhs.n - t.last, expr.lhs.n - t.first)
            }
        }
    }

    fun eval(cond: Condition, acc: LongRange): LongRange? {
        if (cond.lhs is Symbol.Num) {
            cond.rhs as Symbol.Acc

            when (cond.rel) {
                Rel.LT -> {
                    // n < [acc]
                    if (cond.lhs.n >= acc.last) return null
                    return LongRange(max(acc.first, cond.lhs.n + 1), acc.last)
                }

                Rel.GT -> {
                    // n > [acc]
                    if (cond.lhs.n <= acc.first) return null
                    return LongRange(acc.first, min(acc.last, cond.lhs.n - 1))
                }
            }
        } else {
            cond.rhs as Symbol.Num

            when (cond.rel) {
                Rel.LT -> {
                    // [acc] < n
                    if (cond.rhs.n <= acc.first) return null
                    return LongRange(acc.first, min(acc.last, cond.rhs.n - 1))
                }

                Rel.GT -> {
                    // [acc] > n
                    if (cond.rhs.n >= acc.last) return null
                    return LongRange(max(acc.first, cond.rhs.n + 1), acc.last)
                }
            }
        }
    }

    fun evalInv(cond: Condition, acc: LongRange): LongRange? {
        if (cond.lhs is Symbol.Num) {
            cond.rhs as Symbol.Acc

            when (cond.rel) {
                Rel.LT -> {
                    // n >= [acc]
                    if (cond.lhs.n < acc.first) return null
                    return LongRange(acc.first, min(acc.last, cond.lhs.n))
                }

                Rel.GT -> {
                    // n <= [acc]
                    if (cond.lhs.n > acc.last) return null
                    return LongRange(max(acc.first, cond.lhs.n), acc.last)
                }
            }
        } else {
            cond.rhs as Symbol.Num

            when (cond.rel) {
                Rel.LT -> {
                    // [acc] >= n
                    if (cond.rhs.n > acc.last) return null
                    return LongRange(max(acc.first, cond.rhs.n), acc.last)
                }

                Rel.GT -> {
                    // [acc] <= n
                    if (cond.rhs.n < acc.first) return null
                    return LongRange(acc.first, min(acc.last, cond.rhs.n))
                }
            }
        }
    }

    val cmp =
        { a: LongRange, b: LongRange -> if (a.first != b.first) a.first.compareTo(b.first) else a.last.compareTo(b.last) }
    val s = TreeSet<LongRange>(cmp)
    s.add(2026L..2026L)

    var i = 0
    for ((expr, cond) in stmts.asReversed()) {
        val ns = TreeSet<LongRange>(cmp)

        for (t in s) {
            val tPrev = invert(expr, t)

            if (cond == null) {
                ns.add(tPrev)
            } else {
                evalInv(cond, t)?.let { ns.add(it) }
                eval(cond, tPrev)?.let { ns.add(it) }
            }
        }

        s.clear()
        var cur: LongRange? = null

        for (r in ns) {
            if (cur == null) {
                cur = r
                continue
            }

            if (r.first > cur.last + 1) {
                s.add(cur)
                cur = r
            } else {
                cur = LongRange(cur.first, max(cur.last, r.last))
            }
        }

        if (cur != null) s.add(cur)
    }

    println(s.sumOf { it.last - it.first + 1 })
}
