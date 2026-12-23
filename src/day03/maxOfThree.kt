package day03

fun maxOfThree(a: Int, b: Int, c: Int): Int {
    return if (a >= b && a >= c) {
        a
    } else if (b >= a && b >= c) {
        b
    } else {
        c
    }
}

fun main() {
    println("Custom max (10, 25, 15): ${maxOfThree(10, 25, 15)}")
    println("Custom max (10, 10, 10): ${maxOfThree(10, 10, 10)}")
}
