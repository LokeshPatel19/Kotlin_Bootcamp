package day03

fun calculateTotal(vararg prices: Double, discountPercent: Double = 0.0): Double {
    var subtotal = 0.0
    for (price in prices) {
        if (price > 0) {
            subtotal += price
        }
    }

    // Ensure discount stays within 0% to 100%
    val validDiscount = discountPercent.coerceIn(0.0, 100.0)
    val discountAmount = subtotal * (validDiscount / 100.0)

    return subtotal - discountAmount
}

fun main() {
    println("Scenario A: ₹${calculateTotal(100.0, 200.0, 150.0)}")
    println("Scenario B: ₹${calculateTotal(100.0, 200.0, discountPercent = 10.0)}")
    println("Scenario C: ₹${calculateTotal(99.50, 150.75, discountPercent = 5.0)}")
    println("Scenario D: ₹${calculateTotal()}")
}
