package com.example.medicapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "intakes")
data class IntakeEntity(
    @PrimaryKey
    val id: String,
    val medicationId: String,
    val medicationName: String,
    val date: LocalDate,
    val time: String,
    val status: String
)
