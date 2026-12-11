package com.example.medicapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.medicapp.domain.model.Medication
import com.example.medicapp.domain.model.MedicationFrequency
import com.example.medicapp.domain.model.MedicationStatus
import java.time.LocalDate

@Entity(tableName = "medications")
data class MedicationEntity(
    @PrimaryKey val id: String,
    val name: String,
    val dosage: String,
    val presentation: String,
    val frequency: MedicationFrequency,
    val schedules: List<String>,
    val quantity: Int,
    val endDate: LocalDate,
    val imageUri: String?,
    val status: MedicationStatus,
    val notes: String
)

fun MedicationEntity.toDomain(): Medication {
    return Medication(
        id = id,
        name = name,
        dosage = dosage,
        presentation = presentation,
        frequency = frequency,
        schedules = schedules,
        quantity = quantity,
        endDate = endDate,
        imageUri = imageUri,
        status = status,
        notes = notes
    )
}

fun Medication.toEntity(): MedicationEntity {
    return MedicationEntity(
        id = id,
        name = name,
        dosage = dosage,
        presentation = presentation,
        frequency = frequency,
        schedules = schedules,
        quantity = quantity,
        endDate = endDate,
        imageUri = imageUri,
        status = status,
        notes = notes
    )
}
