package com.example.rippleeffect

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

// wraps Firebase Auth so screens never talk to Firebase directly
object AuthRepository {
    private val auth: FirebaseAuth get() = FirebaseAuth.getInstance()

    // null when nobody is signed in
    val currentUser: FirebaseUser? get() = auth.currentUser

    suspend fun signUp(email: String, password: String): Result<FirebaseUser> = runCatching {
        auth.createUserWithEmailAndPassword(email, password).await().user
            ?: error("No user returned")
    }

    suspend fun signIn(email: String, password: String): Result<FirebaseUser> = runCatching {
        auth.signInWithEmailAndPassword(email, password).await().user
            ?: error("No user returned")
    }

    fun signOut() = auth.signOut()
}