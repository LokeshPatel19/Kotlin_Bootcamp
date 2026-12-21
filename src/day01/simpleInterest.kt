package day01

fun main() {
    val principal = 10000.0
    val rate = 5.5
    val time = 2.0

    val simpleInterest = (principal * rate * time) / 100

    println("Principal: $principal")
    println("Rate: $rate%")
    println("Time: $time years")
    println("Simple Interest: $simpleInterest")
}
