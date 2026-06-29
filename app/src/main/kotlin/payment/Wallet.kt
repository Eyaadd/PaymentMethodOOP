package com.example.paymentsystemoop

class Wallet(
    val walletID: String,
    var balance: Double,
) : PaymentMethod {
    override fun pay(amount: Double) {
        if (balance >= amount) {
            balance -= amount
            println("Paid $amount using Wallet ID $walletID")
            println("Remaining Balance: $balance")
        } else {
            println("Payment failed: insufficient wallet balance")
        }
    }

}
