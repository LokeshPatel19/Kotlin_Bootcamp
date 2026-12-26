package day04

fun gcd(a: Int?, b: Int?): Int? {
    if (a == null || b == null) {
        return null
    }

    var first = kotlin.math.abs(a.toLong())
    var second = kotlin.math.abs(b.toLong())

    while (second != 0L) {
        val remainder = first % second

        first = second
        second = remainder
    }

    return first.toInt()
}

fun main() {
    println(gcd(20, 10))
    println(gcd(20, 26))
}