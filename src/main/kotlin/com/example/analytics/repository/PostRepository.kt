package com.example.analytics.repository

import com.example.analytics.entity.PostEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PostRepository : JpaRepository<PostEntity, Long> {
    fun findByTopicId(topicId: Long): List<PostEntity>
}