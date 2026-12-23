package day03

fun calculateAverage(vararg marks: Int): Double {
    if (marks.isEmpty()) return 0.0

    var sum = 0
    for (mark in marks) {
        sum += mark
    }
    return sum.toDouble() / marks.size
}

fun main() {
    println("Average: ${calculateAverage(80, 90, 85, 75, 70)}")
    println("Empty average: ${calculateAverage()}")
}
