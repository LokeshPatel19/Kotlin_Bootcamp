package day02

fun reverseNumber(number: Int): Int {
    var n = when {
        number == 0 -> return 0
        number < 0 -> -number
        else -> number
    }

    var reversed = 0
    while (n > 0) {
        reversed = reversed * 10 + (n % 10)
        n /= 10
    }

    return if (number < 0) -reversed else reversed
}

fun main() {
    println(reverseNumber(123))  // 321
    println(reverseNumber(-456)) // -654
    println(reverseNumber(0))    // 0
}
