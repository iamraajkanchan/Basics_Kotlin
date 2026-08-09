package utils

import self.sequence.BasicSequence

object Utility {
    fun generateSpacer() {
        repeat(100) { print("=|") }
        println()
    }
    inline fun <reified T> printlog(message: String) {
        println("${T::class.simpleName} :: $message")
    }
}