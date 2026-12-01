fun String.countVowels(): Int {
    var count = 0
    for (ch in this.lowercase()) {
        if (ch in "aeiou") {
            count++
        }
    }
    return count
}

fun Int.isEven(): Boolean {
    return this % 2 == 0
}

fun safeLength(text: String?): Int {
    return text?.length ?: 0
}

fun main() {
    println("Vowels in 'Kotlin Programming': ${"Kotlin Programming".countVowels()}")
    println("Is 10 even?: ${10.isEven()}")
    println("Is 7 even?: ${7.isEven()}")
    println("safeLength(\"Hello\"): ${safeLength("Hello")}")
    println("safeLength(null): ${safeLength(null)}")
}