package com.example.paymentsystemoop

class Guest(name: String, id: Int) : User(id, name) {
    fun browseProducts() {
        println("Guest $name is browsing products")
    }
}
