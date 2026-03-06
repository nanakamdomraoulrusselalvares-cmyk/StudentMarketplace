package com.wamba.studentmarketplace.data.model

data class Product(
    val id: String,
    val title: String,
    val description: String,
    val price: Double,
    val category: String,
    val sellerName: String,
    val sellerEmail: String,
    val sellerPhone: String,
    val imageUrl: String,
    val condition: String,
    val location: String
)
