package com.example.nammapustaka.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.nammapustaka.database.AppDatabase
import com.example.nammapustaka.model.User
import com.example.nammapustaka.repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: UserRepository
    val allUsers: LiveData<List<User>>

    init {

        val userDao = AppDatabase.getDatabase(application).userDao()

        repository = UserRepository(userDao)

        allUsers = repository.getAllUsers()
    }

    // INSERT USER
    fun insertUser(user: User) {

        viewModelScope.launch {
            repository.insertUser(user)
        }
    }

    // LOGIN USER
    suspend fun loginUser(
        username: String,
        password: String
    ): User? {

        return repository.loginUser(username, password)
    }

    // DELETE USER
    fun deleteUser(user: User) {

        viewModelScope.launch {
            repository.deleteUser(user)
        }
    }

    // UPDATE USER
    fun updateUser(user: User) {

        viewModelScope.launch {
            repository.updateUser(user)
        }
    }
}