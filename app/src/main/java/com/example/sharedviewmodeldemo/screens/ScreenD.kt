package com.example.sharedviewmodeldemo.screens

import android.annotation.SuppressLint
import android.app.Activity
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.sharedviewmodeldemo.model.UserData
import com.example.sharedviewmodeldemo.navigation.NavigationItem
import com.example.sharedviewmodeldemo.viewmodel.SharedViewModel
import javax.xml.namespace.QName


@SuppressLint("ContextCastToActivity")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenD(navHostController: NavHostController) {

    val activity = LocalContext.current as ComponentActivity
    val viewModel = viewModel<SharedViewModel>(viewModelStoreOwner = activity)


//    val userData = viewModel.userData

    val userData by viewModel.userData.observeAsState()


    val context = LocalContext.current




    Scaffold(topBar = {
        TopAppBar(
            title = {
                Text("")
            },
            navigationIcon = {
                IconButton(onClick = {
                    // TODO : exit from the screen.
                    (context as? Activity)?.finish()
                }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Go Back",
                        Modifier.size(20.dp),
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Gray)
        )
    }) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Name: ${userData?.name}")
                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "age : ${userData?.age}")
                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "dob : ${userData?.dob}")
                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "address : ${userData?.address}")
                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "phone : ${userData?.phone}")
            }
        }
    }

}