package com.example.medicapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicationDao {

    @Query("SELECT * FROM medications")
    fun observeMedications(): Flow<List<MedicationEntity>>

    @Query("SELECT * FROM medications")
    suspend fun getAllMedications(): List<MedicationEntity>

    @Query("SELECT * FROM medications WHERE id = :idMedication")
    suspend fun getMedicationById(
        idMedication: String
    ): MedicationEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedication(
        medication: MedicationEntity
    )

    @Update
    suspend fun updateMedication(
        medication: MedicationEntity
    )

    @Query("DELETE FROM medications WHERE id = :idMedication")
    suspend fun deleteMedicationById(
        idMedication: String
    )
}
