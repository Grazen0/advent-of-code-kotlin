package xyz.grazen.year2018

import java.util.*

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

    val candidates = HashMap<Opcode, HashSet<Int>>()
    for (op in Opcode.entries) {
        candidates[op] = HashSet()
        for (i in 0..<16) candidates[op]!!.add(i)
    }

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

        for (op in Opcode.entries) {
            val res = execute(before, op, instr[1], instr[2], instr[3])
            if (!res.contentEquals(after))
                candidates[op]!!.remove(instr[0])
        }
    }

    val ord = Opcode.entries.toList().sortedBy { candidates[it]!!.size }

    val num = HashMap<Int, Opcode>()

    fun backtrack(i: Int): Boolean {
        if (i == ord.size)
            return true


        val op = ord[i]
        for (cand in candidates[op]!!) {
            if (cand in num) continue

            num[cand] = op
            if (backtrack(i + 1)) return true
            num.remove(cand)
        }

        return false
    }

    assert(backtrack(0))
    assert(readln().isEmpty())

    var regs = IntArray(4)

    while (true) {
        val instr = (readlnOrNull() ?: break).split(" ").map(String::toInt)
        regs = execute(regs, num[instr[0]]!!, instr[1], instr[2], instr[3])
    }

    println(regs[0])
}
