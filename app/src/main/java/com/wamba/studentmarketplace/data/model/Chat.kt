package com.wamba.studentmarketplace.data.model

data class ChatMessage(
    val id: String,
    val senderId: String,
    val senderName: String,
    val content: String,
    val timestamp: Long,
    val isFromMe: Boolean
)

data class ChatThread(
    val id: String,
    val productId: String,
    val productTitle: String,
    val otherUserName: String,
    val lastMessage: String,
    val lastMessageTime: Long,
    val messages: List<ChatMessage> = emptyList()
)
