package com.example.medicapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.medicapp.MedicAppApplication
import com.example.medicapp.domain.model.Medication
import com.example.medicapp.domain.repository.IMedicationRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MedicationViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository: IMedicationRepository =
        (application as MedicAppApplication).medicationRepository

    suspend fun getMedications(): List<Medication> {
        return repository.getMedications().first()
    }

    suspend fun getMedicationById(id: String): Medication? {
        return repository.getById(id)
    }

    fun saveMedication(
        medication: Medication,
        onComplete: (() -> Unit)? = null
    ) {
        viewModelScope.launch {
            repository.addMedication(medication)
            onComplete?.invoke()
        }
    }

    fun updateMedication(
        medication: Medication,
        onComplete: (() -> Unit)? = null
    ) {
        viewModelScope.launch {
            repository.updateMedication(medication)
            onComplete?.invoke()
        }
    }

    fun removeMedication(
        id: String,
        onComplete: (() -> Unit)? = null
    ) {
        viewModelScope.launch {
            repository.deleteMedication(id)
            onComplete?.invoke()
        }
    }

    class Factory(
        private val application: Application
    ) : ViewModelProvider.Factory {

        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(
            modelClass: Class<T>
        ): T {
            if (modelClass.isAssignableFrom(
                    MedicationViewModel::class.java
                )
            ) {
                return MedicationViewModel(application) as T
            }

            throw IllegalArgumentException(
                "Unknown ViewModel class"
            )
        }
    }
}
