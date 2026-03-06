package com.wamba.studentmarketplace.data.repository

import com.wamba.studentmarketplace.data.model.ChatMessage
import com.wamba.studentmarketplace.data.model.ChatThread
import com.wamba.studentmarketplace.data.model.Product
import com.wamba.studentmarketplace.data.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object MarketplaceRepository {

    private val mockProducts = mutableListOf(
        Product(
            id = "1",
            title = "Calculus Textbook (Early Transcendentals)",
            description = "James Stewart's Calculus: Early Transcendentals, 8th Edition. Barely used, no highlights or markings. Perfect for Calculus I, II and III. Comes with access code (may or may not be used).",
            price = 45.00,
            category = "Textbooks",
            sellerName = "Alice Martin",
            sellerEmail = "alice.martin@university.edu",
            sellerPhone = "+237 699 123 456",
            imageUrl = "https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400",
            condition = "Like New",
            location = "Campus North Dorm"
        ),
        Product(
            id = "2",
            title = "Mountain Bike - Trek Marlin 5",
            description = "Great condition Trek Marlin 5 mountain bike. 21-speed, hydraulic disc brakes. Perfect for getting around campus. Only used for one semester. Includes helmet and lock.",
            price = 280.00,
            category = "Sports & Outdoors",
            sellerName = "James Nkomo",
            sellerEmail = "j.nkomo@university.edu",
            sellerPhone = "+237 677 234 567",
            imageUrl = "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400",
            condition = "Good",
            location = "South Campus"
        ),
        Product(
            id = "3",
            title = "MacBook Air M1 (2020) - 8GB/256GB",
            description = "Selling my MacBook Air M1. Works flawlessly, battery health at 89%. Comes with original charger and box. Reason for selling: upgrading to newer model. Great for coding and design work.",
            price = 650.00,
            category = "Electronics",
            sellerName = "Sophie Nguyen",
            sellerEmail = "s.nguyen@university.edu",
            sellerPhone = "+237 655 345 678",
            imageUrl = "https://images.unsplash.com/photo-1611186871525-9f91d1dad2e5?w=400",
            condition = "Good",
            location = "Engineering Building"
        ),
        Product(
            id = "4",
            title = "IKEA Desk Lamp - White",
            description = "IKEA RANARP work lamp in excellent condition. Adjustable arm, E14 bulb socket. Perfect for late night studying. Moving out of dorm, must sell.",
            price = 12.00,
            category = "Furniture",
            sellerName = "Carlos Diaz",
            sellerEmail = "c.diaz@university.edu",
            sellerPhone = "+237 688 456 789",
            imageUrl = "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=400",
            condition = "Like New",
            location = "West Campus Housing"
        ),
        Product(
            id = "5",
            title = "Scientific Calculator - TI-84 Plus CE",
            description = "Texas Instruments TI-84 Plus CE graphing calculator. Required for most STEM courses. Includes USB cable and fresh batteries. A must-have for engineering and math students.",
            price = 75.00,
            category = "Electronics",
            sellerName = "Fatima Bello",
            sellerEmail = "f.bello@university.edu",
            sellerPhone = "+237 670 567 890",
            imageUrl = "https://images.unsplash.com/photo-1564939558297-fc396f18e5c7?w=400",
            condition = "Good",
            location = "Math Department"
        ),
        Product(
            id = "6",
            title = "Dorm Room Mini Fridge",
            description = "3.2 cubic foot mini fridge, perfect for dorm life. Keeps items very cold. Small freezer compartment included. Energy efficient. No funny smells, well maintained.",
            price = 90.00,
            category = "Appliances",
            sellerName = "Michael Eto",
            sellerEmail = "m.eto@university.edu",
            sellerPhone = "+237 696 678 901",
            imageUrl = "https://images.unsplash.com/photo-1584568694244-14fbdf83bd30?w=400",
            condition = "Good",
            location = "East Dormitory"
        ),
        Product(
            id = "7",
            title = "Organic Chemistry Notes + Lab Reports",
            description = "Comprehensive notes for Organic Chemistry I & II. Includes all lab reports, reaction mechanism summaries, and exam prep material. These notes helped me get an A!",
            price = 20.00,
            category = "Study Materials",
            sellerName = "Amara Kouassi",
            sellerEmail = "a.kouassi@university.edu",
            sellerPhone = "+237 622 789 012",
            imageUrl = "https://images.unsplash.com/photo-1456513080510-7bf3a84b82f8?w=400",
            condition = "Good",
            location = "Chemistry Building"
        ),
        Product(
            id = "8",
            title = "Acoustic Guitar - Yamaha FG800",
            description = "Yamaha FG800 acoustic guitar. Great sound, perfect for beginners and intermediate players. Comes with a bag, extra strings, capo, and picks. Selling because I'm switching to electric.",
            price = 150.00,
            category = "Music",
            sellerName = "David Tchamba",
            sellerEmail = "d.tchamba@university.edu",
            sellerPhone = "+237 699 890 123",
            imageUrl = "https://images.unsplash.com/photo-1510915361894-db8b60106cb1?w=400",
            condition = "Like New",
            location = "Arts Building"
        )
    )

    private val _products = MutableStateFlow(mockProducts.toList())
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    private val mockChatThreads = mutableListOf(
        ChatThread(
            id = "thread_1",
            productId = "2",
            productTitle = "Mountain Bike - Trek Marlin 5",
            otherUserName = "James Nkomo",
            lastMessage = "Is the bike still available?",
            lastMessageTime = System.currentTimeMillis() - 3600000,
            messages = listOf(
                ChatMessage("m1", "seller1", "James Nkomo", "Hi! Is the bike still available?", System.currentTimeMillis() - 7200000, false),
                ChatMessage("m2", "me", "Me", "Yes it is! Come check it out anytime.", System.currentTimeMillis() - 3600000, true),
                ChatMessage("m3", "seller1", "James Nkomo", "Great! Can we meet tomorrow at 2pm?", System.currentTimeMillis() - 1800000, false)
            )
        ),
        ChatThread(
            id = "thread_2",
            productId = "3",
            productTitle = "MacBook Air M1",
            otherUserName = "Sophie Nguyen",
            lastMessage = "Can you do $600?",
            lastMessageTime = System.currentTimeMillis() - 86400000,
            messages = listOf(
                ChatMessage("m4", "seller2", "Sophie Nguyen", "Hello, I'm interested in the MacBook.", System.currentTimeMillis() - 90000000, false),
                ChatMessage("m5", "me", "Me", "Great! It's in excellent condition.", System.currentTimeMillis() - 88000000, true),
                ChatMessage("m6", "seller2", "Sophie Nguyen", "Can you do $600?", System.currentTimeMillis() - 86400000, false)
            )
        )
    )

    private val _chatThreads = MutableStateFlow(mockChatThreads.toList())
    val chatThreads: StateFlow<List<ChatThread>> = _chatThreads.asStateFlow()

    val currentUser = User(
        id = "me",
        name = "Wamba Kamolack Eddy Jefferson",
        email = "eddy.jefferson@university.edu",
        phone = "+237 699 000 001",
        university = "University of Yaoundé I",
        itemsListed = mockProducts.size
    )

    fun getProductById(id: String): Product? = _products.value.find { it.id == id }

    fun addProduct(product: Product) {
        val updatedList = _products.value.toMutableList().apply { add(0, product) }
        _products.value = updatedList
    }

    fun getChatThreadById(id: String): ChatThread? = _chatThreads.value.find { it.id == id }

    fun startChatWithSeller(product: Product): String {
        val existingThread = _chatThreads.value.find { it.productId == product.id }
        if (existingThread != null) return existingThread.id

        val newThreadId = "thread_${System.currentTimeMillis()}"
        val newThread = ChatThread(
            id = newThreadId,
            productId = product.id,
            productTitle = product.title,
            otherUserName = product.sellerName,
            lastMessage = "Hi, I'm interested in your listing!",
            lastMessageTime = System.currentTimeMillis(),
            messages = listOf(
                ChatMessage(
                    id = "msg_${System.currentTimeMillis()}",
                    senderId = "me",
                    senderName = "Me",
                    content = "Hi! I'm interested in \"${product.title}\". Is it still available?",
                    timestamp = System.currentTimeMillis(),
                    isFromMe = true
                )
            )
        )
        val updatedList = _chatThreads.value.toMutableList().apply { add(0, newThread) }
        _chatThreads.value = updatedList
        return newThreadId
    }

    fun sendMessage(threadId: String, content: String) {
        val updatedThreads = _chatThreads.value.map { thread ->
            if (thread.id == threadId) {
                val newMessage = ChatMessage(
                    id = "msg_${System.currentTimeMillis()}",
                    senderId = "me",
                    senderName = "Me",
                    content = content,
                    timestamp = System.currentTimeMillis(),
                    isFromMe = true
                )
                val mockReply = ChatMessage(
                    id = "msg_reply_${System.currentTimeMillis()}",
                    senderId = thread.id,
                    senderName = thread.otherUserName,
                    content = getMockReply(),
                    timestamp = System.currentTimeMillis() + 1000,
                    isFromMe = false
                )
                thread.copy(
                    messages = thread.messages + newMessage + mockReply,
                    lastMessage = mockReply.content,
                    lastMessageTime = mockReply.timestamp
                )
            } else thread
        }
        _chatThreads.value = updatedThreads
    }

    private fun getMockReply(): String {
        val replies = listOf(
            "Thanks for your message! Yes, it's still available.",
            "Sure, we can arrange a meeting on campus.",
            "The price is firm, but I can include some extras.",
            "Feel free to come and inspect it before buying.",
            "Let me know when you're free to meet!",
            "Great! I'll be at the library all afternoon."
        )
        return replies.random()
    }
}
