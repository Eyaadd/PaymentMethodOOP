package com.example.paymentsystemoop

class AdminUser(name: String, id: Int) : User(id, name) {
    fun manageUsers() {
        println("Admin $name is managing users")
    }
}
