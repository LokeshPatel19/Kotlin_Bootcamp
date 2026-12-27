package day05

fun main() {
    val students = mutableMapOf<String, Int>()

    println("================================")
    println("     STUDENT MARKS SYSTEM")
    println("================================")

    while (true) {
        println("\n1. Add Student")
        println("2. Display Students")
        println("3. Calculate Average")
        println("4. Find Topper")
        println("5. Exit")

        print("\nEnter your choice: ")
        val choice = readln()

        when (choice) {
            "1" -> {
                print("\nEnter student name: ")
                val name = readln().trim()

                if (name.isEmpty()) {
                    println("Name cannot be empty!")
                } else if (students.containsKey(name)) {
                    println("Student already exists!")
                } else {
                    print("Enter marks: ")
                    val marks = readln().toIntOrNull()

                    if (marks == null || marks < 0 || marks > 100) {
                        println("Invalid marks! Enter a number from 0 to 100.")
                    } else {
                        students[name] = marks
                        println("\nStudent added successfully!")
                    }
                }
            }

            "2" -> {
                if (students.isEmpty()) {
                    println("\nNo students added yet.")
                } else {
                    println("\nStudent Name       Marks")
                    for ((name, marks) in students) {
                        println("$name               $marks")
                    }
                }
            }

            "3" -> {
                if (students.isEmpty()) {
                    println("\nNo students added yet.")
                } else {
                    var total = 0
                    for (marks in students.values) {
                        total += marks
                    }
                    val average = total.toDouble() / students.size
                    println("\nClass Average: $average")
                }
            }

            "4" -> {
                if (students.isEmpty()) {
                    println("\nNo students added yet.")
                } else {
                    var maxMarks = -1
                    for (marks in students.values) {
                        if (marks > maxMarks) {
                            maxMarks = marks
                        }
                    }

                    // Prints all students who got the highest marks (handles ties)
                    for ((name, marks) in students) {
                        if (marks == maxMarks) {
                            println("\nTopper: $name")
                            println("Marks: $marks")
                        }
                    }
                }
            }

            "5" -> {
                println("\nExiting application...")
                break
            }

            else -> println("\nInvalid choice! Please select 1 to 5.")
        }

        println("\n--------------------------------")
    }
}
