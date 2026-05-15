package com.example.nammapustaka.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.nammapustaka.database.AppDatabase
import com.example.nammapustaka.model.Reservation
import com.example.nammapustaka.repository.ReservationRepository
import kotlinx.coroutines.launch

class ReservationViewModel(application: Application)
    : AndroidViewModel(application) {

    private val repository: ReservationRepository

    val allReservations: LiveData<List<Reservation>>

    init {

        val reservationDao = AppDatabase
            .getDatabase(application)
            .reservationDao()

        repository = ReservationRepository(reservationDao)

        allReservations = repository.getAllReservations()
    }

    fun insertReservation(reservation: Reservation) {

        viewModelScope.launch {

            repository.insertReservation(reservation)
        }
    }
}