package com.example.lab05feedarticulos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.lab05feedarticulos.data.articulos
import com.example.lab05feedarticulos.ui.screens.FeedScreen
import com.example.lab05feedarticulos.ui.theme.Lab05FeedArticulosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab05FeedArticulosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    FeedScreen(
                        articulos = articulos,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}