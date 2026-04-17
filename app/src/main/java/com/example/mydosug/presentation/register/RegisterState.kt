package com.example.mydosug.presentation.register


sealed interface RegisterScreenState{

    data class RegisterContent(
        val login: String = "",
        val password: String = "",
        val loading: Boolean = false,
        val error: String? = null,
    ): RegisterScreenState

}

sealed interface RegisterState{

    data object Initial: RegisterState

    data object Success: RegisterState
}