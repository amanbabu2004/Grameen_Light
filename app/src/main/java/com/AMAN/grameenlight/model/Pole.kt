package com.AMAN.grameenlight.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "poles")
data class Pole(
    @PrimaryKey
    val id: String = "",
    val name: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val status: String = "Working",
    val lastUpdated: Long = System.currentTimeMillis()
)