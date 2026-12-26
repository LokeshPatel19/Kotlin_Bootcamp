package day04

fun isPalindrome(value: String?): Boolean {
    if (value == null) {
        return false
    }

    val cleanedValue = value
        .filter { !it.isWhitespace() }
        .lowercase()

    return cleanedValue == cleanedValue.reversed()
}

fun main() {
    println(isPalindrome("madam"))
    print(isPalindrome("lokesh"))
}