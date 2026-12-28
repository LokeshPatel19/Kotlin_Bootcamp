package day06

data class Employee(
    val id: Int,
    val name: String,
    val age: Int,
    val salary: Double,
    val department: String,
    val city: String
)

fun main() {
    val employees = listOf(
        Employee(1, "Amit", 25, 30000.0, "Android", "Nagpur"),
        Employee(2, "Rahul", 30, 50000.0, "Backend", "Pune"),
        Employee(3, "Priya", 27, 45000.0, "Android", "Mumbai"),
        Employee(4, "Neha", 24, 25000.0, "HR", "Nagpur"),
        Employee(5, "Rohit", 32, 60000.0, "Backend", "Pune"),
        Employee(6, "Sneha", 29, 55000.0, "HR", "Mumbai"),
        Employee(7, "Karan", 26, 35000.0, "Android", "Pune"),
        Employee(8, "Pooja", 31, 70000.0, "Finance", "Mumbai"),
        Employee(9, "Vikas", 28, 40000.0, "Finance", "Nagpur"),
        Employee(10, "Anjali", 23, 28000.0, "Android", "Mumbai")
    )

    // Problem 1 – Extract Employee Names
    val names: List<String> = employees.map { it.name }
    println("1. Names: $names\n")

    // Problem 2 – Extract Employee Salaries
    val salaries: List<Double> = employees.map { it.salary }
    println("2. Salaries: $salaries\n")

    // Problem 3 – Find High Salary Employees (> 40,000)
    val highSalaryEmployees = employees.filter { it.salary > 40000.0 }
    println("3. Salary > 40,000:")
    highSalaryEmployees.forEach { println("   $it") }
    println()

    // Problem 4 – Find Employees by Department (Android)
    val androidEmployees = employees.filter { it.department == "Android" }
    println("4. Android Department:")
    androidEmployees.forEach { println("   $it") }
    println()

    // Problem 5 – Give Employees a 10% Salary Increase (using copy)
    val hikedEmployees = employees.map { it.copy(salary = it.salary * 1.10) }
    println("5. After 10% Hike:")
    hikedEmployees.forEach { println("   ${it.name}: ${it.salary}") }
    println()

    // Problem 6 – Group Employees by Department
    val byDepartment: Map<String, List<Employee>> = employees.groupBy { it.department }
    println("6. Grouped by Department:")
    byDepartment.forEach { (dept, list) -> println("   $dept -> ${list.map { it.name }}") }
    println()

    // Problem 7 – Group Employees by City
    val byCity: Map<String, List<Employee>> = employees.groupBy { it.city }
    println("7. Grouped by City:")
    byCity.forEach { (city, list) -> println("   $city -> ${list.map { it.name }}") }
    println()

    // Problem 8 – Count Employees in Each Department
    val countByDept: Map<String, Int> = employees
        .groupBy { it.department }
        .mapValues { it.value.size }
    println("8. Count by Department: $countByDept\n")

    // Problem 9 – Find Employees Sorted by Salary (Highest to Lowest)
    val sortedBySalary = employees.sortedByDescending { it.salary }
    println("9. Sorted by Salary (High to Low):")
    sortedBySalary.forEach { println("   ${it.name}: ${it.salary}") }
    println()

    // Problem 10 – Department-wise Average Salary
    val avgSalaryByDept: Map<String, Double> = employees
        .groupBy { it.department }
        .mapValues { entry -> entry.value.map { it.salary }.average() }
    println("10. Average Salary by Department: $avgSalaryByDept")
}
