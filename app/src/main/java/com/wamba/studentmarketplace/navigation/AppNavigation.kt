package com.wamba.studentmarketplace.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.wamba.studentmarketplace.ui.chat.ChatListScreen
import com.wamba.studentmarketplace.ui.chat.ChatWindowScreen
import com.wamba.studentmarketplace.ui.detail.ProductDetailScreen
import com.wamba.studentmarketplace.ui.login.LoginScreen
import com.wamba.studentmarketplace.ui.products.ProductListScreen
import com.wamba.studentmarketplace.ui.profile.ProfileScreen
import com.wamba.studentmarketplace.ui.sell.SellItemScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.ProductList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.ProductList.route) {
            ProductListScreen(
                onProductClick = { productId ->
                    navController.navigate(Screen.ProductDetail.createRoute(productId))
                },
                onSellClick = { navController.navigate(Screen.SellItem.route) },
                onChatClick = { navController.navigate(Screen.Chat.route) },
                onProfileClick = { navController.navigate(Screen.Profile.route) }
            )
        }

        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            ProductDetailScreen(
                productId = productId,
                onBackClick = { navController.popBackStack() },
                onContactSeller = { threadId ->
                    navController.navigate(Screen.ChatWindow.createRoute(threadId))
                }
            )
        }

        composable(Screen.SellItem.route) {
            SellItemScreen(
                onBackClick = { navController.popBackStack() },
                onItemPosted = { navController.popBackStack() }
            )
        }

        composable(Screen.Chat.route) {
            ChatListScreen(
                onBackClick = { navController.popBackStack() },
                onThreadClick = { threadId ->
                    navController.navigate(Screen.ChatWindow.createRoute(threadId))
                }
            )
        }

        composable(
            route = Screen.ChatWindow.route,
            arguments = listOf(navArgument("threadId") { type = NavType.StringType })
        ) { backStackEntry ->
            val threadId = backStackEntry.arguments?.getString("threadId") ?: ""
            ChatWindowScreen(
                threadId = threadId,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onBackClick = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
