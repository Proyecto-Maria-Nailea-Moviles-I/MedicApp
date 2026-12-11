package com.example.medicapp

import android.app.Application
import com.example.medicapp.data.local.AppDatabase
import com.example.medicapp.data.local.IntakeRoomRepository
import com.example.medicapp.data.local.MedicationRoomRepository
import com.example.medicapp.domain.repository.IMedicationRepository

class MedicAppApplication : Application() {

    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }

    val medicationRepository: IMedicationRepository by lazy {
        MedicationRoomRepository(database.medicationDao())
    }

    val intakeRepository: IntakeRoomRepository by lazy {
        IntakeRoomRepository(database.intakeDao())
    }
}
