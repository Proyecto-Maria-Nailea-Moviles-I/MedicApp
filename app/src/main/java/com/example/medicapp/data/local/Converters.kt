package com.example.medicapp.data.local

import androidx.room.TypeConverter
import com.example.medicapp.domain.model.MedicationFrequency
import com.example.medicapp.domain.model.MedicationStatus
import java.time.LocalDate

class Converters {
    @TypeConverter
    fun fromLocalDate(value: LocalDate?): String? {
        return value?.toString()
    }

    @TypeConverter
    fun toLocalDate(value: String?): LocalDate? {
        return value?.let { LocalDate.parse(it) }
    }

    @TypeConverter
    fun fromMedicationFrequency(value: MedicationFrequency?): String? {
        return value?.name
    }

    @TypeConverter
    fun toMedicationFrequency(value: String?): MedicationFrequency? {
        return value?.let { MedicationFrequency.valueOf(it) }
    }

    @TypeConverter
    fun fromMedicationStatus(value: MedicationStatus?): String? {
        return value?.name
    }

    @TypeConverter
    fun toMedicationStatus(value: String?): MedicationStatus? {
        return value?.let { MedicationStatus.valueOf(it) }
    }

    @TypeConverter
    fun fromSchedules(value: List<String>?): String? {
        return value?.joinToString(",")
    }

    @TypeConverter
    fun toSchedules(value: String?): List<String>? {
        return value?.split(",")?.map { it.trim() }?.filter { it.isNotEmpty() }
    }
}
