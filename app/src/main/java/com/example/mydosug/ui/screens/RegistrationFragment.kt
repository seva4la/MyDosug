package com.example.mydosug.ui.screens

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.mydosug.R
import com.example.mydosug.presentation.authentication.AuthScreenState
import com.example.mydosug.presentation.register.RegisterScreenState
import com.example.mydosug.presentation.register.RegisterState
import com.example.mydosug.presentation.register.RegisterViewModel
import com.example.mydosug.ui.theme.MyDosugTheme
import org.koin.androidx.viewmodel.ext.android.viewModel


class RegistrationFragment: Fragment() {

    val registerViewModel: RegisterViewModel by viewModel()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                MyDosugTheme {
                    RegistrationScreen(
                        onAuthorizationClick = {
                            findNavController().navigate(R.id.action_registrationFragment_to_authorizationFragment)
                        },
                        onEnterNameFragment ={
                            findNavController().navigate(R.id.action_registrationFragment_to_enterNameFragment)
                        },
                        registerViewModel
                    )
                }
            }
        }
    }
}



@Composable
fun RegistrationScreen(
    onAuthorizationClick: () -> Unit,
    onEnterNameFragment: () -> Unit,
    registerViewModel: RegisterViewModel
){

    val viewState: State<RegisterScreenState> = registerViewModel.registerScreenState.collectAsState()

    when(registerViewModel.registerStatus.collectAsState().value){

        RegisterState.Success -> onEnterNameFragment()

        RegisterState.Initial -> {
            when (val result = viewState.value){
                is RegisterScreenState.RegisterContent -> {
                    RegInitial(
                        viewState = result,
                        onAuthorizationClick,
                        onLoginChange = {login -> registerViewModel.loginChange(login)},
                        onPasswordChange = {password -> registerViewModel.passwordChange(password)},
                        createUser = {login, password -> registerViewModel.createUser(login, password)}
                    )
                }
            }
        }
    }
}


@Composable
fun RegInitial(
    viewState: RegisterScreenState.RegisterContent,
    onAuthorizationClick: () -> Unit,
    onLoginChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    createUser: (String, String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Text(
                text = "Регистрация",
                fontSize = 25.sp,
                modifier = Modifier.padding(bottom = 10.dp)
            )

            TextField(
                value = viewState.login,
                label = {Text("Логин")},
                onValueChange = {onLoginChange(it)}
            )

            TextField(
                value = viewState.password,
                label = {Text("Пароль")},
                onValueChange = {onPasswordChange(it)}
            )

            Button(
                onClick = {
                    createUser(viewState.login, viewState.password)
                }) {
                Text("Принять")
            }
            Text(
                text = "Авторизация",
                fontSize = 15.sp,
                color = Color.Blue,
                modifier = Modifier.clickable {
                    onAuthorizationClick()
                }// скобочки только для передачи аргумента в лямбда функцию
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun CheckRegistration() {
    MyDosugTheme {
        RegInitial(
            viewState = RegisterScreenState.RegisterContent(),
            onAuthorizationClick = {},
            onLoginChange = {},
            onPasswordChange = {},
            createUser = {string, string1 -> }
        )
    }
}
