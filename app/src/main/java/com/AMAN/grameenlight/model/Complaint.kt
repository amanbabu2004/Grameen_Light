package com.AMAN.grameenlight.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "complaints")
data class Complaint(
    @PrimaryKey
    val complaintId: String = "",
    val poleId: String = "",
    val poleName: String = "",
    val status: String = "Reported",
    val reportedStatus: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val repairStatus: String = "Reported"
)