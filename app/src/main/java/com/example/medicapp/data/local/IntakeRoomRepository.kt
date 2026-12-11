package com.example.medicapp.data.local

import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class IntakeRoomRepository(
    private val intakeDao: IntakeDao
) {

    fun getAllIntakes(): Flow<List<IntakeEntity>> {
        return intakeDao.getAllIntakes()
    }

    fun getIntakesByDate(
        date: LocalDate
    ): Flow<List<IntakeEntity>> {
        return intakeDao.getIntakesByDate(date)
    }

    suspend fun getIntakeById(id: String): IntakeEntity? {
        return intakeDao.getIntakeById(id)
    }

    suspend fun saveIntake(intake: IntakeEntity) {
        intakeDao.insertIntake(intake)
    }

    suspend fun updateIntake(intake: IntakeEntity) {
        intakeDao.updateIntake(intake)
    }

    suspend fun deleteIntake(intake: IntakeEntity) {
        intakeDao.deleteIntake(intake)
    }
}
