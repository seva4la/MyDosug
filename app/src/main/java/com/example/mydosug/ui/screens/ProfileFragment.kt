package com.example.mydosug.ui.screens

import android.os.Bundle
import android.provider.ContactsContract
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import coil.compose.rememberAsyncImagePainter
import com.example.mydosug.R
import com.example.mydosug.presentation.authentication.AuthScreenState
import com.example.mydosug.presentation.authentication.AuthState
import com.example.mydosug.presentation.authentication.AuthViewModel
import com.example.mydosug.presentation.profile.ProfileScreenState
import com.example.mydosug.presentation.profile.ProfileViewModel
import com.example.mydosug.presentation.register.RegisterScreenState
import com.example.mydosug.ui.theme.MyDosugTheme
import org.koin.androidx.viewmodel.ext.android.viewModel
import kotlin.getValue


class ProfileFragment : Fragment() {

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
                Profile(profileViewModel = profileViewModel)
            }
        }
    }
}

@Composable
fun Profile(
    profileViewModel: ProfileViewModel
){

    val viewState: State<ProfileScreenState> = profileViewModel.profileScreenState.collectAsState()

    LaunchedEffect(key1 = Unit) {
        profileViewModel.getUser()
    }

    when (val result = viewState.value) {
        is ProfileScreenState.ProfileContent ->
            ProfileInitial(
                result
            )
    }
}

@Composable
fun ProfileInitial(
    viewState: ProfileScreenState.ProfileContent
){
    Box(modifier= Modifier.fillMaxSize()
        .background(Color.White)){
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(start = 15.dp, end = 15.dp)
            .align(Alignment.Center)
            ,
            horizontalAlignment = Alignment.CenterHorizontally){
            Image(
                painter =
                    if (viewState.user.avatar.isNullOrEmpty())
                        painterResource(R.drawable.avatar)
                     else{
                        rememberAsyncImagePainter(
                            model = viewState.user.avatar,
                            error = painterResource(R.drawable.avatar), // если ошибка загрузки
                            placeholder = painterResource(R.drawable.avatar) // пока грузится
                        )
                    },
                contentDescription = "im1",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .padding(bottom = 5.dp)
                    .size(100.dp)
                    .clip(CircleShape)
            )

            Text(if (viewState.user.firstName.isNullOrEmpty()) {
                            if (viewState.user.age.isNullOrEmpty())
                                "Имя не указано"
                            else "Имя не указано, ${viewState.user.age}"
            }
                    else
                        "${viewState.user.firstName}, ${viewState.user.age}",
                modifier = Modifier.padding(bottom = 25.dp)

            )


            Text(if (viewState.user.gender.isNullOrEmpty())
                "Пол не указан"
            else
                "Пол: ${viewState.user.gender}",
                modifier = Modifier
                    .align(Alignment.Start)
            )

            Text(if (viewState.user.lastName.isNullOrEmpty())
                "Фамилия не указана"
            else
                "Фамилия: ${viewState.user.lastName}",
                modifier = Modifier
                    .align(Alignment.Start)
            )
            Text(if (viewState.user.city.isNullOrEmpty())
                "Город не указан"
            else
                "Город: ${viewState.user.city}",
                modifier = Modifier
                    .align(Alignment.Start)
            )

            Row(modifier = Modifier
                .align(Alignment.Start)
            ){
                Text("Любимые виды досуга:")

                if (viewState.user.favoriteLeisure.isNullOrEmpty()){
                    Text("Нет любимых типов досуга")
                    }
                else {
                    LazyRow(
                    ) {
                        items(viewState.user.favoriteLeisure) { item ->
                            Text(item.name)
                        }
                    }
                }
            }

            Text(if (viewState.user.bio.isNullOrEmpty())
                "Информация не указана"
            else
                "Обо мне: ${viewState.user.bio}",
                modifier = Modifier
                    .align(Alignment.Start)
            )
        }
    }
}

@Preview
@Composable
fun CheckProfile(){
    MyDosugTheme {
        val result = ProfileScreenState.ProfileContent()
        ProfileInitial(
            result
        )
    }
}