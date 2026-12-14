package com.example.medicapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

@Dao
interface IntakeDao {

    @Query("SELECT * FROM intakes ORDER BY date DESC, time DESC")
    fun getAllIntakes(): Flow<List<IntakeEntity>>

    @Query("SELECT * FROM intakes WHERE date = :date ORDER BY time DESC")
    fun getIntakesByDate(date: LocalDate): Flow<List<IntakeEntity>>

    @Query("SELECT * FROM intakes WHERE id = :id")
    suspend fun getIntakeById(id: String): IntakeEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIntake(intake: IntakeEntity)

    @Update
    suspend fun updateIntake(intake: IntakeEntity)

    @Delete
    suspend fun deleteIntake(intake: IntakeEntity)
}
