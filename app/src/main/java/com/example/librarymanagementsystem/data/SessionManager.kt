package com.example.librarymanagementsystem.data

import android.content.Context

class SessionManager(context: Context) {

    private val preferences = context.getSharedPreferences(
        "LibrarySession",
        Context.MODE_PRIVATE
    )

    fun saveUser(id: Int, name: String, email: String, role: String) {

        preferences.edit()
            .putInt("user_id", id)
            .putString("full_name", name)
            .putString("email", email)
            .putString("role", role)
            .putBoolean("is_logged_in", true)
            .apply()
    }

    fun isLoggedIn(): Boolean {
        return preferences.getBoolean("is_logged_in", false)
    }

    fun getUserRole(): String? {
        return preferences.getString("role", null)
    }

    fun getUserName(): String? {
        return preferences.getString("full_name", null)
    }

    fun logout() {
        preferences.edit().clear().apply()
    }
}
