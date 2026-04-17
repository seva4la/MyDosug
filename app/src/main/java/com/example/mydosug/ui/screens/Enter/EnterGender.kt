package com.example.mydosug.ui.screens.Enter

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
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
import com.example.mydosug.ui.theme.MyDosugTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class EnterGenderFragment(): Fragment(){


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
                EnterGender(
                    profileViewModel = profileViewModel,
                    onEnterCityFragment = {
                        findNavController().navigate(R.id.action_enterGenderFragment_to_enterCityFragment)
                    } )
            }
        }
    }
}

@Composable
fun EnterGender(
    profileViewModel: ProfileViewModel,
    onEnterCityFragment:() -> Unit
) {
    val viewState: State<ProfileScreenState> = profileViewModel.profileScreenState.collectAsState()

    when(profileViewModel.profileStatus.collectAsState().value){

        ProfileState.Success -> onEnterCityFragment()

        ProfileState.Initial -> {
            when (val result = viewState.value){
                is ProfileScreenState.ProfileContent -> {
                    EnterGenderInitial(
                        onEnterCityFragment,
                        onPatchUser = {profileViewModel.patchUser()},
                        onChangeGender = {gender -> profileViewModel.genderChange(gender)}
                    )
                }
            }
        }
    }
}

@Composable
fun EnterGenderInitial(
    onEnterCityFragment: () -> Unit,
    onPatchUser: () -> Unit,
    onChangeGender: (String) -> Unit
) {

    var flag by remember { mutableIntStateOf(1) }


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
                text = "Кто Вы?",
                fontSize = 25.sp,
                modifier = Modifier.padding(bottom = 10.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 10.dp, bottom = 10.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ){
                Box(modifier = Modifier
                    .border(
                    width = if (flag == 1) 2.dp else 1.dp,
                    color = Color.Black,
                        shape = RoundedCornerShape(15.dp)
                )
                    .padding(horizontal = 24.dp, vertical = 12.dp)
                    .clickable(
                        onClick = {flag = 1}
                    )
                ){
                    Text(text = "Парень",
                        fontSize = 20.sp,
                    )
                }

                Box(modifier = Modifier
                    .border(
                        width = if (flag == 2) 2.dp else 1.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(15.dp)
                    )
                    .padding(horizontal = 24.dp, vertical = 12.dp)
                    .clickable(
                        onClick = {flag = 2}
                    )

                ){
                    Text(text = "Девушка",
                        fontSize = 20.sp,
                    )
                }
            }

            Button(
                onClick = {

                    if (flag == 1) onChangeGender("male")
                    else onChangeGender("female")

                    onPatchUser()
                }) {
                Text("Принять")
            }
            Text(
                text = "Пропустить",
                fontSize = 15.sp,
                color = Color.Blue,
                modifier = Modifier.clickable {
                    onEnterCityFragment()
                }
            )
        }
    }
}



@Preview(showBackground = true)
@Composable
fun CheckEnterGender(){
    MyDosugTheme {
        EnterGenderInitial(
            onEnterCityFragment = {},
            onPatchUser = {},
            onChangeGender = {}
        )
    }
}