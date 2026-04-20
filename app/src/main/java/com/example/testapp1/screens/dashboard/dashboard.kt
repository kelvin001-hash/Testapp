package com.example.testapp1.screens.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {
    Scaffold(
        //Topbar
        topBar = {
            TopAppBar(
                title = { Text("My App") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Magenta,
                    titleContentColor = Color.DarkGray,
                )
            )
        },
        //bottom bar
        bottomBar = {
            BottomAppBar(
                containerColor = Color.Gray,
                contentColor = Color.Cyan
            ) {
                NavigationBar() {
                    NavigationBarItem(
                        selected = true,
                        onClick = {},
                        icon = {Icon(Icons.Default.Home,
                            contentDescription="Home Icon")},
                        label = {Text("Home")}
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = {Icon(Icons.Default.Person,
                            contentDescription="person Icon")},
                        label = {Text("Profile")}
                    )
                    NavigationBarItem(
                        selected = false,
                        onClick = {},
                        icon = {Icon(Icons.Default.Settings,
                            contentDescription="person Icon")},
                        label = {Text("settings")}
                    )
               }
            }
        }
    ) {
        innerpadding->
        //column
        Column(
            modifier = Modifier
                .padding(innerpadding)
                .fillMaxSize()
        ) {
            //card
            Text("Welcome to my app")
            Card(modifier = Modifier
                .width(200.dp)
                .padding(vertical = 8.dp)
                .height(150.dp),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.DarkGray,
                    contentColor = Color.LightGray
                )
            ){
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center

                    ){

                    Text("ADD PRODUCT", color=Color.Cyan)
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "icon"
                    )
                }
            }



            }
        }
    }




@Preview
@Composable
fun dashboardpreview(){
    DashboardScreen()
}