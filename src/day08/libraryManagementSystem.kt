package day08

class Book(
    val bookId: Int,
    initialTitle: String,
    initialAuthor: String
) {
    // Custom setter prevents title from ever becoming blank
    var title: String = "Untitled"
        set(value) {
            if (value.isNotBlank()) {
                field = value.trim()
            } else {
                println("Error: Book title cannot be blank.")
            }
        }

    // Custom setter prevents author from ever becoming blank
    var author: String = "Unknown"
        set(value) {
            if (value.isNotBlank()) {
                field = value.trim()
            } else {
                println("Error: Author name cannot be blank.")
            }
        }

    // Private setter: outside code can check availability, but only borrow/return can change it
    var isAvailable: Boolean = true
        private set

    init {
        require(bookId > 0) { "Book ID must be positive." }
        require(initialTitle.isNotBlank()) { "Book title cannot be blank." }
        require(initialAuthor.isNotBlank()) { "Author name cannot be blank." }

        title = initialTitle
        author = initialAuthor
    }

    // Internal state transitions controlled by the Book itself
    fun markBorrowed() {
        isAvailable = false
    }

    fun markReturned() {
        isAvailable = true
    }

    override fun toString(): String {
        val status = if (isAvailable) "Available" else "Borrowed"
        return "ID: $bookId | '$title' by $author [$status]"
    }
}

class Library(val libraryName: String) {
    private val books = mutableListOf<Book>()

    fun addBook(book: Book) {
        if (books.any { it.bookId == book.bookId }) {
            println("Error: Book with ID ${book.bookId} already exists.")
            return
        }
        books.add(book)
        println("Added: ${book.title}")
    }

    fun removeBook(bookId: Int) {
        val book = searchBookById(bookId)
        if (book == null) {
            println("Error: Book ID $bookId not found.")
        } else if (!book.isAvailable) {
            // Policy: Do not remove a book that is currently borrowed
            println("Error: Cannot remove '${book.title}' because it is currently borrowed.")
        } else {
            books.remove(book)
            println("Removed: ${book.title}")
        }
    }

    fun searchBookById(bookId: Int): Book? {
        return books.find { it.bookId == bookId }
    }

    fun borrowBook(bookId: Int) {
        val book = searchBookById(bookId)
        when {
            book == null -> println("Error: Book ID $bookId not found.")
            !book.isAvailable -> println("Error: '${book.title}' is already borrowed.")
            else -> {
                book.markBorrowed()
                println("Borrowed: '${book.title}'")
            }
        }
    }

    fun returnBook(bookId: Int) {
        val book = searchBookById(bookId)
        when {
            book == null -> println("Error: Book ID $bookId not found.")
            book.isAvailable -> println("Error: '${book.title}' was not borrowed.")
            else -> {
                book.markReturned()
                println("Returned: '${book.title}'")
            }
        }
    }

    fun displayAllBooks() {
        println("\n--- All Books in $libraryName ---")
        if (books.isEmpty()) {
            println("No books in library.")
            return
        }
        for (book in books) {
            println(book)
        }
    }

    fun displayAvailableBooks() {
        println("\n--- Available Books in $libraryName ---")
        val available = books.filter { it.isAvailable }
        if (available.isEmpty()) {
            println("No books currently available.")
            return
        }
        for (book in available) {
            println(book)
        }
    }
}

fun main() {
    val library = Library("City Central Library")

    val book1 = Book(1, "Clean Code", "Robert Martin")
    val book2 = Book(2, "Kotlin in Action", "Dmitry Jemerov")
    val duplicateBook = Book(1, "Duplicate Book", "Someone")

    library.addBook(book1)
    library.addBook(book2)
    library.addBook(duplicateBook) // Rejected

    library.displayAllBooks()

    // Test borrowing & returning
    library.borrowBook(1)
    library.borrowBook(1) // Rejected (already borrowed)
    library.removeBook(1) // Rejected (currently borrowed)

    library.displayAvailableBooks()

    library.returnBook(1)
    library.returnBook(1) // Rejected (already available)
    library.removeBook(1) // Succeeds now

    library.displayAllBooks()
}
