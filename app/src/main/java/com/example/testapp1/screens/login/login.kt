package com.example.testapp1.screens.login

import android.R.attr.text
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.testapp1.R
import com.example.testapp1.navigation.ROUTE_LOGIN
import com.example.testapp1.navigation.ROUTE_REGISTER
import com.example.testapp1.screens.demo.BoxScreen
import kotlin.coroutines.coroutineContext

@Composable
fun LoginScreen(navController: NavHostController){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        Text(
            text = "LOGIN",
            fontSize = 40.sp,
            color = Color.Magenta,
            fontFamily = FontFamily.Cursive
        )
        Spacer(modifier = Modifier.height((20.dp)))

        Spacer(modifier = Modifier.height(20.dp))
        Image(
            painter = painterResource(id = R.drawable.company),
            contentDescription = "logo",
            modifier = Modifier
                .size(200.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Already have an account?login here",
            color = Color.Cyan,
            fontSize = 20.sp
        )
        var email by remember { mutableStateOf("") }
        var password by remember  {mutableStateOf("")}
        OutlinedTextField(value = email,
            onValueChange = { email = it },
            label = { Text("EMAIL ADDRESS") },
            leadingIcon = {
                Icon(
                    imageVector =  Icons.Default.Email,
                    contentDescription = "email icon"
                )
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedTextColor = Color.Magenta
            )
        )
        OutlinedTextField(
            value = password,
            onValueChange = {password=it},
            label = {Text("password")},
            singleLine = true,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "password icon"
                )
            },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {},
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Cyan,
                contentColor = Color.Black
            )
            ) {
            Text("LOGIN",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold)
        }
        TextButton(onClick = {navController.navigate(ROUTE_REGISTER)}) {
            Text("Don't have an account,register here",
                fontSize = 15.sp,
                color = Color.Gray)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun loginpreview(){
    LoginScreen(rememberNavController())
}