package com.AMAN.grameenlight.firebase

import com.AMAN.grameenlight.model.Complaint
import com.AMAN.grameenlight.model.Pole
import com.AMAN.grameenlight.utils.Constants
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

object FirebaseHelper {

    private val database = FirebaseDatabase.getInstance(Constants.FIREBASE_DB_URL)
    private val polesRef = database.getReference(Constants.POLES_REF)
    private val complaintsRef = database.getReference(Constants.COMPLAINTS_REF)

    // Add or update a pole
    fun updatePoleStatus(pole: Pole) {
        polesRef.child(pole.id).setValue(pole)
    }

    // Listen to all poles in real time
    fun listenToPoles(onUpdate: (List<Pole>) -> Unit) {
        polesRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val poles = mutableListOf<Pole>()
                for (child in snapshot.children) {
                    child.getValue(Pole::class.java)?.let { poles.add(it) }
                }
                onUpdate(poles)
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    // Submit a complaint
    fun submitComplaint(complaint: Complaint) {
        complaintsRef.child(complaint.complaintId).setValue(complaint)
    }

    // Listen to all complaints
    fun listenToComplaints(onUpdate: (List<Complaint>) -> Unit) {
        complaintsRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val complaints = mutableListOf<Complaint>()
                for (child in snapshot.children) {
                    child.getValue(Complaint::class.java)?.let { complaints.add(it) }
                }
                onUpdate(complaints)
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    // Update complaint repair status
    fun updateRepairStatus(complaintId: String, repairStatus: String) {
        complaintsRef.child(complaintId).child("repairStatus").setValue(repairStatus)
    }
}