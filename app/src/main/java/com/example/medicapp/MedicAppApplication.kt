package com.example.medicapp

import android.app.Application
import com.example.medicapp.data.local.AppDatabase
import com.example.medicapp.data.local.MedicationRoomRepository
import com.example.medicapp.domain.repository.IMedicationRepository

class MedicAppApplication : Application() {

    val database by lazy { AppDatabase.getDatabase(this) }
    val medicationRepository: IMedicationRepository by lazy {
        MedicationRoomRepository(database.medicationDao())
    }
}
