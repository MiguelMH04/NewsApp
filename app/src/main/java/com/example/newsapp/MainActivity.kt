package com.example.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.ui.theme.NewsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(innerPadding)
                }
            }
        }
    }
}

@Composable
fun HomeScreen(innerPadding: PaddingValues){
    var searchText by remember { mutableStateOf("") }

    val newsTexts = listOf(
        "Arda Guler humilla al Barcelona",
        "Gullit Peña gana balón de oro",
        "Minecraft 2 fecha de estreno",
        "Peacemaker temporada 2"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ){
        // Barra de búsqueda
        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            placeholder = { Text("Buscar", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
            leadingIcon = { Icon(Icons.Default.Menu, contentDescription = "menu") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp),
            shape = RoundedCornerShape(24.dp),
            singleLine = true
        )

        // Row de Noticias, Eventos, Clima
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            Text("Noticias",
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                modifier = Modifier
                    .weight(1f))
            Text("Eventos",
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                color = Color.Gray,
                modifier = Modifier
                    .weight(1f))
            Text("Clima",
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                color = Color.Gray
            )
        }

        Text(
            text = "Últimas noticias",
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp,
            modifier = Modifier.padding(start = 10.dp)
        )

        // Carrusel horizontal de cards
        LazyRow(
            contentPadding = PaddingValues(horizontal = 2.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ){
            items(newsTexts){ text ->
                NewsCard(text = text)
            }
        }
        Text(
            text = "Alrededor del mundo",
            fontWeight = FontWeight.Bold,
            fontSize = 25.sp,
            modifier = Modifier.padding(start = 10.dp)
        )
        //Box grises
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )
        {
            Box(
                modifier = Modifier
                    .padding(10.dp)
                    .clip(shape = RoundedCornerShape(size = 20.dp))
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Gray),
                contentAlignment = Alignment.Center
            ) {
            }
            Box(
                modifier = Modifier
                    .padding(10.dp)
                    .clip(shape = RoundedCornerShape(size = 20.dp))
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Gray),
                contentAlignment = Alignment.Center
            ) {
                }
            }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )
        {
            Box(
                modifier = Modifier
                    .padding(10.dp)
                    .clip(shape = RoundedCornerShape(size = 20.dp))
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Gray),
                contentAlignment = Alignment.Center
            ) {
            }
            Box(
                modifier = Modifier
                    .padding(10.dp)
                    .clip(shape = RoundedCornerShape(size = 20.dp))
                    .weight(1f)
                    .fillMaxHeight()
                    .background(Color.Gray),
                contentAlignment = Alignment.Center
            ) {
            }
        }
        }
    }


@Composable
fun NewsCard(text: String){
    Card(
        modifier = Modifier
            .width(250.dp)
            .aspectRatio(1.2f),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF6C63FF)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ){
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = text,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .padding(top = 30.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Agosto 29-2025",
                fontSize = 14.sp,
                color = Color.White,
                modifier = Modifier
                    .padding(top = 30.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NewsAppTheme {
    HomeScreen(
        innerPadding = PaddingValues(all = 10.dp)
    )

    }
}