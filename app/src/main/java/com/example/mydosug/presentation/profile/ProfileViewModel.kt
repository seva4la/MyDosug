package com.example.mydosug.presentation.profile

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydosug.domain.useCase.authenticationUseCases.GetTokenUseCase
import com.example.mydosug.domain.useCase.profileUseCases.GetUserUseCase
import com.example.mydosug.domain.useCase.profileUseCases.PatchUserUseCase
import com.example.mydosug.presentation.authentication.AuthScreenState
import com.example.mydosug.presentation.register.RegisterScreenState
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody

class ProfileViewModel(
    private val getUserUseCase: GetUserUseCase,
    private val getTokenUseCase: GetTokenUseCase,
    private val patchUserUseCase: PatchUserUseCase
): ViewModel() {

    private val _profileScreenState: MutableStateFlow<ProfileScreenState> =
        MutableStateFlow(ProfileScreenState.ProfileContent())

    val profileScreenState: StateFlow<ProfileScreenState> = _profileScreenState

    private val _profileStatus: MutableStateFlow<ProfileState> =
        MutableStateFlow(ProfileState.Initial)

    val profileStatus: StateFlow<ProfileState> = _profileStatus

    val coroutineExceptionHandler = CoroutineExceptionHandler{context, throwable ->
        Log.e("Error", throwable.toString())
    }
    fun getUser(){
        viewModelScope.launch(coroutineExceptionHandler){

            Log.d("fromGetUser", getTokenUseCase())
            val currentState = _profileScreenState.value as? ProfileScreenState.ProfileContent ?: return@launch

            _profileScreenState.value = currentState.copy(user =
                getUserUseCase("Bearer ${getTokenUseCase()}")
            )

        }
    }

    fun changeStatus(){
        if (_profileStatus.value == ProfileState.Initial)
            _profileStatus.value = ProfileState.Success
        else
            _profileStatus.value = ProfileState.Initial
    }

    fun firstNameChange(firstName: String){
        val currentState  = _profileScreenState.value as? ProfileScreenState.ProfileContent ?: return

        currentState.user.let { user ->
            _profileScreenState.value = currentState.copy(
                user = user.copy(firstName = firstName)
            )
        }
    }


    fun cityChange(city: String){
        val currentState  = _profileScreenState.value as? ProfileScreenState.ProfileContent ?: return

        currentState.user.let { user ->
            _profileScreenState.value = currentState.copy(
                user = user.copy(city = city)
            )
        }
    }


    fun birthDateChange(date: String){
        val currentState  = _profileScreenState.value as? ProfileScreenState.ProfileContent ?: return

        currentState.user.let { user ->
            _profileScreenState.value = currentState.copy(
                user = user.copy(birthDate = date)
            )
        }
    }

    fun genderChange(gender: String){
        val currentState  = _profileScreenState.value as? ProfileScreenState.ProfileContent ?: return

        currentState.user.let { user ->
            _profileScreenState.value = currentState.copy(
                user = user.copy(gender = gender)
            )
        }
    }


    fun patchUser(){
        viewModelScope.launch(coroutineExceptionHandler) {

            val parts = mutableListOf<MultipartBody.Part>()

            val currentState  = _profileScreenState.value as? ProfileScreenState.ProfileContent ?: return@launch

            val user = currentState.user

            user.firstName?.let {
                if (it.isNotBlank()) {
                    parts.add(MultipartBody.Part.createFormData("first_name", it))
                }
            }

            user.gender?.let {
                if (it.isNotBlank()) {
                    parts.add(MultipartBody.Part.createFormData("gender", it))
                }
            }

            user.city?.let {
                if (it.isNotBlank()) {
                    parts.add(MultipartBody.Part.createFormData("city", it))
                }
            }

            user.birthDate?.let {
                if (it.isNotBlank()) {
                    parts.add(MultipartBody.Part.createFormData("birth_date", it))
                }
            }

            val token = "Bearer ${getTokenUseCase()}"

            patchUserUseCase(token, parts)

            changeStatus()
1

        }
    }
}