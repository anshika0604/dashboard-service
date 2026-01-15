package com.example.analytics.entity

import jakarta.persistence.*

@Entity
@Table(name = "posts")
data class PostEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val content: String,
    val topicId: Long
)