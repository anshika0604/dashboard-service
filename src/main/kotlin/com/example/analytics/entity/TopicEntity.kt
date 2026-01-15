package com.example.analytics.entity

import jakarta.persistence.*

@Entity
@Table(name = "topics")
data class TopicEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val name: String,
    val hashtag: String,
    val postCount: Int
)