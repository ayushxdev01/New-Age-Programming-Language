fun main() {
    println("=== 1. NULLABLE (String?) VS NON-NULLABLE (String) ===")
    val nonNullableName: String = "Ayush"
    var nullableName: String? = "Clojure"

    println("Non-nullable String: $nonNullableName (length: ${nonNullableName.length})")
    println("Nullable String (non-null value): $nullableName")

    nullableName = null
    println("Nullable String (set to null): $nullableName")

    println("\n=== 2. SAFE CALL OPERATOR (?.) ===")
    val presentTitle: String? = "Kotlin Lab 14"
    val absentTitle: String? = null
    println("Safe call on non-null ('Kotlin Lab 14')?.uppercase(): ${presentTitle?.uppercase()}")
    println("Safe call on null (null)?.uppercase(): ${absentTitle?.uppercase()}")

    println("\n=== 3. ELVIS OPERATOR (?:) FOR DEFAULT VALUE ===")
    val resolvedPresent = presentTitle ?: "Untitled Lab"
    val resolvedAbsent = absentTitle ?: "Untitled Lab"
    val fallbackLength = absentTitle?.length ?: -1
    println("Elvis with present value: $resolvedPresent")
    println("Elvis with null value: $resolvedAbsent")
    println("Safe call + Elvis for length on null: $fallbackLength")

    println("\n=== 4. FORCE UNWRAP (!!) WITH TRY-CATCH FOR NullPointerException ===")
    val forcedNull: String? = null
    try {
        println("Attempting forced unwrap (!!) on null...")
        val forcedLength = forcedNull!!.length
        println("Length: $forcedLength")
    } catch (e: NullPointerException) {
        println("Caught NullPointerException during !! unwrap: ${e.message ?: "null reference unwrapped"}")
    }
}