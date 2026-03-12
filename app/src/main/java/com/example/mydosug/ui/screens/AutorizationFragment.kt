package com.example.mydosug.ui.screens

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.fragment.findNavController
import com.example.mydosug.R
import com.example.mydosug.presentation.UserViewModel
import com.example.mydosug.ui.theme.MyDosugTheme


class AutorizationFragment : Fragment() {

    val userViewModel: UserViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        return ComposeView(requireContext()).apply {

            setContent {
                MyDosugTheme {
                    Autorization(
                        userViewModel,
                        onRegisterClick = { findNavController().navigate(R.id.action_autorizationFragment_to_registrationFragment) }
                    )
                }
            }
        }
    }
}


@Composable
fun Autorization(
    userViewModel: UserViewModel,
    onRegisterClick: () -> Unit
) {


    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val token by userViewModel.token.observeAsState()

    token?.let {
        Log.d("TOKEN", it.toString())
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Авторизация", fontSize = 25.sp)

            TextField(
                value = login,
                label = { Text("Логин") },
                onValueChange = { login = it }
            )

            TextField(
                value = password,
                label = { Text("Пароль") },
                onValueChange = { password = it }
            )

            Button(
                onClick = {
                    userViewModel.loadToken(login, password)
                }
            ) {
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
                        onRegisterClick()
                    }
                ) {
                    append("Авторизация")
                }
            }
            )
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun CheckAutorization() {
//    MyDosugTheme {
//        val userViewModel: UserViewModel = viewModel()
//        Autorization(userViewModel,
//            onRegisterClick = {
//                navController.navigate(R.id.action_autorizationFragment_to_registrationFragment)
//            })
//    }
//}
