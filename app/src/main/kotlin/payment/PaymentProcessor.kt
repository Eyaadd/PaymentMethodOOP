package com.example.paymentsystemoop

class PaymentProcessor {

    // This is where the Strategy pattern is used,
    // it makes sure whenever new paymentMethod is added,
    // no need to change the way we display/print the processPayment
    fun processPayment(user: User, paymentMethod: PaymentMethod, amount: Double) {
        user.displayInfo()
        paymentMethod.pay(amount)
    }
}
