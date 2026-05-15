package com.example.nammapustaka.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.nammapustaka.model.Reservation

@Dao
interface ReservationDao {

    @Insert
    suspend fun insertReservation(reservation: Reservation)

    @Query("SELECT * FROM reservations")
    fun getAllReservations(): LiveData<List<Reservation>>
}