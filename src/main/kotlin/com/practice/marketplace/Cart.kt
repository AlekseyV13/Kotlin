package com.practice.marketplace

class Cart {
    private val items = mutableListOf<Product>()

    fun addProduct(product: Product) {
        items.add(product)
        // Замінили українську на англійську
        println("${product.name} added to cart.")
    }

    fun removeProduct(productId: Int) {
        val product = items.find { it.id == productId }
        if (product != null) {
            items.remove(product)
            println("${product.name} removed from cart.")
        } else {
            println("Product with ID $productId not found in cart.")
        }
    }

    fun viewCart() {
        if (items.isEmpty()) {
            println("Cart is empty.")
        } else {
            println("--- YOUR CART ---")
            items.forEach { println("ID: ${it.id} | ${it.name} | ${it.price}") }
            // Замінили "ЗАГАЛОМ" на "TOTAL"
            println("TOTAL: ${items.sumOf { it.price }}")
            println("-----------------")
        }
    }
}