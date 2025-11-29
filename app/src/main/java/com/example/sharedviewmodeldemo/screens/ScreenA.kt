package com.example.sharedviewmodeldemo.screens

import android.annotation.SuppressLint
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.sharedviewmodeldemo.navigation.NavigationItem
import com.example.sharedviewmodeldemo.viewmodel.SharedViewModel



@SuppressLint("ContextCastToActivity")
@Composable
fun ScreenA(navHostController: NavHostController) {


    val activity = LocalContext.current as ComponentActivity
    val viewModel = viewModel<SharedViewModel>(viewModelStoreOwner = activity)


    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }


    Scaffold { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                    },
                    label = {
                        Text("Enter your name")
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = age,
                    onValueChange = {
                        age = it
                    },
                    label = {
                        Text("Enter your age")
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))


                Button(onClick = {
                    viewModel.saveUserDetails(name, age)
                    navHostController.navigate(route = NavigationItem.SecondScreen.route)
                }
                ) {
                    Text("next")
                }
            }
        }
    }
}

