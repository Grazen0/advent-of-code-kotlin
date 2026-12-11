package xyz.grazen.year2026

sealed class Symbol {
    data object Acc : Symbol()
    data class Num(val n: Long) : Symbol()

    companion object {
        fun parse(s: String): Symbol {
            if (s == "acc") return Acc
            return Num(s.toLong())
        }
    }
}

enum class Rel {
    LT, GT;

    companion object {
        fun parse(s: String): Rel {
            if (s == "<") return LT
            if (s == ">") return GT
            throw IllegalArgumentException()
        }
    }
}

enum class Op {
    ADD, SUB;

    companion object {
        fun parse(s: String): Op {
            if (s == "+") return ADD
            if (s == "-") return SUB
            throw IllegalArgumentException()
        }
    }
}

data class Condition(val lhs: Symbol, val rhs: Symbol, val rel: Rel)
data class Expr(val lhs: Symbol, val rhs: Symbol, val op: Op)

data class Stmt(val expr: Expr, val cond: Condition?) {
    companion object {
        fun parse(s: String): Stmt {
            val w = s.split(" ")

            if (w.size !in arrayOf(5, 9))
                throw IllegalArgumentException()

            if (w[0] != "acc" || w[1] != "=")
                throw IllegalArgumentException()

            val lhs = Symbol.parse(w[2])
            val op = Op.parse(w[3])
            val rhs = Symbol.parse(w[4])

            val expr = Expr(lhs, rhs, op)
            var cond: Condition? = null

            if (w.size == 9) {
                if (w[5] != "if")
                    throw IllegalArgumentException()

                val clhs = Symbol.parse(w[6])
                val crel = Rel.parse(w[7])
                val crhs = Symbol.parse(w[8])
                cond = Condition(clhs, crhs, crel)
            }

            return Stmt(expr, cond)
        }
    }
}

fun main() {
    var acc = 2026L

    fun eval(sym: Symbol): Long {
        return when (sym) {
            is Symbol.Acc -> acc
            is Symbol.Num -> sym.n
        }
    }

    fun eval(expr: Expr): Long {
        val lhs = eval(expr.lhs)
        val rhs = eval(expr.rhs)
        return when (expr.op) {
            Op.ADD -> lhs + rhs
            Op.SUB -> lhs - rhs
        }
    }

    fun eval(cond: Condition): Boolean {
        val lhs = eval(cond.lhs)
        val rhs = eval(cond.rhs)
        return when (cond.rel) {
            Rel.LT -> lhs < rhs
            Rel.GT -> lhs > rhs
        }
    }

    while (true) {
        val s = readlnOrNull() ?: break
        val stmt = Stmt.parse(s)
        if (stmt.cond == null || eval(stmt.cond))
            acc = eval(stmt.expr)
    }

    println(acc)
}
