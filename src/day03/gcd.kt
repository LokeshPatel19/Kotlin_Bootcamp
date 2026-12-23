package day03

import kotlin.math.abs

fun gcd(a: Int, b: Int): Int {
    var x = abs(a)
    var y = abs(b)

    while (y != 0) {
        val remainder = x % y
        x = y
        y = remainder
    }
    return x
}

fun main() {
    println("GCD of 12 and 18: ${gcd(12, 18)}")
    println("GCD of 48 and 18: ${gcd(48, 18)}")
    println("GCD of 0 and 5: ${gcd(0, 5)}")
    println("GCD of -12 and 18: ${gcd(-12, 18)}")
}
