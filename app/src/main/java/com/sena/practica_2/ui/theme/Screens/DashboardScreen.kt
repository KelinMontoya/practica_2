package com.sena.practica_2.ui.theme.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sena.practica_2.ui.theme.Components.ButtonsComponent
import com.sena.practica_2.ui.theme.Sections.InfoSection
import com.sena.practica_2.ui.theme.Sections.StatsSection
import com.sena.practica_2.ui.theme.Sections.WelcomeSection

@Composable
fun DashboardScreen() {

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F5F5)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text("🔔", fontSize = 28.sp)

                Text(
                    text = "Dashboard Estudiantil",
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )

                Text("👤", fontSize = 28.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            WelcomeSection()

            Spacer(modifier = Modifier.height(24.dp))

            StatsSection()

            Spacer(modifier = Modifier.height(24.dp))

            InfoSection()

            Spacer(modifier = Modifier.height(24.dp))

            ButtonsComponent()

            Spacer(modifier = Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color.White,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(20.dp),

                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "Sigue practicando y construye grandes aplicaciones con Compose."
                )
            }
        }
    }
}
