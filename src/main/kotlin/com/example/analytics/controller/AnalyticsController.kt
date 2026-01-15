package com.example.analytics.controller

import com.example.analytics.dto.PostDto
import com.example.analytics.dto.TopicDto
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/analytics")
class AnalyticsController(
    private val topicRepository: com.example.analytics.repository.TopicRepository,
    private val postRepository: com.example.analytics.repository.PostRepository
) {
    @GetMapping("/trending/global")
    fun trendingGlobal(): List<TopicDto> =
        topicRepository.findTop10ByOrderByPostCountDesc()
            .map { TopicDto.fromEntity(it) }

    @GetMapping("/topic/{id}/posts")
    fun postsForTopic(@PathVariable id: Long): List<PostDto> =
        postRepository.findByTopicId(id)
            .map { PostDto.fromEntity(it) }
}