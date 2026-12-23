package day03

fun isEven(number: Int): Boolean = number % 2 == 0

fun main() {
    println("4 is even: ${isEven(4)}")
    println("7 is even: ${isEven(7)}")
    println("-6 is even: ${isEven(-6)}")
    println("-3 is even: ${isEven(-3)}")
}
