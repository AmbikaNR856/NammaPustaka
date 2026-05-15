package com.example.nammapustaka.repository

import androidx.lifecycle.LiveData
import com.example.nammapustaka.database.UserDao
import com.example.nammapustaka.model.User

class UserRepository(private val userDao: UserDao) {

    // INSERT USER
    suspend fun insertUser(user: User) {
        userDao.insertUser(user)
    }

    // LOGIN USER
    suspend fun loginUser(username: String, password: String): User? {
        return userDao.loginUser(username, password)
    }

    // GET ALL USERS
    fun getAllUsers(): LiveData<List<User>> {
        return userDao.getAllUsers()
    }

    // DELETE USER
    suspend fun deleteUser(user: User) {
        userDao.deleteUser(user)
    }

    // UPDATE USER
    suspend fun updateUser(user: User) {
        userDao.updateUser(user)
    }
}