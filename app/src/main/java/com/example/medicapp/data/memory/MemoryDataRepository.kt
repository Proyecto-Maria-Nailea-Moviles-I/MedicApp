package com.example.medicapp.data.memory

import com.example.medicapp.domain.model.Medication

class MemoryDataRepository {

    private val medications = mutableListOf<Medication>()

    fun getMedications(): List<Medication> {
        return medications
    }

    fun getById(id: String): Medication? {
        return medications.firstOrNull {
            it.id.trim() == id.trim()
        }
    }

    fun addMedication(medication: Medication) {
        medications.add(medication)
    }

    fun updateMedication(medication: Medication) {
        deleteMedication(medication.id)
        addMedication(medication)
    }

    fun deleteMedication(id: String) {
        medications.removeIf {
            it.id.trim() == id.trim()
        }
    }
}

val sharedMedicationRepository = MemoryDataRepository()
