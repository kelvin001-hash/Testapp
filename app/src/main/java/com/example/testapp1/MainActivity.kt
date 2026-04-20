package com.example.testapp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.testapp1.navigation.AppNavHost
import com.example.testapp1.screens.dashboard.DashboardScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavHost()

        }
    }
}

@Composable
fun demo() {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.DarkGray),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "hello good morning",
            fontSize = 24.sp,
            color=Color.Cyan,
            fontWeight = FontWeight.Bold
        )
        Text(text = "this is jetpack compose",
            fontFamily = FontFamily.Serif,
            fontSize = 10.sp,
            color = Color.Red,
        )
    }
}
        @Preview(showBackground = true)
@Composable
fun demopreview(){
    demo()
}