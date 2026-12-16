package day01

fun main() {
    // Celsius to Fahrenheit
    val celsius = 25.0
    val convertedToFahrenheit = (celsius * 9.0 / 5.0) + 32.0
    println("$celsius°C is equal to $convertedToFahrenheit°F")

    // Fahrenheit to Celsius
    val fahrenheit = 77.0
    val convertedToCelsius = (fahrenheit - 32.0) * 5.0 / 9.0
    println("$fahrenheit°F is equal to $convertedToCelsius°C")
}
