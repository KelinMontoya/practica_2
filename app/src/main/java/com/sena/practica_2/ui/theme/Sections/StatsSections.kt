package com.sena.practica_2.ui.theme.Sections

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sena.practica_2.ui.theme.Components.StatComponent

@Composable
fun StatsSection() {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {

        StatComponent("📘", "12", "Cursos")

        StatComponent("✅", "85%", "Progreso")

        StatComponent("⭐", "3", "Logros")
    }
}

