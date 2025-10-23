package com.example.homework_1

class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if(amount > 500){
            println("Withdrawal failed: Transaction limit of 500 exceeded.")
        }else {
            super.withdraw(amount)
        }
    }
}