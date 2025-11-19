package com.example.navigationapp.ui

import HomeScreen
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*


import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navigationapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BusinessCardScreen(onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Business Card") }

            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween // space items vertically
        ) {
            // Image and text in the center
            BusinessCardImage(
                message = "Henna Artistry",
                from = "Fatima Mansha\nEmail: fatimamansha@outlook.com"
            )

            // Bottom back button with arrow symbol
            Button(
                onClick = onBackClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("← Back") // arrow symbol instead of text
            }
        }
    }
}

@Composable
fun BusinessCardImage(message: String, from: String) {
    val image = painterResource(R.drawable.mehndi_horizontal)
    Box {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 0.7f,
            modifier = Modifier
                .height(600.dp)
        )
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = message, fontSize = 40.sp)
            Text(text = from, fontSize = 15.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BussinessCardPreview() {
    BusinessCardScreen(
        onBackClick = {} // just a placeholder for preview
    )
}

