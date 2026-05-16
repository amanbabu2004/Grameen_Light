package com.AMAN.grameenlight.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.AMAN.grameenlight.database.AppDatabase
import com.AMAN.grameenlight.firebase.FirebaseHelper
import com.AMAN.grameenlight.model.Complaint
import com.AMAN.grameenlight.model.Pole
import com.AMAN.grameenlight.utils.Constants
import kotlinx.coroutines.launch
import java.util.UUID

class PoleViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val poleDao = db.poleDao()
    private val complaintDao = db.complaintDao()

    val allPoles: LiveData<List<Pole>> = poleDao.getAllPoles()
    val allComplaints: LiveData<List<Complaint>> = complaintDao.getAllComplaints()

    private val _selectedPole = MutableLiveData<Pole?>()
    val selectedPole: LiveData<Pole?> = _selectedPole

    init {
        loadSamplePoles()
        syncFromFirebase()
    }

    fun selectPole(pole: Pole) {
        _selectedPole.value = pole
    }

    fun reportPoleStatus(pole: Pole, newStatus: String) {
        viewModelScope.launch {
            val updatedPole = pole.copy(
                status = newStatus,
                lastUpdated = System.currentTimeMillis()
            )
            poleDao.insertPole(updatedPole)
            FirebaseHelper.updatePoleStatus(updatedPole)

            // Create complaint
            val complaint = Complaint(
                complaintId = "CMP-" + UUID.randomUUID().toString().take(8).uppercase(),
                poleId = pole.id,
                poleName = pole.name,
                status = newStatus,
                reportedStatus = newStatus,
                timestamp = System.currentTimeMillis(),
                repairStatus = Constants.COMPLAINT_REPORTED
            )
            complaintDao.insertComplaint(complaint)
            FirebaseHelper.submitComplaint(complaint)
        }
    }

    private fun syncFromFirebase() {
        FirebaseHelper.listenToPoles { poles ->
            viewModelScope.launch {
                poles.forEach { poleDao.insertPole(it) }
            }
        }
        FirebaseHelper.listenToComplaints { complaints ->
            viewModelScope.launch {
                complaints.forEach { complaintDao.insertComplaint(it) }
            }
        }
    }

    private fun loadSamplePoles() {
        viewModelScope.launch {
            val existing = poleDao.getAllPoles()
            if (existing.value.isNullOrEmpty()) {
                val samplePoles = listOf(
                    Pole("P001", "Pole 1 - Main Road", 12.9716, 77.5946, "Working"),
                    Pole("P002", "Pole 2 - Market", 12.9720, 77.5950, "Fused"),
                    Pole("P003", "Pole 3 - School", 12.9725, 77.5955, "Working"),
                    Pole("P004", "Pole 4 - Temple", 12.9730, 77.5960, "Burning in Day"),
                    Pole("P005", "Pole 5 - Bus Stop", 12.9735, 77.5965, "Working"),
                    Pole("P006", "Pole 6 - Park", 12.9740, 77.5970, "Fused"),
                )
                samplePoles.forEach {
                    poleDao.insertPole(it)
                    FirebaseHelper.updatePoleStatus(it)
                }
            }
        }
    }
}