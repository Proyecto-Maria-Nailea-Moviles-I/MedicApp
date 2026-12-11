package com.example.medicapp.data.local

import com.example.medicapp.domain.model.Medication
import com.example.medicapp.domain.repository.IMedicationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MedicationRoomRepository(
    private val medicationDao: MedicationDao
) : IMedicationRepository {

    override fun getMedications(): Flow<List<Medication>> {
        return medicationDao.observeMedications().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getById(id: String): Medication? {
        return medicationDao.getMedicationById(id.trim())?.toDomain()
    }

    override suspend fun addMedication(medication: Medication) {
        medicationDao.insertMedication(medication.toEntity())
    }

    override suspend fun updateMedication(medication: Medication) {
        medicationDao.updateMedication(medication.toEntity())
    }

    override suspend fun deleteMedication(id: String) {
        medicationDao.deleteMedicationById(id.trim())
    }
}
