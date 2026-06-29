package com.example.paymentsystemoop

class CreditCard(
    val cardNumber: String,
    val cardHolderName: String,
) : PaymentMethod {

    override fun pay(amount: Double) {
        println(
            "Paid $amount using Credit Card ending with ${
                cardNumber.removeRange(
                    startIndex = 0,
                    endIndex = cardNumber.lastIndex - 3
                )
            }"
        )
    }

}
