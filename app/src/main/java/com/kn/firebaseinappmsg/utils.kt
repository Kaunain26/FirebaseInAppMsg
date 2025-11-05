package com.kn.firebaseinappmsg

import com.google.firebase.installations.FirebaseInstallations
import kotlinx.coroutines.tasks.await

suspend fun getFirebaseInstallationId(): String {
    return try {
        FirebaseInstallations.getInstance().id.await()
    } catch (e: Exception) {
        e.printStackTrace()
        "error:${e.message}"
    }
}