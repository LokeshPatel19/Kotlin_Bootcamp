package day04

fun calculateAverage(vararg numbers: Double?): Double? {
    val validNumbers = numbers.filterNotNull()

    if (validNumbers.isEmpty()) {
        return null
    }

    return validNumbers.average()
}


fun main() {
    println(calculateAverage(23.8,34.6,56.4,12.0))
    println(calculateAverage(23.8,34.6,56.4,12.0, 89.5))
    println(calculateAverage(10.0, null, 30.0))
}