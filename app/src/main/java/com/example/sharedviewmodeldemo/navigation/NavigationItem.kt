package com.example.sharedviewmodeldemo.navigation

import androidx.navigation.serialization.RouteEncoder


sealed class NavigationItem(val route: String) {

    data object FirstScreen: NavigationItem(route = "first_screen")
    data object SecondScreen: NavigationItem(route = "second_screen")
    data object ThirdScreen: NavigationItem(route = "third_screen")
    data object FourthScreen: NavigationItem(route = "fourth_screen")


}