package com.example.mydosug.presentation.authentication

sealed interface AuthScreenState{
    data class AuthContent(
        val login: String = "",
        val password: String = "",
        val loading: Boolean = false,
        val error: String? = null,
    ): AuthScreenState

}


sealed interface AuthState{
    data object Success: AuthState
    data object Initial: AuthState

}