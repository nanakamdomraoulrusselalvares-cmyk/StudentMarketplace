package com.wamba.studentmarketplace.ui.products

import androidx.lifecycle.ViewModel
import com.wamba.studentmarketplace.data.model.Product
import com.wamba.studentmarketplace.data.repository.MarketplaceRepository
import kotlinx.coroutines.flow.StateFlow

class ProductListViewModel : ViewModel() {
    val products: StateFlow<List<Product>> = MarketplaceRepository.products

    private val categories = listOf("All", "Textbooks", "Electronics", "Sports & Outdoors", "Furniture", "Study Materials", "Music", "Appliances")
    var selectedCategory = androidx.compose.runtime.mutableStateOf("All")
    var searchQuery = androidx.compose.runtime.mutableStateOf("")

    fun filteredProducts(allProducts: List<Product>): List<Product> {
        return allProducts.filter { product ->
            val matchesCategory = selectedCategory.value == "All" || product.category == selectedCategory.value
            val matchesSearch = searchQuery.value.isBlank() ||
                    product.title.contains(searchQuery.value, ignoreCase = true) ||
                    product.description.contains(searchQuery.value, ignoreCase = true)
            matchesCategory && matchesSearch
        }
    }

    fun getCategories() = categories
}
