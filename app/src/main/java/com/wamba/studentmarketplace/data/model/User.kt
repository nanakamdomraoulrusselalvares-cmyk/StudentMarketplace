package com.wamba.studentmarketplace.data.model

data class User(
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val university: String,
    val itemsListed: Int
)
