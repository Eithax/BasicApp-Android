package com.example.cursobasicoandroid.features

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cursobasicoandroid.ui.theme.BackgroundApp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    onImcSelected: () -> Unit,
    onSettingsSelected: () -> Unit,
    onPokedexSelected: () -> Unit
    ) {
    Scaffold(
        Modifier.fillMaxSize(),
        containerColor = BackgroundApp,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Eithax App",
                        fontWeight = FontWeight.Medium,
                        fontSize = 27.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundApp,
                    titleContentColor = Color.White
                )
            )
        }
    ){ paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 18.dp)
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = { onImcSelected() }) {
                Text("IMC Calculator")
            }

            Spacer(Modifier.height(24.dp))

            Button(onClick = { onSettingsSelected() }) {
                Text("Settings")
            }

            Spacer(Modifier.height(24.dp))

            Button(onClick = { onPokedexSelected() }) {
                Text("Pokédex")
            }
        }
    }
}