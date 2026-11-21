fun greetUser(name: String = "Guest", role: String = "Student", level: Int = 1): String {
    return "User: $name | Role: $role | Level: $level"
}

fun applyToList(numbers: List<Int>, operation: (Int) -> Int): List<Int> {
    return numbers.map(operation)
}

fun printAllNumbers(vararg values: Int) {
    println("Vararg count: ${values.size}")
    for (v in values) {
        print("$v ")
    }
    println()
}

fun main() {
    // (1) Default parameters: called with and without defaults
    println("=== Default Parameters ===")
    println(greetUser())
    println(greetUser("Ayush"))
    println(greetUser("Ayush", "CSE Intern", 3))

    // (2) Named arguments passed out of order
    println("\n=== Named Arguments (Out of Order) ===")
    println(greetUser(level = 4, name = "Riya", role = "AI Researcher"))

    // (3) Vararg function accepting variable number of Ints
    println("\n=== Vararg Function ===")
    printAllNumbers(10, 20, 30, 40, 50)

    // (4) Higher-order function taking (Int) -> Int lambda on a list of integers
    println("\n=== Higher-Order Function with Lambda ===")
    val nums = listOf(1, 2, 3, 4, 5)
    val squared = applyToList(nums) { x -> x * x }
    val incremented = applyToList(nums) { it + 10 }
    println("Original list: $nums")
    println("Squared via lambda: $squared")
    println("Plus 10 via lambda: $incremented")
}