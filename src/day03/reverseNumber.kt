package day03

fun reverseNumber(number: Int): Long {
    var num = number.toLong()
    var reversed = 0L

    while (num != 0L) {
        val digit = num % 10
        reversed = (reversed * 10) + digit
        num /= 10
    }
    return reversed
}

fun main() {
    println("1234 -> ${reverseNumber(1234)}")
    println("100 -> ${reverseNumber(100)}")
    println("0 -> ${reverseNumber(0)}")
    println("-567 -> ${reverseNumber(-567)}")
}
