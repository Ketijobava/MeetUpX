package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "joined_events")
data class JoinedEventEntity(
    @PrimaryKey val id: String, // composite or simple e.g. "userId_eventId"
    val userId: String,
    val eventId: String,
    val qrCodeReference: String, // String UUID for the QR Ticket
    val timestamp: Long = System.currentTimeMillis()
)
