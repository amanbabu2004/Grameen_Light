package com.AMAN.grameenlight.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.AMAN.grameenlight.model.Pole

@Dao
interface PoleDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPole(pole: Pole)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllPoles(poles: List<Pole>)

    @Query("SELECT * FROM poles")
    fun getAllPoles(): LiveData<List<Pole>>

    @Query("SELECT * FROM poles WHERE id = :poleId")
    suspend fun getPoleById(poleId: String): Pole?

    @Update
    suspend fun updatePole(pole: Pole)

    @Query("DELETE FROM poles")
    suspend fun deleteAllPoles()
}