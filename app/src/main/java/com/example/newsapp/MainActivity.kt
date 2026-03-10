import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.R

data class News(
    val title: String,
    val date: String = "",
    val imageRes: Int
)

@Composable
fun NewsScreen() {
    // Datos
    val latestNews = listOf(
        News("El presidente de EE.UU. no muestra signos de arrepentimiento...", "febrero 08 - 2024", R.drawable.hq720),
        News("Nuevos avances en IA", "febrero 09 - 2024", R.drawable.d63f5596e0f36806b305bf9d9c6d75e8)
    )

    val worldNews = listOf(
        News("El presidente de EE.UU. no muestra signos...", "", R.drawable.hq720),
        News("Bañarse en la piscina del desierto de Cleopatra", "", R.drawable.cleo),
        News("Gigantes tecnológicos", "", R.drawable.d63f5596e0f36806b305bf9d9c6d75e8),
        News("El rover de Marte envía fotos", "", R.drawable.martes)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 16.dp)
            .verticalScroll(rememberScrollState()) // Permite scroll en toda la pantalla
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // BUSCADOR
        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Buscar") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            shape = RoundedCornerShape(30.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedContainerColor = Color(0xFFF5F5F5),
                focusedContainerColor = Color(0xFFF5F5F5),
                unfocusedBorderColor = Color.Transparent
            )
        )

        Spacer(modifier = Modifier.height(20.dp))


        Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
            Text("Noticias", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.Black)
            Text("Eventos", fontSize = 20.sp, color = Color.LightGray)
            Text("Clima", fontSize = 20.sp, color = Color.LightGray)
        }

        Spacer(modifier = Modifier.height(24.dp))

        //  ÚLTIMAS NOTICIAS
        Text("Ultimas noticias", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(latestNews.size) { index ->
                HighlightCard(latestNews[index])
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- 5. SECCIÓN: ALREDEDOR DEL MUNDO ---
        Text("Alrededor del mundo", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(modifier = Modifier.height(12.dp))


        Box(modifier = Modifier.height(500.dp)) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                userScrollEnabled = false
            ) {
                items(worldNews) { news ->
                    WorldNewsCard(news)
                }
            }
        }
    }
}

//  COMPONENTES
@Composable
fun HighlightCard(news: News) {
    Card(
        modifier = Modifier.size(width = 280.dp, height = 180.dp),
        shape = RoundedCornerShape(24.dp)
    ) {
        Box {
            Image(
                painter = painterResource(id = news.imageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(0.6f))))
            )
            Column(
                modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)
            ) {
                Text(news.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(news.date, color = Color.White.copy(0.8f), fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun WorldNewsCard(news: News) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFE0E0E0))
    ) {
        Image(
            painter = painterResource(id = news.imageRes),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp),
            contentScale = ContentScale.Crop
        )

        // 2. El área del texto con fondo gris
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFD7D7D7)) // Gris un poco más oscuro para el pie
                .padding(12.dp)
        ) {
            Text(
                text = news.title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                maxLines = 2,
                lineHeight = 16.sp,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NewsPreview() {
    MaterialTheme {
        NewsScreen()
    }
}