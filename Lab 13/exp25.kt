import java.util.Scanner

fun computeBonus(deptCode: String, yearsExp: Int, baseSalary: Double): Double {
    val bonusRate = when {
        deptCode.equals("IT", ignoreCase = true) && yearsExp > 5 -> 0.20
        deptCode.equals("HR", ignoreCase = true) && yearsExp > 3 -> 0.15
        deptCode.equals("FIN", ignoreCase = true) && yearsExp > 4 -> 0.18
        else -> 0.10
    }
    return baseSalary * bonusRate
}

fun digitAverage(number: Int): Double {
    val absVal = Math.abs(number)
    if (absVal == 0) return 0.0
    var temp = absVal
    var sum = 0
    var count = 0
    while (temp > 0) {
        sum += temp % 10
        count++
        temp /= 10
    }
    return sum.toDouble() / count
}

fun main() {
    // (1) Hello World
    println("Hello Kotlin!!!")

    val scanner = Scanner(System.`in`)

    // (2) Employee Bonus using when
    print("\nEnter department code (e.g., IT, HR, FIN, SALES): ")
    val deptCode = scanner.next().trim()
    print("Enter years of experience: ")
    val yearsExp = scanner.nextInt()
    print("Enter base salary: ")
    val baseSalary = scanner.nextDouble()

    val bonus = computeBonus(deptCode, yearsExp, baseSalary)
    println("Computed Bonus for $deptCode ($yearsExp yrs): $bonus")

    // (3) Average of individual digits of an integer
    print("\nEnter an integer to find digit average: ")
    val num = scanner.nextInt()
    val avg = digitAverage(num)
    println("Average of individual digits of $num: $avg")
}