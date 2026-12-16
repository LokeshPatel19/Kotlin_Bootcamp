package day01

fun main() {
    var a = 10
    var b = 20

    println("Before swapping: a = $a, b = $b")

    val temp = a
    a = b
    b = temp

    println("After swapping: a = $a, b = $b")
}
