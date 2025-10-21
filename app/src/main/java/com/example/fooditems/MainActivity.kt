package com.example.fooditems

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.List
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Data class sederhana
data class FoodItem(
    val id: Int,
    val name: String,
    val description: String,
    val color: Color
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodApp() {
    val foods = remember {
        listOf(
            FoodItem(1, "Nasi Goreng", "Nasi goreng spesial dengan telur dan ayam.", Color(0xFFFFE0B2)),
            FoodItem(2, "Sate Ayam", "Sate ayam bumbu kacang.", Color(0xFFFFCCBC)),
            FoodItem(3, "Gado-gado", "Sayur rebus dengan bumbu kacang segar.", Color(0xFFC8E6C9)),
            FoodItem(4, "Soto", "Sup daging/ayam berempah.", Color(0xFFBBDEFB)),
            FoodItem(5, "Bakso", "Bakso daging sapi dengan mie.", Color(0xFFD7CCC8)),
            FoodItem(6, "Pisang Goreng", "Pisang goreng renyah.", Color(0xFFFFF9C4)),
            FoodItem(7, "Es Teh", "Minuman teh manis dingin.", Color(0xFFB3E5FC)),
            FoodItem(8, "Kopi Tubruk", "Kopi hitam khas Indonesia.", Color(0xFFD1C4E9))
        )
    }

    var isGrid by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daftar Makanan") },
                actions = {
                    IconButton(onClick = { isGrid = !isGrid }) {
                        if (isGrid)
                            Icon(Icons.Default.List, contentDescription = "List")
                        else
                            Icon(Icons.Default.GridView, contentDescription = "Grid")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (isGrid) {
                FoodGrid(foods = foods, onItemClick = {})
            } else {
                FoodList(foods = foods, onItemClick = {})
            }
        }
    }
}

@Composable
fun FoodList(foods: List<FoodItem>, onItemClick: (FoodItem) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(foods) { food ->
            FoodCardItem(
                food = food,
                modifier = Modifier.fillMaxWidth(),
                onClick = { onItemClick(food) }
            )
        }
    }
}

@Composable
fun FoodGrid(foods: List<FoodItem>, onItemClick: (FoodItem) -> Unit) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        contentPadding = PaddingValues(4.dp)
    ) {
        items(foods) { food ->
            FoodCardItem(
                food = food,
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth(),
                onClick = { onItemClick(food) }
            )
        }
    }
}

@Composable
fun FoodCardItem(food: FoodItem, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(food.color),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Fastfood,
                    contentDescription = null,
                    tint = Color.Black,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = food.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = food.description,
                    fontSize = 13.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
