package com.example.nammapustaka.repository

import androidx.lifecycle.LiveData
import com.example.nammapustaka.database.ReservationDao
import com.example.nammapustaka.model.Reservation

class ReservationRepository(
    private val reservationDao: ReservationDao
) {

    fun getAllReservations(): LiveData<List<Reservation>> {
        return reservationDao.getAllReservations()
    }

    suspend fun insertReservation(
        reservation: Reservation
    ) {
        reservationDao.insertReservation(reservation)
    }
}