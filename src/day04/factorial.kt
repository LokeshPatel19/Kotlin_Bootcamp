package day04

fun factorial(input: Int?): Long? {
    if (input == null || input < 0) {
        return null
    }

    var result = 1L

    for (i in 1..input) {
        if (result > Long.MAX_VALUE / i) {
            return null
        }

        result *= i
    }

    return result
}


fun main() {
    println(factorial(21))
    println(factorial(11))
}