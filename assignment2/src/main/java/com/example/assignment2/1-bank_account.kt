package com.example.assignment2

class BankAccount(val accountID: String, var balance: Double) {

    constructor() : this("DEFAULT", 0.0)

    init {
        println("Account $accountID created with balance: $balance")
    }

    fun deposit(amount: Double) {
        if (amount <= 0) {
            println("Error: Deposit amount must be positive")
            return
        }
        balance += amount
        println("Deposited $amount -> New balance: $balance")
    }

    fun withdraw(amount: Double) {
        if (amount <= 0) {
            println("Error: Withdrawal amount must be positive")
        } else if (amount > balance) {
            println("Error: Insufficient balance to withdraw $amount")
        } else {
            balance -= amount
            println("Withdrew $amount -> New balance: $balance")
        }
    }
}

fun main() {
    val account = BankAccount("ACC-101", 1000.0)
    account.deposit(500.0)
    account.withdraw(400.0)
    account.withdraw(2000.0)
}