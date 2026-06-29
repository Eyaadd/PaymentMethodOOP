package com.example.paymentsystemoop

fun main() {
    val admin1 = AdminUser(
        name = "Mahmoud",
        id = 1234
    )
    val guest = Guest(
        name = "Eyad",
        id = 1234
    )
    val visa = CreditCard(
        cardNumber = "12345678901000",
        cardHolderName = "Eyad"
    )
    val cash = Cash()

    val wallet = Wallet(
        walletID = "W1234",
        balance = 600.5
    )

    val paymentProcessor = PaymentProcessor()

    paymentProcessor.processPayment(
        admin1,
        paymentMethod = visa,
        amount = 750.5,
    )

    paymentProcessor.processPayment(
        guest,
        paymentMethod = cash,
        amount = 550.5,
    )

    paymentProcessor.processPayment(
        guest,
        paymentMethod = wallet,
        amount = 600.5,
    )

    paymentProcessor.processPayment(
        guest,
        paymentMethod = wallet,
        amount = 700.0,
    )
}
