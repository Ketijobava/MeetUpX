package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class EventEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val category: String,
    val date: String,
    val time: String,
    val location: String,
    val imageName: String, // references img_event_music, img_event_food, img_event_sport, or default
    val creatorId: String,
    val isCustom: Boolean = false
)
