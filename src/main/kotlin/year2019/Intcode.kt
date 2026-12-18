package xyz.grazen.year2019

class IntcodeVM {
    enum class State {
        RUNNING,
        HALTED
    }

    private var memory = IntArray(0)
    private var ip = 0
    private var state = State.RUNNING

    fun isHalted(): Boolean {
        return state == State.HALTED
    }

    fun read(addr: Int): Int {
        return memory[addr]
    }

    fun write(addr: Int, value: Int) {
        memory[addr] = value
    }

    fun load(program: List<Int>) {
        memory = program.toIntArray()
        ip = 0
    }

    fun step() {
        if (state != State.RUNNING)
            throw IllegalStateException()

        val opcode = memory[ip++]

        when (opcode) {
            99 -> state = State.HALTED
            1 -> {
                val lhs = memory[ip++]
                val rhs = memory[ip++]
                val dst = memory[ip++]
                memory[dst] = memory[lhs] + memory[rhs]
            }

            2 -> {
                val lhs = memory[ip++]
                val rhs = memory[ip++]
                val dst = memory[ip++]
                memory[dst] = memory[lhs] * memory[rhs]
            }

            else -> throw IllegalArgumentException()
        }
    }
}
