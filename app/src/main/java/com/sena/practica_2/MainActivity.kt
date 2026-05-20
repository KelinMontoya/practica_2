package com.sena.practica_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.sena.practica_2.ui.theme.Practica_2Theme
import com.sena.practica_2.ui.theme.Screens.DashboardScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            Practica_2Theme {

                DashboardScreen()
            }
        }
    }
}
