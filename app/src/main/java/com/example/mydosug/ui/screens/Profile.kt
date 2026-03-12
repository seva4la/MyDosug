package com.example.mydosug.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mydosug.R
import com.example.mydosug.ui.theme.MyDosugTheme

@Composable
fun Profile(){
    Box(modifier= Modifier.fillMaxSize()
        .background(Color.White)){
        Column(modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally){
            Image(
                painter = painterResource(R.drawable.nazar),
                contentDescription = "im1",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(100.dp)
                    .clip(CircleShape)
            )
            Text("Назар, 22")
            Text("Пол: Мужской")
            Text("Город: Томск")
            Text("Любимые виды досуга: Слушать Миладзе, Ебать Макса")
            Text("Описание: Я Назар, Я Назар, Я Назар, Я Назар")
        }
    }
}

@Preview
@Composable
fun CheckProfile(){
    MyDosugTheme {
        Profile()
    }
}