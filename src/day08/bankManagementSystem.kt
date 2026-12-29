package day08

class BankAccount(
    val accountNumber: String, // Public read-only
    initialHolder: String,
    initialBalance: Double
) {
    // Custom setter: keeps previous valid name if a blank name is assigned
    var accountHolder: String = "Unknown"
        set(value) {
            if (value.isNotBlank()) {
                field = value.trim()
            } else {
                println("Error: Account holder name cannot be blank.")
            }
        }

    // Private setter: readable outside, but can only be changed inside this class
    var balance: Double = 0.0
        private set

    var isActive: Boolean = true
        private set

    init {
        require(accountNumber.isNotBlank()) { "Account number cannot be blank." }
        require(initialHolder.isNotBlank()) { "Account holder name cannot be blank." }
        require(initialBalance >= 0.0) { "Initial balance cannot be negative." }

        accountHolder = initialHolder
        balance = initialBalance
    }

    fun deposit(amount: Double) {
        if (!isActive) {
            println("Error: Cannot deposit into an inactive account.")
            return
        }
        if (amount <= 0.0) {
            println("Error: Deposit amount must be greater than ₹0.")
            return
        }
        balance += amount
        println("Deposited ₹$amount. New Balance: ₹$balance")
    }

    fun withdraw(amount: Double) {
        if (!isActive) {
            println("Error: Cannot withdraw from an inactive account.")
            return
        }
        if (amount <= 0.0) {
            println("Error: Withdrawal amount must be greater than ₹0.")
            return
        }
        if (amount > balance) {
            println("Error: Insufficient funds. Current Balance: ₹$balance")
            return
        }
        balance -= amount
        println("Withdrew ₹$amount. New Balance: ₹$balance")
    }

    fun displayBalance() {
        val status = if (isActive) "Active" else "Inactive"
        println("Account [$accountNumber] | Holder: $accountHolder | Balance: ₹$balance | Status: $status")
    }

    fun activateAccount() {
        isActive = true
        println("Account $accountNumber is now Active.")
    }

    fun deactivateAccount() {
        isActive = false
        println("Account $accountNumber is now Inactive.")
    }
}

fun main() {
    val account = BankAccount("ACC101", "Amit", 5000.0)
    account.displayBalance()

    // Test deposits & withdrawals
    account.deposit(1000.0)
    account.deposit(-200.0) // Rejected
    account.withdraw(500.0)
    account.withdraw(10000.0) // Rejected (insufficient balance)

    // Test custom setter for name
    account.accountHolder = "   " // Rejected, stays "Amit"
    account.accountHolder = "Amit Sharma" // Updated

    // Test inactive account rule
    account.deactivateAccount()
    account.withdraw(200.0) // Rejected (inactive)

    account.activateAccount()
    account.displayBalance()
}
