package day04

fun maxOfThree(a: Int?, b: Int?, c: Int?): Int? {
    if (a == null || b == null || c == null) {
        return null
    }

    return maxOf(a, b, c)
}

fun main() {
    println(maxOfThree(23,45,34))
}