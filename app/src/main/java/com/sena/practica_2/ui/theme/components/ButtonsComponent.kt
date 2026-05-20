package com.sena.practica_2.ui.theme.Components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ButtonsComponent() {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {

        OutlinedButton(onClick = {}) {
            Text("Ver detalles")
        }

        Button(onClick = {}) {
            Text("Continuar")
        }
    }
}
