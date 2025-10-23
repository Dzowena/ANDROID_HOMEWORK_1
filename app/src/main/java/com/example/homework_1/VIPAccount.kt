package com.example.homework_1

class VIPAccount(accountNumber: String, ownerName: String, val transactionFee: Double = 2.0) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if(amount > 0 && getBalance() >= totalAmount){
            super.withdraw(totalAmount)
            println("Transaction fee of $transactionFee applied. Total withdrawn: $totalAmount")
        }else {
            println("Withdrawa; failed: Insufficient funds or invalid amount.")
        }
    }
}