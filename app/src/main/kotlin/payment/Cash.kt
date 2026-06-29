package com.example.paymentsystemoop

class Cash() : PaymentMethod {
    override fun pay(amount: Double) {
        println("Paid $amount using Cash")
    }

}
