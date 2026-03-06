package com.wamba.studentmarketplace.ui.sell

import androidx.lifecycle.ViewModel
import com.wamba.studentmarketplace.data.model.Product
import com.wamba.studentmarketplace.data.repository.MarketplaceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

data class SellItemUiState(
    val title: String = "",
    val description: String = "",
    val price: String = "",
    val category: String = "Electronics",
    val condition: String = "Good",
    val location: String = "",
    val imageSelected: Boolean = false,
    val isPosted: Boolean = false,
    val error: String? = null
)

class SellItemViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SellItemUiState())
    val uiState: StateFlow<SellItemUiState> = _uiState.asStateFlow()

    val categories = listOf("Textbooks", "Electronics", "Sports & Outdoors", "Furniture", "Study Materials", "Music", "Appliances", "Other")
    val conditions = listOf("Like New", "Good", "Fair", "For Parts")

    fun onTitleChange(value: String) { _uiState.value = _uiState.value.copy(title = value, error = null) }
    fun onDescriptionChange(value: String) { _uiState.value = _uiState.value.copy(description = value, error = null) }
    fun onPriceChange(value: String) { _uiState.value = _uiState.value.copy(price = value, error = null) }
    fun onCategoryChange(value: String) { _uiState.value = _uiState.value.copy(category = value) }
    fun onConditionChange(value: String) { _uiState.value = _uiState.value.copy(condition = value) }
    fun onLocationChange(value: String) { _uiState.value = _uiState.value.copy(location = value) }
    fun onSelectImage() { _uiState.value = _uiState.value.copy(imageSelected = true) }

    fun onPostItem() {
        val state = _uiState.value
        when {
            state.title.isBlank() -> { _uiState.value = state.copy(error = "Please enter a title"); return }
            state.description.isBlank() -> { _uiState.value = state.copy(error = "Please add a description"); return }
            state.price.isBlank() -> { _uiState.value = state.copy(error = "Please enter a price"); return }
            state.price.toDoubleOrNull() == null -> { _uiState.value = state.copy(error = "Invalid price"); return }
            state.location.isBlank() -> { _uiState.value = state.copy(error = "Please enter a location"); return }
        }

        val mockImageUrls = mapOf(
            "Textbooks" to "https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400",
            "Electronics" to "https://images.unsplash.com/photo-1498049794561-7780e7231661?w=400",
            "Sports & Outdoors" to "https://images.unsplash.com/photo-1517649763962-0c623066013b?w=400",
            "Furniture" to "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=400",
            "Music" to "https://images.unsplash.com/photo-1510915361894-db8b60106cb1?w=400",
            "Study Materials" to "https://images.unsplash.com/photo-1456513080510-7bf3a84b82f8?w=400",
            "Appliances" to "https://images.unsplash.com/photo-1584568694244-14fbdf83bd30?w=400",
            "Other" to "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400"
        )

        val newProduct = Product(
            id = UUID.randomUUID().toString(),
            title = state.title,
            description = state.description,
            price = state.price.toDouble(),
            category = state.category,
            sellerName = MarketplaceRepository.currentUser.name,
            sellerEmail = MarketplaceRepository.currentUser.email,
            sellerPhone = MarketplaceRepository.currentUser.phone,
            imageUrl = mockImageUrls[state.category] ?: mockImageUrls["Other"]!!,
            condition = state.condition,
            location = state.location
        )
        MarketplaceRepository.addProduct(newProduct)
        _uiState.value = state.copy(isPosted = true)
    }
}
