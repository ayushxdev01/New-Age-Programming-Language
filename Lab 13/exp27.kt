import java.util.Scanner

class Student(
    val rollNo: Int,
    var name: String,
    var course: String,
    private var percentage: Double
) {
    fun updateFromInput(scanner: Scanner) {
        print("Enter new name for Roll No $rollNo: ")
        val newName = scanner.next().trim()
        if (newName.isNotEmpty()) {
            name = newName
        }

        print("Enter new course: ")
        val newCourse = scanner.next().trim()
        if (newCourse.isNotEmpty()) {
            course = newCourse
        }

        print("Enter new percentage: ")
        percentage = scanner.nextDouble()
    }

    fun displayDetails() {
        println("----------------------------------------")
        println("Roll No    : $rollNo")
        println("Name       : $name")
        println("Course     : $course")
        println("Percentage : ${"%.2f".format(percentage)}%")
        println("----------------------------------------")
    }
}

fun main() {
    val scanner = Scanner(System.`in`)

    val s1 = Student(101, "Aarav", "B.Tech CSE", 82.5)
    val s2 = Student(102, "Neha", "B.Tech CSE", 88.0)

    println("=== Initial Student Details ===")
    s1.displayDetails()
    s2.displayDetails()

    println("\n=== Update Student 1 ===")
    s1.updateFromInput(scanner)
    s1.displayDetails()

    println("\n=== Update Student 2 ===")
    s2.updateFromInput(scanner)
    s2.displayDetails()
}