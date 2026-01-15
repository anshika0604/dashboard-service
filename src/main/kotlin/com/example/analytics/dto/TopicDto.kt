package com.example.analytics.dto

data class TopicDto(
    val id: Long,
    val name: String,
    val hashtag: String,
    val postCount: Int
) {
    companion object {
        fun fromEntity(entity: com.example.analytics.entity.TopicEntity) = TopicDto(
            id = entity.id,
            name = entity.name,
            hashtag = entity.hashtag,
            postCount = entity.postCount
        )
    }
}