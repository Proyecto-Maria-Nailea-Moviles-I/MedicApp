package com.example.medicapp.data.local

import com.example.medicapp.domain.model.Medication
import com.example.medicapp.domain.repository.IMedicationRepository
import kotlinx.coroutines.runBlocking

class MedicationRoomRepository(private val medicationDao: MedicationDao) : IMedicationRepository {

    override fun getMedications(): List<Medication> = runBlocking {
        medicationDao.getAllMedications().map { it.toDomain() }
    }

    override fun getById(id: String): Medication? = runBlocking {
        medicationDao.getMedicationById(id.trim())?.toDomain()
    }

    override fun addMedication(medication: Medication) {
        runBlocking { medicationDao.insertMedication(medication.toEntity()) }
    }

    override fun updateMedication(medication: Medication) {
        runBlocking { medicationDao.updateMedication(medication.toEntity()) }
    }

    override fun deleteMedication(id: String) {
        runBlocking { medicationDao.deleteMedicationById(id.trim()) }
    }
}
