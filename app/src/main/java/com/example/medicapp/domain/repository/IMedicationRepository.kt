package com.example.medicapp.domain.repository

import com.example.medicapp.domain.model.Medication
import kotlinx.coroutines.flow.Flow

interface IMedicationRepository {

    fun getMedications(): Flow<List<Medication>>

    suspend fun getById(id: String): Medication?

    suspend fun addMedication(medication: Medication)

    suspend fun updateMedication(medication: Medication)

    suspend fun deleteMedication(id: String)
}
