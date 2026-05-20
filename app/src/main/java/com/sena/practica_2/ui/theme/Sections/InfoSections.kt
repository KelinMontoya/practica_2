package com.sena.practica_2.ui.theme.Sections

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sena.practica_2.ui.theme.Components.InfoItemComponent

@Composable
fun InfoSection() {

    Column {

        InfoItemComponent(
            "🎓",
            "Curso actual",
            "Desarrollo Android con Compose"
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoItemComponent(
            "📅",
            "Próxima clase",
            "Martes, 21 de mayo - 10:00 AM"
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoItemComponent(
            "📈",
            "Calificación actual",
            "9.2 / 10"
        )
    }
}
