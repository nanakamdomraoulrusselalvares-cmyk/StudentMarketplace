package com.wamba.studentmarketplace.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object ProductList : Screen("product_list")
    object ProductDetail : Screen("product_detail/{productId}") {
        fun createRoute(productId: String) = "product_detail/$productId"
    }
    object SellItem : Screen("sell_item")
    object Chat : Screen("chat")
    object ChatWindow : Screen("chat_window/{threadId}") {
        fun createRoute(threadId: String) = "chat_window/$threadId"
    }
    object Profile : Screen("profile")
}
