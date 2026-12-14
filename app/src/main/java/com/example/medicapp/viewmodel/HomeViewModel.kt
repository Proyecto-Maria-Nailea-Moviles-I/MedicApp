package com.example.medicapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.medicapp.domain.model.Medication
import com.example.medicapp.domain.model.MedicationStatus
import com.example.medicapp.domain.repository.IMedicationRepository
import kotlinx.coroutines.flow.first

class HomeViewModel(
    private val repository: IMedicationRepository
) : ViewModel() {

    suspend fun getActiveMedications(): List<Medication> {
        return repository.getMedications().first().filter {
            it.status == MedicationStatus.ACTIVE
        }
    }

    suspend fun getMedicationCount(): Int {
        return repository.getMedications().first().size
    }
}
