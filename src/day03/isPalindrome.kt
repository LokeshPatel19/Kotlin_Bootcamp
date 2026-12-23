package day03

// Approach A: Numeric (Negative numbers are not palindromes because of the '-' sign)
fun isPalindromeNumber(num: Int): Boolean {
    if (num < 0) return false

    var original = num
    var reversed = 0

    while (original > 0) {
        val digit = original % 10
        reversed = (reversed * 10) + digit
        original /= 10
    }
    return num == reversed
}

// Approach B: String (Works for both words and numbers)
fun isPalindromeString(text: String): Boolean {
    return text == text.reversed()
}

fun main() {
    println("121 is palindrome: ${isPalindromeNumber(121)}")
    println("123 is palindrome: ${isPalindromeNumber(123)}")
    println("-121 is palindrome: ${isPalindromeNumber(-121)}")
    println("MADAM is palindrome: ${isPalindromeString("MADAM")}")
}
