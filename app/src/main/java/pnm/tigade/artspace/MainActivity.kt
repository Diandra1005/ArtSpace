package pnm.tigade.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pnm.tigade.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtSpaceMain()
                }
            }
        }
    }
}

@Composable
fun ArtWithTitle(
    artPicture: Int,
    artTitle: String,
    artistName: String,
    artYear: String,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 24.dp)
    ) {
        // Gambar karya seni
        Image(
            painter = painterResource(id = artPicture),
            contentDescription = artTitle,
            modifier = Modifier
                .padding(20.dp)
                .height(360.dp)
                .width(300.dp)
                .border(border = BorderStroke(2.dp, Color.Gray), shape = RectangleShape)
                .shadow(elevation = 4.dp)
        )

        // Kartu informasi
        Card(
            modifier = Modifier
                .padding(horizontal = 24.dp, vertical = 16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = artTitle,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Start
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row {
                    Text(
                        text = artistName,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = modifier
                    )
                    Text(
                        text = "  •  $artYear",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal,
                        modifier = modifier
                    )
                }
            }
        }
    }
}

@Composable
fun ArtSpaceMain() {
    // index 0..3 untuk 4 gambar cosplay
    var index by remember { mutableStateOf(0) }

    // daftar data yang sesuai dengan drawable di projectmu
    val items = listOf(
        Triple(R.drawable.cosplay1, "Cosplay A", "Artist A"),
        Triple(R.drawable.cosplay2, "Cosplay B", "Artist B"),
        Triple(R.drawable.cosplay3, "Cosplay C", "Artist C"),
        Triple(R.drawable.cosplay4, "Cosplay D", "Artist D")
    )

    // tampilkan item saat ini
    val current = items.getOrNull(index) ?: items[0]

    Box(modifier = Modifier.fillMaxSize()) {
        ArtWithTitle(
            artPicture = current.first,
            artTitle = current.second,
            artistName = current.third,
            artYear = "2025"
        )

        // Tombol navigasi di bawah
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        ) {
            Button(
                onClick = { if (index > 0) index-- else index = items.size - 1 },
                shape = RoundedCornerShape(50.dp),
                border = BorderStroke(1.dp, Color.Gray),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp),
                modifier = Modifier.width(140.dp)
            ) {
                Text(text = "Previous")
            }
            Button(
                onClick = { index = (index + 1) % items.size },
                shape = RoundedCornerShape(50.dp),
                border = BorderStroke(1.dp, Color.Gray),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp),
                modifier = Modifier.width(140.dp)
            ) {
                Text(text = "Next")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    ArtSpaceTheme {
        ArtSpaceMain()
    }
}
