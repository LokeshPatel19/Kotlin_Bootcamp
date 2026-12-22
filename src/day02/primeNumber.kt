package day02

import kotlin.math.sqrt

fun main() {
    val testNumbers = listOf(1, 2, 3, 4, 9, 17, 25, 29)

    println("--- Straightforward Approach ---")
    for (num in testNumbers) {
        var isPrime = true

        if (num <= 1) {
            isPrime = false
        } else {
            for (divisor in 2 until num) {
                if (num % divisor == 0) {
                    isPrime = false
                    break
                }
            }
        }
        println("$num is prime: $isPrime")
    }
}
