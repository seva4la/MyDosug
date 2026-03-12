package com.example.mydosug.ui.screens

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mydosug.presentation.UserViewModel
import com.example.mydosug.ui.theme.MyDosugTheme




class RegistrationFragment: Fragment() {

    val userViewModel: UserViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {

            setContent {
                MyDosugTheme {
                    Registration(
                        userViewModel
                    )
                }
            }
        }
    }
}


@Composable
fun Registration(
    userViewModel: UserViewModel,
) {
    var login by remember { mutableStateOf<String>("") }
    var password by remember { mutableStateOf<String>("") }

    val username by userViewModel.username.observeAsState()

    username?.let {
        Log.d("UserName", it.toString())
    }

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
            Text("Введите логин")
            TextField(
                value = login,
                label = { Text("Логин") },
                onValueChange = { login = it })
            Text("Введите пароль")
            TextField(
                value = password,
                label = { Text("Пароль") },
                onValueChange = { password = it })
            Button(
                onClick = {
                    userViewModel.createUser(login, password)
                }) {
                Text("Принять")
            }
            Text(text = buildAnnotatedString {
                withLink(
                    LinkAnnotation.Clickable(
                        tag = "example_tag",
                        styles = TextLinkStyles(
                            style = SpanStyle(
                                color = Color.Blue,
                                textDecoration = TextDecoration.Underline
                            )
                        )
                    ) {
                        Log.d("MyTag", "Ссылка нажата!")
                    }
                ) {
                    append("Авторизация")
                }
            }
            )

        }
    }
}


@Preview(showBackground = true)
@Composable
fun CheckRegistration() {
    MyDosugTheme {
        val userViewModel: UserViewModel = viewModel()
        Registration(userViewModel)
    }
}
