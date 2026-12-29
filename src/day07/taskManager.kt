package day07

data class Task(
    val id: Int,
    val title: String,
    val isCompleted: Boolean = false
)

// Counter to guarantee every new task gets a unique ID, even after deletions
var nextId = 1

fun main() {
    val tasks = mutableListOf<Task>()

    while (true) {
        println("\n===== TO-DO MANAGER =====")
        println("1. Add Task")
        println("2. Delete Task")
        println("3. List Tasks")
        println("4. Mark Task as Done")
        println("5. Exit")

        print("\nEnter your choice: ")
        val choice = readln().trim()

        when (choice) {
            "1" -> addTask(tasks)
            "2" -> deleteTask(tasks)
            "3" -> listTasks(tasks)
            "4" -> markTaskAsDone(tasks)
            "5" -> {
                println("\nExiting To-Do Manager...")
                break
            }
            else -> println("\nInvalid choice! Please select 1 to 5.")
        }
    }
}

// 1. Add Task
fun addTask(tasks: MutableList<Task>) {
    print("\nEnter task title: ")
    val title = readln().trim()

    if (title.isBlank()) {
        println("Error: Task title cannot be empty.")
        return
    }

    val newTask = Task(id = nextId, title = title)
    tasks.add(newTask)
    nextId++

    println("\nTask added successfully!")
}

// 2. Delete Task
fun deleteTask(tasks: MutableList<Task>) {
    if (tasks.isEmpty()) {
        println("\nNo tasks available to delete.")
        return
    }

    print("\nEnter task ID: ")
    val id = readln().trim().toIntOrNull()

    if (id == null) {
        println("Error: Please enter a valid number for ID.")
        return
    }

    val taskToRemove = tasks.find { it.id == id }

    if (taskToRemove != null) {
        tasks.remove(taskToRemove)
        println("\nTask deleted successfully!")
    } else {
        println("\nTask with ID $id not found.")
    }
}

// 3. List Tasks
fun listTasks(tasks: List<Task>) {
    if (tasks.isEmpty()) {
        println("\nYour task list is empty.")
        return
    }

    println("\n===== YOUR TASKS =====")
    for (task in tasks) {
        val status = if (task.isCompleted) "Done" else "Pending"
        println("\nID: ${task.id}")
        println("Title: ${task.title}")
        println("Status: $status")
    }
}

// 4. Mark Task as Done (using data class copy)
fun markTaskAsDone(tasks: MutableList<Task>) {
    if (tasks.isEmpty()) {
        println("\nNo tasks available to update.")
        return
    }

    print("\nEnter task ID: ")
    val id = readln().trim().toIntOrNull()

    if (id == null) {
        println("Error: Please enter a valid number for ID.")
        return
    }

    // Find the position (index) of the task in the list
    val index = tasks.indexOfFirst { it.id == id }

    if (index != -1) {
        val oldTask = tasks[index]
        tasks[index] = oldTask.copy(isCompleted = true)
        println("\nTask marked as completed!")
    } else {
        println("\nTask with ID $id not found.")
    }
}
