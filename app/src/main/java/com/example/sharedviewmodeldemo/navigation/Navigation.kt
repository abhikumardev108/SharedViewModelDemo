package com.example.sharedviewmodeldemo.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.sharedviewmodeldemo.screens.ScreenA
import com.example.sharedviewmodeldemo.screens.ScreenB
import com.example.sharedviewmodeldemo.screens.ScreenC
import com.example.sharedviewmodeldemo.screens.ScreenD
import com.example.sharedviewmodeldemo.viewmodel.SharedViewModel


@Composable
fun Navigation(navHostController: NavHostController) {


    NavHost(
        navController = navHostController,
        startDestination = NavigationItem.FirstScreen.route
    ) {


        composable(NavigationItem.FirstScreen.route) {
            ScreenA(navHostController = navHostController)
        }

        composable(NavigationItem.SecondScreen.route) {
            ScreenB(navHostController = navHostController)
        }

        composable(NavigationItem.ThirdScreen.route) {
            ScreenC(navHostController = navHostController)
        }

        composable(NavigationItem.FourthScreen.route) {
            ScreenD(navHostController = navHostController)
        }
    }
}