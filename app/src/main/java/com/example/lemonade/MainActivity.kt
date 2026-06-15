package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                LemonadeApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonadeApp() {

    var step by remember { mutableStateOf(1) }
    var squeezeCount by remember { mutableStateOf(0) }

    val imageRes = when (step) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }

    val textRes = when (step) {
        1 -> "Tap the lemon tree to select a lemon"
        2 -> "Keep tapping the lemon to squeeze it"
        3 -> "Tap the lemonade to drink it"
        else -> "Tap the empty glass to start again"
    }

    // Menggunakan Scaffold untuk menambahkan Top App Bar dengan mudah
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Lemonade",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF9E44C) // Warna kuning header
                )
            )
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding), // Menghindari tumpang tindih dengan header
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Box sebagai container untuk background hijau muda dan border membulat
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(32.dp)) // Radius sudut melengkung
                        .background(Color(0xFFC3ECD2)) // Warna hijau pastel
                        .clickable {
                            // Logika berpindah langkah tetap di sini
                            when (step) {
                                1 -> {
                                    step = 2
                                    squeezeCount = Random.nextInt(2, 5)
                                }
                                2 -> {
                                    squeezeCount--
                                    if (squeezeCount == 0) {
                                        step = 3
                                    }
                                }
                                3 -> step = 4
                                4 -> step = 1
                            }
                        }
                        .padding(32.dp) // Ruang antara gambar dan tepi kotak hijau
                ) {
                    Image(
                        painter = painterResource(id = imageRes),
                        contentDescription = "Lemon Image",
                        modifier = Modifier.size(160.dp) // Ukuran gambar di dalam kotak
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = textRes,
                    fontSize = 16.sp
                )
            }
        }
    }
}