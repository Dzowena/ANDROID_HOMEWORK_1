package com.example.homework_1

open class Account(val accountNumber: String, val ownerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double{
        return balance
    }

    fun deposit(amount: Double){
        if(amount > 0){
            balance += amount
            println("Deposit successful. New balance: $balance")
        }else {
            println("Invalid deposit amount. Amount must be greater than 0.")
        }
    }

    open fun withdraw(amount: Double){
        if(amount > 0 && balance >= amount){
            balance -= amount
            println("Withdrawal successful. New balance: $balance")
        } else {
            println("Withdrawal failed: Insufficient funds or invalid amount.")
        }
    }

    fun printInfo(){
        println("Account Number: $accountNumber")
        println("Owner name: $ownerName")
        println("Current Balance: $balance")
    }
}