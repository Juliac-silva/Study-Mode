package com.example.studymode

import android.annotation.SuppressLint
import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.studymode.ui.theme.StudyModeTheme
import kotlinx.coroutines.delay
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.material.icons.filled.Pause
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudyModeTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "tela_inicial") {
                    composable("tela_inicial") {
                        TelaInicial(navController)
                    }
                    composable("tela_playlist") {
                        TelaPlaylist(navController)
                    }
                    composable("tela_player/{playlistTitle}") { backStackEntry ->
                        val title = backStackEntry.arguments?.getString("playlistTitle") ?: "Natureza"
                        TelaPlayer(navController, title)
                    }
                }
            }
        }
    }
}
@Composable
fun TelaInicial(navController: NavController) {
    val context = LocalContext.current

    val meuPlayer = remember {
        MediaPlayer.create(context, R.raw.jinsang_affection)
    }

    LaunchedEffect(Unit) {
        meuPlayer?.apply {
            isLooping = true
            start()
        }

        delay(3000)
        navController.navigate("tela_playlist") {
            popUpTo("tela_inicial") { inclusive = true }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            meuPlayer?.release()
        }
    }

    val gradienteRoxo = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF231557),
            Color(0xFF0F0726)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradienteRoxo),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_study),
                contentDescription = "Ícone StudyMode",
                modifier = Modifier.size(250.dp)
            )
        }
    }
}
data class PlaylistItem(val title: String, val subtitle: String, val imageRes: Int)

@Composable
fun TelaPlaylist(navController: NavController) {
    val playlists = listOf(
        PlaylistItem("Lo-fi", "Cafeteria e Foco leve", R.drawable.lofi_girl),
        PlaylistItem("Sons ambientes", "Mix de ambientes", R.drawable.ambiente),
        PlaylistItem("Foco profundo", "Concentração", R.drawable.foco),
        PlaylistItem("Natureza", "Relaxamento", R.drawable.nature),
        PlaylistItem("Minimalista", "Tech e Clean", R.drawable.tech)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F14))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
                .background(
                    color = Color(0xFF4C1D95),
                    shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Playlist",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            Card(
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clickable { navController.navigate("tela_player/Natureza") }
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.nature),
                        contentDescription = "Capa Atual",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )

                    Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.3f)))

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Bottom,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(Color.White.copy(alpha = 0.8f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = "Play", tint = Color.Black)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Continue Ouvindo", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(playlists) { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF1E1E24), RoundedCornerShape(20.dp))
                            .clickable { navController.navigate("tela_player/${item.title}") }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = item.imageRes),
                            contentDescription = item.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(item.title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text(item.subtitle, color = Color.Gray, fontSize = 13.sp)
                        }
                    }
                }
            }
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
fun TelaPlayer(
    navController: NavController,
    playlistTitle: String
) {

    val context = LocalContext.current

    val audioManager = remember {
        AudioPlayerManager(context)
    }

    var isPlaying by remember {
        mutableStateOf(false)
    }

    var progresso by remember {
        mutableStateOf(0f)
    }

    var tempoAtual by remember {
        mutableStateOf("0:00")
    }

    var tempoTotal by remember {
        mutableStateOf("0:00")
    }

    val musicaRes = when (playlistTitle) {
        "Lo-fi" -> listOf(
            R.raw.jinsang_affection
        )

        "Sons ambientes" -> listOf(
            R.raw.fogueira
        )

        "Foco profundo" -> listOf(
            R.raw.ruidobranco
        )

        "Minimalista" -> listOf(
            R.raw.nils_says
        )

        else -> listOf(
            R.raw.mar
        )
    }

    val mediaPlayer = remember(musicaRes) {
        MediaPlayer.create(context, musicaRes.random())
    }

    DisposableEffect(Unit) {
        onDispose {
            audioManager.release()
        }
    }

    LaunchedEffect(isPlaying) {

        while (isPlaying) {

            val atual = mediaPlayer.currentPosition
            val total = mediaPlayer.duration

            if (total > 0) {

                progresso = atual.toFloat() / total.toFloat()

                tempoAtual = String.format(
                    "%d:%02d",
                    atual / 60000,
                    (atual / 1000) % 60
                )

                tempoTotal = String.format(
                    "%d:%02d",
                    total / 60000,
                    (total / 1000) % 60
                )
            }

            delay(500)
        }
    }

    val imagemPlaylist = when (playlistTitle) {
        "Lo-fi" -> R.drawable.lofi_girl
        "Sons ambientes" -> R.drawable.ambiente
        "Foco profundo" -> R.drawable.foco1
        "Minimalista" -> R.drawable.tech
        else -> R.drawable.nature
    }

    val descricaoMusica = when (playlistTitle) {
        "Lo-fi" -> "Cafeteria e Foco leve"
        "Sons ambientes" -> "Mix de ambientes"
        "Foco profundo" -> "Concentração"
        "Minimalista" -> "Tech e Clean"
        else -> "Relaxamento"
    }

    val playlists = listOf(
        "Lo-fi",
        "Sons ambientes",
        "Foco profundo",
        "Minimalista",
        "Natureza"
    )

    var indiceAtual by remember {
        mutableStateOf(
            playlists.indexOf(playlistTitle)
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF282222))
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar", tint = Color.White)
                }

                Text(
                    playlistTitle,
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                IconButton(onClick = { }) {
                    Icon(Icons.Default.MoreVert, contentDescription = "Mais", tint = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .size(250.dp)
                    .clip(CircleShape)
                    .background(Color.DarkGray)
            ) {
                Image(
                    painter = painterResource(id = imagemPlaylist),
                    contentDescription = "Capa Álbum",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = descricaoMusica,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(24.dp))

            Slider(
                value = progresso,
                onValueChange = { novoValor ->
                    progresso = novoValor
                    mediaPlayer.seekTo((mediaPlayer.duration * novoValor).toInt())
                },
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = Color.White,
                    inactiveTrackColor = Color.Gray.copy(alpha = 0.5f)
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 48.dp)
                .background(Color(0xFF3E3737))
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(onClick = { }) {
                Text("⏮", color = Color.White, fontSize = 20.sp)
            }

            IconButton(onClick = {
                if (isPlaying) mediaPlayer.pause()
                else mediaPlayer.start()

                isPlaying = !isPlaying
            }) {
                Icon(
                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                    contentDescription = "Play",
                    tint = Color.Black
                )
            }

            IconButton(onClick = { }) {
                Text("⏭", color = Color.White, fontSize = 20.sp)
            }
        }
    }
}