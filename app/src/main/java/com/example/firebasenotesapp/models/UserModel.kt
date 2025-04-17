package com.example.firebasenotesapp.models

/***
 * Project: FirebaseNotes app
 * Package: com.example.firebasenotesapp.models
 * Created by Kevin Daniel Flores Nataren
 * File created at 04/abril/2025 at 09:50
 * All rights reserved 2025.
 **/
data class UserModel(
    val userId: String,
    val email: String,
    val username: String
){
    fun toMap(): MutableMap<String, Any>{
        return mutableMapOf(
            "userId" to this.userId,
            "email" to this.userId,
            "username" to this.username
        )
    }
}
