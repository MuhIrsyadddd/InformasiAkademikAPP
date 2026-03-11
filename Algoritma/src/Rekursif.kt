fun main() {
    val kata1 = "INDONESIA"
    val kata2 = "LARAVEL"

    println("Input 'INDONESIA' -> Output: '${reverseString(kata1, kata1.length - 1)}'")
    println("Input 'LARAVEL'   -> Output: '${reverseString(kata2, kata2.length - 1)}'")
}

fun reverseString(str: String, index: Int): String {
    if (index < 0) return ""

    return str[index] + reverseString(str, index - 1)
}