// I
open class Account(val accountNumber: String, val ownerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("ანგარიში ($accountNumber): დეპოზიტი $amount. ახალი ბალანსი: $balance")
        } else {
            println("ანგარიში ($accountNumber): შეცდომა: დეპოზიტის თანხა უნდა იყოს დადებითი.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount
                println("ანგარიში ($accountNumber): გამოტანა $amount. ახალი ბალანსი: $balance")
            } else {
                println("ანგარიში ($accountNumber): ოპერაცია ვერ შესრულდა. არასაკმარისი ბალანსი. მოთხოვნა: $amount, ბალანსი: $balance")
            }
        } else {
            println("ანგარიში ($accountNumber): შეცდომა: გამოტანის თანხა უნდა იყოს დადებითი.")
        }
    }

    fun printInfo() {
        println("\n--- ანგარიშის ინფორმაცია ---")
        println("ტიპი: ${this::class.simpleName}")
        println("ნომერი: $accountNumber")
        println("მფლობელი: $ownerName")
        println("ბალანსი: $balance")
        println("--------------------------")
    }
}

// II

class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val maxWithdrawal = 500.0

        if (amount > maxWithdrawal) {
            println("შემნახველი ანგარიში ($accountNumber): შეცდომა: გამოტანის ლიმიტია $maxWithdrawal. თქვენი მოთხოვნა: $amount")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(accountNumber: String, ownerName: String, val transactionFee: Double = 2.0) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount <= 0) {
            println("VIP ანგარიში ($accountNumber): შეცდომა: გამოტანის თანხა უნდა იყოს დადებითი.")
            return
        }

        val totalAmount = amount + transactionFee
        println("VIP ანგარიში ($accountNumber): გამოტანის მოთხოვნა: $amount, საკომისიო: $transactionFee. სულ: $totalAmount")

        if (getBalance() >= totalAmount) {
            super.withdraw(totalAmount)
        } else {
            println("VIP ანგარიში ($accountNumber): ოპერაცია ვერ შესრულდა. არასაკმარისი ბალანსი. მოთხოვნა: $totalAmount, ბალანსი: ${getBalance()}")
        }
    }
}

fun main() {
    println("--- ნაწილი III: ობიექტების შექმნა და ტესტირება ---\n")

    val acc1 = SavingsAccount("S101", "გიორგი გ.")
    val acc2 = VIPAccount("V202", "მარიამი ა.")

    println("\n=== SavingsAccount ტესტირება (S101) ===")
    acc1.deposit(1000.0)

    println("\nტესტი #1: გამოტანა 300.0 (უნდა იმუშაოს)")
    acc1.withdraw(300.0)

    println("\nტესტი #2: გამოტანა 600.0 (არ უნდა იმუშაოს ლიმიტის გამო)")
    acc1.withdraw(600.0)

    acc1.printInfo()

    println("\n=== VIPAccount ტესტირება (V202) ===")
    acc2.deposit(1000.0)

    println("\nტესტი #3: გამოტანა 50.0 (უნდა გამოაკლოს 50 + 2 = 52)")
    acc2.withdraw(50.0)

    println("\nტესტი #4: გამოტანა 1000.0 (არ უნდა იმუშაოს არასაკმარისი ბალანსის გამო, რადგან 1000 + 2 > 948)")
    acc2.withdraw(1000.0)

    acc2.printInfo()


    println("\n=== პოლიმორფიზმის დემონსტრაცია ===")
    val accounts: List<Account> = listOf(acc1, acc2)

    for (account in accounts) {
        println("\nანგარიში (${account.accountNumber}): ვამატებთ 50.0-ს (პოლიმორფული deposit-ის გამოყენება)")
        account.deposit(50.0)

        account.printInfo()
    }
}