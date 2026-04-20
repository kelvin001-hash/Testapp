package com.example.testapp1.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.testapp1.screens.dashboard.DashboardScreen
import com.example.testapp1.screens.login.LoginScreen
import com.example.testapp1.screens.products.Addproductscreen
import com.example.testapp1.screens.register.RegisterScreen
import com.example.testapp1.screens.Splashscreen.TestAppSplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier= Modifier,
    navController: NavHostController= rememberNavController(),
    startDestination: String=ROUTE_SPLASH
){
    NavHost(
        navController = navController,
        modifier = modifier,
        startDestination = startDestination
    ){
        composable(ROUTE_LOGIN){
            LoginScreen(navController)
        }
        composable (ROUTE_REGISTER){
            RegisterScreen(navController)
        }
        composable ( ROUTE_SPLASH ){
            TestAppSplashScreen(navController)
        }
        composable (ROUTE_DASHBOARD){
            DashboardScreen()
        }
        composable (ROUTE_ADD_PRODUCT){
            Addproductscreen()
        }
    }
}