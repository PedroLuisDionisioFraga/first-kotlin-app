package com.example.first_kotlin_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Home()
        }
    }
}

@Composable
fun Home() {
    val participants = listOf("Pedro", "Mikaelly", "Lenisse", "Antônio", "João")

    var winners by remember { mutableStateOf<List<String>>(emptyList()) }


    fun random(participants: List<String>) {
        winners = participants.shuffled().take(3)
    }

    Column(
        modifier = Modifier.fillMaxSize().background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Sorteio",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 10.dp)
        )

        Button(
            onClick = {
                random(participants)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4CAF50)
            ),
            modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 20.dp)
        ) {
            Text(
                text = "Realizar sorteio",
                color = Color.White,
                fontSize = 18.sp,
            )
        }

        if (winners.isNotEmpty()) {
            winners.forEachIndexed { index, winner ->
                Text(
                    text = "Vencedor ${index + 1}: $winner",
                    color = Color(0xFF4CAF50),
                    fontSize = 18.sp,
                    modifier = Modifier.padding(vertical = 10.dp)
                )
            }
        }
        else {
            Text(
                text = "Empty",
                color = Color(0xFF4CAF50),
                fontSize = 18.sp,
            )
        }
    }
}

@Preview
@Composable
private fun HomePreview() {
    Home()
}
