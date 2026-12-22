package day02

fun main() {
    val number = 5

    println("--- Using for loop ---")
    for (i in 1..10) {
        println("$number x $i = ${number * i}")
    }

    println("\n--- Using while loop ---")
    var counter = 1
    while (counter <= 10) {
        println("$number x $counter = ${number * counter}")
        counter++
    }
}
