package com.example.paymentsystemoop

open class User(
    val id: Int,
    val name: String,
) {
    open fun displayInfo() {
        println("User: $name")
    }
}
