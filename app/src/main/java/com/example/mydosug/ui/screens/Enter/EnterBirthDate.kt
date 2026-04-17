package com.example.mydosug.ui.screens.Enter

import android.os.Bundle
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.mydosug.R
import com.example.mydosug.presentation.profile.ProfileScreenState
import com.example.mydosug.presentation.profile.ProfileState
import com.example.mydosug.presentation.profile.ProfileViewModel
import com.example.mydosug.presentation.register.RegisterScreenState
import com.example.mydosug.presentation.register.RegisterState
import com.example.mydosug.ui.screens.RegInitial
import com.example.mydosug.ui.theme.MyDosugTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class EnterBirthDateFragment(): Fragment(){


    val profileViewModel: ProfileViewModel by viewModel()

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
                EnterBirthDate(
                    profileViewModel = profileViewModel,
                    onEnterProfileFragment = {
                        findNavController().navigate(R.id.action_enterBirthDateFragment_to_profileFragment)
                    } )
            }
        }
    }
}

@Composable
fun EnterBirthDate(
    profileViewModel: ProfileViewModel,
    onEnterProfileFragment:() -> Unit
) {
    val viewState: State<ProfileScreenState> = profileViewModel.profileScreenState.collectAsState()

    when(profileViewModel.profileStatus.collectAsState().value){

        ProfileState.Success -> onEnterProfileFragment()

        ProfileState.Initial -> {
            when (val result = viewState.value){
                is ProfileScreenState.ProfileContent -> {
                    EnterBirthDateInitial(
                        viewState = result,
                        onEnterProfileFragment,
                        onBirthDateChange = {date -> profileViewModel.birthDateChange(date)},
                        onPatchUser = {profileViewModel.patchUser()}
                    )
                }
            }
        }
    }
}

@Composable
fun EnterBirthDateInitial(
    viewState: ProfileScreenState.ProfileContent,
    onEnterProfileFragment: () -> Unit,
    onBirthDateChange: (String) -> Unit,
    onPatchUser: () -> Unit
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
                text = "Когда Вы родились?",
                fontSize = 25.sp,
                modifier = Modifier.padding(bottom = 10.dp)
            )
            TextField(
                value = viewState.user.birthDate.toString(),
                label = { Text("xxxx-xx-xx") },
                onValueChange = {onBirthDateChange(it)})
            Button(
                onClick = {
                    onPatchUser()
                }) {
                Text("Принять")
            }
            Text(
                text = "Пропустить",
                fontSize = 15.sp,
                color = Color.Blue,
                modifier = Modifier.clickable {
                    onEnterProfileFragment()
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CheckEnterBirthDate(){
    MyDosugTheme {
        val result = ProfileScreenState.ProfileContent()
        EnterBirthDateInitial(
            result,
            onEnterProfileFragment = {},
            onBirthDateChange = {},
            onPatchUser = {}
        )
    }
}