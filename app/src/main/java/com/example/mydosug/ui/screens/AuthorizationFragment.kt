package com.example.mydosug.ui.screens

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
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
import com.example.mydosug.presentation.authentication.AuthState
import com.example.mydosug.presentation.authentication.AuthViewModel
import com.example.mydosug.ui.theme.MyDosugTheme
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.getValue


class AuthorizationFragment : Fragment() {

    private val authViewModel: AuthViewModel by viewModel()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ) = ComposeView(requireContext()).apply {
        setContent {
            MyDosugTheme {
                AuthorizationScreen(
                    onRegisterClick = {
                        findNavController().navigate(R.id.action_authorizationFragment_to_registrationFragment)
                    },
                    onProfileClick = {
                        findNavController().navigate(R.id.action_authorizationFragment_to_profileFragment)
                    },
                    authViewModel
                )
            }
        }
    }
}


@Composable
fun AuthorizationScreen(
    onRegisterClick: () -> Unit,
    onProfileClick: () -> Unit,
    authViewModel: AuthViewModel
) {

    LaunchedEffect(key1 = Unit) {
        authViewModel.authByToken()
    }


    val viewState: State<AuthScreenState> = authViewModel.authScreenState.collectAsState()



    when (authViewModel.authStatus.collectAsState().value) {
        AuthState.Success -> onProfileClick()
        AuthState.Initial -> {
            when (val result = viewState.value) {
                is AuthScreenState.AuthContent ->
                    AuthInitial(
                        result,
                        onLoginChange = { login -> authViewModel.loginChange(login) },
                        onPasswordChange = { password -> authViewModel.passwordChange(password) },
                        onRegisterClick,
                        authUser = {username, password -> authViewModel.authUser(username, password)}
                    )
            }
        }
    }
}


@Composable
fun AuthInitial(
    viewState: AuthScreenState.AuthContent,
    onLoginChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRegisterClick: () -> Unit,
    authUser: (String, String) -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                "Авторизация",
                fontSize = 25.sp,
                modifier = Modifier.padding(bottom = 10.dp)
            )

            TextField(
                value = viewState.login,
                label = { Text("Логин") },
                onValueChange = { onLoginChange(it) }
            )

            TextField(
                value = viewState.password,
                label = { Text("Пароль") },
                onValueChange = onPasswordChange
            )

            Button(
                onClick = {
                    authUser(viewState.login, viewState.password)
                }
            ) {
                Text("Принять")
            }

            Text(
                text = "Регистрация",
                fontSize = 15.sp,
                color = Color.Blue,
                modifier = Modifier.clickable {
                    onRegisterClick()
                }// скобочки только для передачи аргумента в лямбла функцию
            )
        }
    }
}


@Preview
@Composable
fun AuthInitialCheck() {
    MyDosugTheme {
        val viewState = AuthScreenState.AuthContent()
        AuthInitial(
            viewState,
            onLoginChange = {},
            onPasswordChange = {},
            onRegisterClick = {},
            authUser = {string, string1 -> }
        )
    }
}

