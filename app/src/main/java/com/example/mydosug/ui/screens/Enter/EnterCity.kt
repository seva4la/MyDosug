package com.example.mydosug.ui.screens.Enter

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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mydosug.ui.theme.MyDosugTheme

@Composable
fun EnterCity() {
    var city by remember { mutableStateOf<String>("") }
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
                text = "Из какого вы города?",
                fontSize = 25.sp,
                modifier = Modifier.padding(bottom = 10.dp)
            )
            TextField(
                value = city,
                label = { Text("Город") },
                onValueChange = { city = it })
            Button(
                onClick = {

                }) {
                Text("Принять")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CheckEnterCity(){
    MyDosugTheme {
        EnterCity()
    }
}