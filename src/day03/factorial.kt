package day03

fun factorial(n: Int): Long {
    // Factorial is undefined for negatives, and > 20 overflows a Long
    if (n < 0 || n > 20) return -1L

    var result = 1L
    for (i in 1..n) {
        result *= i
    }
    return result
}

fun main() {
    println("0! = ${factorial(0)}")
    println("5! = ${factorial(5)}")
    println("15! = ${factorial(15)}")
    println("-3! = ${factorial(-3)}") // Returns -1 for invalid input
}
