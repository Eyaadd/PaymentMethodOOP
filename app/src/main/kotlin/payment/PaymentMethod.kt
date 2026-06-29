package com.example.paymentsystemoop

sealed interface PaymentMethod {
    fun pay(amount: Double)
}
