package com.example.homework_1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        main()
    }

    fun main(){
        val savings = SavingsAccount("S101", "George G.")
        val vip = VIPAccount("V202", "Mariam A.")

        savings.deposit(1000.0)
        vip.deposit(1000.0)

        println("\nTesting SavingsAccount withdrawal limit:")
        savings.withdraw(600.0)
        savings.withdraw(400.0)

        println("\nTesting VIPAccount withdrawal with fee:")
        vip.withdraw(400.0)

        println("\nFinal Account States:")
        savings.printInfo()
        println("--------------------")
        vip.printInfo()

    }
}