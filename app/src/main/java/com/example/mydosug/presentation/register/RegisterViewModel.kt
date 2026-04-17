package com.example.mydosug.presentation.register

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydosug.domain.entity.TokenResponseUI
import com.example.mydosug.domain.useCase.authenticationUseCases.GetTokenUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.GetUserByTokenUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.PostUserAuthUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.RegisterUserUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.SaveTokenUseCase
import com.example.mydosug.presentation.authentication.AuthState
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val registerUserUseCase: RegisterUserUseCase,
    private val postUserAuthUseCase: PostUserAuthUseCase,
    private val saveTokenUseCase: SaveTokenUseCase,
    private val getUserByTokenUseCase: GetUserByTokenUseCase,
    private val getTokenUseCase: GetTokenUseCase
): ViewModel() {

    private val _registerStatus: MutableStateFlow<RegisterState> = MutableStateFlow(RegisterState.Initial)

    val registerStatus: StateFlow<RegisterState> = _registerStatus

    private val _registerScreenState: MutableStateFlow<RegisterScreenState> = MutableStateFlow(
        RegisterScreenState.RegisterContent())

    val registerScreenState: StateFlow<RegisterScreenState> = _registerScreenState

    val coroutineExceptionHandler = CoroutineExceptionHandler{context, throwable ->
        Log.e("Error", throwable.toString())
    }

    fun loginChange(login: String){
        val currentState  = _registerScreenState.value as? RegisterScreenState.RegisterContent ?: return

        _registerScreenState.value = currentState.copy(login = login)
    }

    fun passwordChange(password: String){
        val currentState  = _registerScreenState.value as? RegisterScreenState.RegisterContent ?: return

        _registerScreenState.value = currentState.copy(password = password)
    }

    fun authByToken(){
        viewModelScope.launch(coroutineExceptionHandler) {

            val token = getTokenUseCase()

            if (token!=""){
                val userId = getUserByTokenUseCase("Bearer ${token}")
                Log.d("TEST", "${userId}")
                Log.d("TEST", "${token}")
                _registerStatus.value = RegisterState.Success
            }
        }
    }

    fun authUser(username: String, password: String){
        viewModelScope.launch(coroutineExceptionHandler){


            val tokenResponse: TokenResponseUI= postUserAuthUseCase(username, password)
            Log.d("TEST", "${tokenResponse.access}")

            saveTokenUseCase(tokenResponse.access)

            authByToken()
        }
    }

    fun createUser(login: String, password: String){
        viewModelScope.launch(coroutineExceptionHandler) {

            val userName = registerUserUseCase(login, password)

            Log.d("TEST", "${userName}")

            authUser(login, password)

        }
    }

}