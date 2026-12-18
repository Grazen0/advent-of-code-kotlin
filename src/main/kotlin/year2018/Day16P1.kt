package xyz.grazen.year2018

import java.util.*

enum class Opcode {
    ADDR,
    ADDI,
    MULR,
    MULI,
    BANR,
    BANI,
    BORR,
    BORI,
    SETR,
    SETI,
    GTIR,
    GTRI,
    GTRR,
    EQIR,
    EQRI,
    EQRR,
}

fun main() {
    fun execute(regs: IntArray, op: Opcode, a: Int, b: Int, c: Int): IntArray {
        val out = regs.clone()
        when (op) {
            Opcode.ADDR -> out[c] = regs[a] + regs[b]
            Opcode.ADDI -> out[c] = regs[a] + b
            Opcode.MULR -> out[c] = regs[a] * regs[b]
            Opcode.MULI -> out[c] = regs[a] * b
            Opcode.BANR -> out[c] = regs[a] and regs[b]
            Opcode.BANI -> out[c] = regs[a] and b
            Opcode.BORR -> out[c] = regs[a] or regs[b]
            Opcode.BORI -> out[c] = regs[a] or b
            Opcode.SETR -> out[c] = regs[a]
            Opcode.SETI -> out[c] = a
            Opcode.GTIR -> out[c] = if (a > regs[b]) 1 else 0
            Opcode.GTRI -> out[c] = if (regs[a] > b) 1 else 0
            Opcode.GTRR -> out[c] = if (regs[a] > regs[b]) 1 else 0
            Opcode.EQIR -> out[c] = if (a == regs[b]) 1 else 0
            Opcode.EQRI -> out[c] = if (regs[a] == b) 1 else 0
            Opcode.EQRR -> out[c] = if (regs[a] == regs[b]) 1 else 0
        }
        return out
    }

    var ans = 0

    while (true) {
        val beforeLine = readln()
        if (beforeLine.isEmpty()) break

        val instr = readln().split(" ").map(String::toInt)
        val afterLine = readln()
        assert(readln().isEmpty())

        val before =
            beforeLine.split(":").last().trim().removePrefix("[").removeSuffix("]").split(", ").map(String::toInt)
                .toIntArray()
        val after =
            afterLine.split(":").last().trim().removePrefix("[").removeSuffix("]").split(", ").map(String::toInt)
                .toIntArray()

        var cnt = 0
        for (op in Opcode.entries) {
            val res = execute(before, op, instr[1], instr[2], instr[3])
            if (res.contentEquals(after))
                ++cnt
        }
        if (cnt >= 3) ++ans
    }

    println(ans)
}
