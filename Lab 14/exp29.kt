data class StudentRecord(
    val rollNo: Int,
    val name: String,
    val course: String,
    val percentage: Double
)

fun main() {
    println("=== 1. READ-ONLY & MUTABLE COLLECTIONS (LIST, SET, MAP) ===")

    // Read-only variants
    val roList = listOf("Kotlin", "Clojure", "Java")
    val roSet = setOf(10, 20, 30)
    val roMap = mapOf("CSE" to "Computer Science", "AI" to "Artificial Intelligence")

    println("Read-only List: $roList | get(1): ${roList[1]} | contains 'Java': ${"Java" in roList}")
    println("Read-only Set: $roSet | contains 20: ${roSet.contains(20)}")
    println("Read-only Map: $roMap | get 'CSE': ${roMap["CSE"]}")

    // Mutable List operations: add, remove, contains, get
    val mutList = mutableListOf("exp25.kt", "exp26.kt")
    mutList.add("exp27.kt")
    println("\nMutable List after add: $mutList")
    println("Mutable List get(2): ${mutList[2]} | contains 'exp26.kt': ${mutList.contains("exp26.kt")}")
    mutList.remove("exp26.kt")
    println("Mutable List after remove 'exp26.kt': $mutList")

    // Mutable Set operations: add, remove, contains
    val mutSet = mutableSetOf("Aarav", "Neha", "Riya")
    mutSet.add("Ankit")
    println("\nMutable Set after add: $mutSet | contains 'Ankit': ${"Ankit" in mutSet}")
    mutSet.remove("Neha")
    println("Mutable Set after remove 'Neha': $mutSet")

    // Mutable Map operations: add/put, remove, contains/get
    val mutMap = mutableMapOf(101 to 82.5, 102 to 88.0)
    mutMap[103] = 91.2
    println("\nMutable Map after add 103: $mutMap")
    println("Mutable Map get(103): ${mutMap[103]} | containsKey 102: ${mutMap.containsKey(102)}")
    mutMap.remove(102)
    println("Mutable Map after remove 102: $mutMap")

    println("\n=== 2. MAP, FILTER, AND REDUCE TRANSFORMATIONS ===")
    val scores = listOf(45, 72, 88, 53, 95, 60, 78)
    println("Step 0 - Original scores: $scores")

    val curvedScores = scores.map { it + 5 }
    println("Step 1 - After map (+5 grace): $curvedScores")

    val passingScores = curvedScores.filter { it >= 70 }
    println("Step 2 - After filter (>= 70): $passingScores")

    val totalPassing = passingScores.reduce { acc, score -> acc + score }
    println("Step 3 - After reduce (sum of passing scores): $totalPassing")

    println("\n=== 3. SORTING OBJECTS & GROUPBY ===")
    val students = listOf(
        StudentRecord(1, "Aarav", "CSE", 84.5),
        StudentRecord(2, "Riya", "AI", 92.0),
        StudentRecord(3, "Ankit", "CSE", 76.8),
        StudentRecord(4, "Meera", "AI", 88.4),
        StudentRecord(5, "Kabir", "DS", 90.1)
    )

    val sortedByPctDesc = students.sortedByDescending { it.percentage }
    println("Students sorted by percentage (high to low):")
    sortedByPctDesc.forEach { s ->
        println("  ${s.name} (${s.course}) -> ${s.percentage}%")
    }

    val groupedByCourse = students.groupBy { it.course }
    println("\nStudents grouped by course (groupBy):")
    groupedByCourse.forEach { (course, group) ->
        println("  $course: ${group.map { "${it.name} (${it.percentage}%)" }}")
    }
}