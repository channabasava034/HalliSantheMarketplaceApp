package com.example.hallisante.ui

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.hallisante.data.Product

class ProductViewModel : ViewModel() {
    private val _products = mutableStateListOf<Product>()
    val products: List<Product> = _products

    fun addProduct(product: Product) {
        _products.add(product)
    }

    // Initial mock data
    init {
        _products.add(Product(name = "Channapatna Toy", price = 250.0, category = "Toys"))
        _products.add(Product(name = "Silk Saree", price = 5000.0, category = "Clothing"))
        _products.add(Product(name = "Clay Pot", price = 150.0, category = "Home"))
    }
}
