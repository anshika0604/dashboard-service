package com.example.analytics.repository

import com.example.analytics.entity.TopicEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TopicRepository : JpaRepository<TopicEntity, Long> {
    fun findTop10ByOrderByPostCountDesc(): List<TopicEntity>
}