package com.example.mydosug.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydosug.data.model.TokenModel
import com.example.mydosug.data.model.UserResponseModel
import com.example.mydosug.data.repository.UserRepositoryImpl
import com.example.mydosug.domain.entity.UserUI
import kotlinx.coroutines.launch

class UserViewModel: ViewModel() {

    private val repository = UserRepositoryImpl()

    private val _user = MutableLiveData<UserUI>()

    val user: LiveData<UserUI> = _user

    private val _token = MutableLiveData<TokenModel>()

    val token: LiveData<TokenModel> = _token

    private val _userName = MutableLiveData<UserResponseModel>()

    val username: LiveData<UserResponseModel> = _userName


    fun loadUser(){

        viewModelScope.launch {
            val result = repository.getUser()

            _user.value = result
        }

    }

    fun loadToken(username: String, password: String){

        viewModelScope.launch {
            val result = repository.getToken(username, password)

            _token.value = result
        }
    }

    fun createUser(username: String, password: String){

        viewModelScope.launch {
            val result = repository.createUser(username, password)

            _userName.value = result
        }
    }
}