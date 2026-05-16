package com.AMAN.grameenlight.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.AMAN.grameenlight.model.Complaint

@Dao
interface ComplaintDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertComplaint(complaint: Complaint)

    @Query("SELECT * FROM complaints ORDER BY timestamp DESC")
    fun getAllComplaints(): LiveData<List<Complaint>>

    @Query("SELECT * FROM complaints WHERE poleId = :poleId")
    fun getComplaintsByPole(poleId: String): LiveData<List<Complaint>>

    @Update
    suspend fun updateComplaint(complaint: Complaint)

    @Query("DELETE FROM complaints")
    suspend fun deleteAllComplaints()
}