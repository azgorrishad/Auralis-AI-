package com.auralis.domain.model

data class QueueItem(
    val id: Long,
    val song: Song,
    val position: Int
)
