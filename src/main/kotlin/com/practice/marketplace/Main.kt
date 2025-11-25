package com.practice.marketplace

import java.util.Scanner

fun main() {
    // 1. Створюємо "Базу даних" товарів (асортимент магазину)
    val shopInventory = listOf(
        Product(1, "Laptop", 1500.0),
        Product(2, "Mouse", 25.0),
        Product(3, "Keyboard", 50.0),
        Product(4, "Monitor", 300.0)
    )

    val cart = Cart()
    val scanner = Scanner(System.`in`)

    // Вивід таблички як на скріншоті
    println("=== Marketplace ===")
    println("+---+---------+-------+")
    println("| ID| Product | Price |")
    println("+---+---------+-------+")
    shopInventory.forEach {
        // Форматування рядка для гарної таблиці
        println("| ${it.id.toString().padEnd(2)}| ${it.name.padEnd(8)}| ${it.price.toString().padEnd(6)}|")
    }
    println("+---+---------+-------+")

    // Основний цикл програми
    while (true) {
        println("\nChoose action: add <id>, remove <id>, view, exit")
        print("> ")

        val input = scanner.nextLine()
        val parts = input.split(" ") // Розбиваємо ввід на частини (наприклад ["add", "1"])
        val command = parts[0]

        when (command) {
            "add" -> {
                if (parts.size > 1) {
                    val id = parts[1].toIntOrNull()
                    val product = shopInventory.find { it.id == id }
                    if (product != null) {
                        cart.addProduct(product)
                    } else {
                        println("Товар з таким ID не знайдено в магазині.")
                    }
                } else {
                    println("Вкажіть ID товару (наприклад: add 1)")
                }
            }
            "remove" -> {
                if (parts.size > 1) {
                    val id = parts[1].toIntOrNull()
                    if (id != null) cart.removeProduct(id)
                } else {
                    println("Вкажіть ID товару для видалення (наприклад: remove 1)")
                }
            }
            "view" -> {
                cart.viewCart() // Той самий TODO, що був на скріншоті
            }
            "exit" -> {
                println("Дякуємо за покупку!")
                return // Вихід з програми
            }
            else -> println("Invalid command.")
        }
    }
}