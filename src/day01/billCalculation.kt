package day01

fun main() {
    val item1 = 150.0
    val item2 = 249.50
    val item3 = 99.0
    val taxPercentage = 18.0

    val totalAmount = item1 + item2 + item3
    val taxAmount = totalAmount * (taxPercentage / 100.0)
    val finalBill = totalAmount + taxAmount

    println("Total Amount: $totalAmount")
    println("Tax Amount ($taxPercentage%): $taxAmount")
    println("Final Bill: $finalBill")
}
