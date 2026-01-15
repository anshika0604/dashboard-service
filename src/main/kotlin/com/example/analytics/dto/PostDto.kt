package com.example.analytics.dto

data class PostDto(
    val id: Long,
    val content: String
) {
    companion object {
        fun fromEntity(entity: com.example.analytics.entity.PostEntity) = PostDto(
            id = entity.id,
            content = entity.content
        )
    }
}