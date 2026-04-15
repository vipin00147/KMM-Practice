package com.example.currentlycompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.currentlycompose.base.App
import com.example.currentlycompose.theme.CurrentlyComposeTheme
import com.example.currentlycompose.screens.theme.DarkBlack

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //enableEdgeToEdge()

        setContent {
            CurrentlyComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), containerColor = DarkBlack) { innerPadding ->
                    App()
                }
            }
        }
    }
}
