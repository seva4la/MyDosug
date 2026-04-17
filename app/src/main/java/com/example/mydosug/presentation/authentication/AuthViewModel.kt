package com.example.mydosug.presentation.authentication

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydosug.data.model.TokenRequestModel
import com.example.mydosug.data.model.TokenResponseModel
import com.example.mydosug.data.model.UserCheckAutorization
import com.example.mydosug.domain.entity.TokenResponseUI
import com.example.mydosug.domain.useCase.authenticationUseCases.GetTokenUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.GetUserByTokenUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.PostUserAuthUseCase
import com.example.mydosug.domain.useCase.authenticationUseCases.SaveTokenUseCase
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val getTokenUseCase: GetTokenUseCase,
    private val getUserByTokenUseCase: GetUserByTokenUseCase,
    private val postUserAuthUseCase: PostUserAuthUseCase,
    private val saveTokenUseCase: SaveTokenUseCase
): ViewModel(){

    private val _authScreenState: MutableStateFlow<AuthScreenState> = MutableStateFlow(AuthScreenState.AuthContent())

    val authScreenState: StateFlow<AuthScreenState> = _authScreenState

    private val _authStatus: MutableStateFlow<AuthState> = MutableStateFlow(AuthState.Initial)

    val authStatus: StateFlow<AuthState> = _authStatus


    val coroutineExceptionHandler = CoroutineExceptionHandler{context, throwable ->
        Log.e("Error", throwable.toString())
    }

    fun authByToken(){
        viewModelScope.launch(coroutineExceptionHandler) {

            val token = getTokenUseCase()

            if (token!=""){
                val userId = getUserByTokenUseCase("Bearer ${token}")
                Log.d("TEST", "${userId}")
                Log.d("TEST", "${token}")
                _authStatus.value = AuthState.Success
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


    fun loginChange(login: String){

        val currentState = _authScreenState.value as? AuthScreenState.AuthContent ?: return


        _authScreenState.value = currentState.copy(login = login)

    }

    fun passwordChange(password: String){

        val currentState = _authScreenState.value as? AuthScreenState.AuthContent ?: return

        _authScreenState.value = currentState.copy(password = password)

    }

}