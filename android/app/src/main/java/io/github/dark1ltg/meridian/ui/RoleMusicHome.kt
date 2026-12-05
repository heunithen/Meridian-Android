package io.github.dark1ltg.meridian.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.dark1ltg.meridian.ui.theme.Cream
import io.github.dark1ltg.meridian.ui.theme.Ink
import io.github.dark1ltg.meridian.ui.theme.Mute
import io.github.dark1ltg.meridian.ui.theme.Orange

private data class RoleMusicCategory(
    val id: String,
    val title: String,
    val description: String,
    val x: Float,
    val y: Float,
    val symbol: String,
)

private val roleMusicCategories = listOf(
    RoleMusicCategory("exploration", "Exploración", "Viajes, descubrimientos y lugares desconocidos", 0.66f, 0.38f, "✦"),
    RoleMusicCategory("mystery", "Misterio y tensión", "Secretos, investigación, suspense y terror", 0.18f, 0.22f, "◌"),
    RoleMusicCategory("social", "Social y cotidiano", "Tabernas, conversaciones y vida diaria", 0.76f, 0.48f, "◇"),
    RoleMusicCategory("combat", "Combate y peligro", "Enfrentamientos, persecuciones y amenazas", 0.28f, 0.88f, "⚔"),
    RoleMusicCategory("epic", "Épico y emocional", "Revelaciones, sacrificios y grandes momentos", 0.84f, 0.78f, "✧"),
)

/**
 * RPG-focused home screen. The five fixed presets steer Meridian's existing
 * valence/energy context lens; no free-text prompt or manual track picking is needed.
 */
@Composable
internal fun RoleMusicHome(
    ui: UiState,
    onSelectCategory: (String, Float, Float, Float) -> Unit,
    onPlayContext: () -> Unit,
    onOpenPlayer: () -> Unit,
    onTogglePlay: () -> Unit,
    onSkip: () -> Unit,
    onPrevious: () -> Unit,
    onMenu: () -> Unit,
    onSearch: () -> Unit,
    onTab: (AppTab) -> Unit,
    onAddFolder: () -> Unit,
    onIndexAll: () -> Unit,
    onAnalyze: () -> Unit,
) {
    var selected by remember { mutableStateOf<String?>(null) }
    val snap = ui.snapshot
    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFF080B18))
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        Row(
            Modifier.fillMaxWidth().padding(start = 20.dp, end = 8.dp, top = 8.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1f)) {
                Text("AMBIENTACIÓN", color = Orange, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Text("Música para tu aventura", color = Cream, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
            }
            IconButton(onClick = onSearch) {
                Icon(Icons.Outlined.Search, contentDescription = "Buscar en biblioteca", tint = Cream)
            }
            IconButton(onClick = onMenu) {
                Icon(Icons.Outlined.Settings, contentDescription = "Biblioteca y ajustes", tint = Cream)
            }
        }
        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text("ELIGE LA AMBIENTACIÓN", color = Mute, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
            roleMusicCategories.forEach { category ->
                val active = selected == category.id
                Card(
                    modifier = Modifier.fillMaxWidth().clickable {
                        selected = category.id
                        onSelectCategory(category.id, category.x, category.y, 0.24f)
                        onPlayContext()
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (active) Color(0xFF352747) else Color(0xFF151B2D),
                    ),
                    border = if (active) androidx.compose.foundation.BorderStroke(1.dp, Orange) else null,
                ) {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(category.symbol, color = Orange, fontSize = 27.sp, modifier = Modifier.size(42.dp))
                        Column(Modifier.weight(1f)) {
                            Text(category.title, color = Cream, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                            Text(category.description, color = Mute, fontSize = 12.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                        }
                        if (active) {
                            Text("ACTIVA", color = Orange, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF101728)),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("TU BIBLIOTECA", color = Cream, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    Text(
                        if (snap.trackCount > 0) "${snap.trackCount} canciones disponibles" else "Añade tu música local para empezar",
                        color = Mute,
                        fontSize = 12.sp,
                    )
                    if (snap.trackCount == 0) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = onAddFolder, modifier = Modifier.weight(1f)) {
                                Icon(Icons.Outlined.FolderOpen, contentDescription = null, modifier = Modifier.size(16.dp))
                                Text("Añadir carpeta", maxLines = 1)
                            }
                            OutlinedButton(onClick = onIndexAll, modifier = Modifier.weight(1f)) {
                                Text("Buscar música", maxLines = 1)
                            }
                        }
                    } else {
                        OutlinedButton(
                            onClick = onAnalyze,
                            enabled = !ui.busy && !ui.job.running,
                            modifier = Modifier.fillMaxWidth(),
                        ) { Text(if (ui.busy || ui.job.running) "Analizando biblioteca…" else "Analizar / actualizar música") }
                    }
                }
            }
            Spacer(Modifier.height(4.dp))
        }
        MiniPlayer(
            track = snap.current,
            playing = ui.playing,
            onOpen = onOpenPlayer,
            onToggle = onTogglePlay,
            onSkip = onSkip,
            onPrevious = onPrevious,
        )
        Button(
            onClick = onPlayContext,
            enabled = !ui.busy && !ui.job.running && snap.trackCount > 0,
            colors = ButtonDefaults.buttonColors(containerColor = Orange, contentColor = Color.White),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp).height(48.dp),
            shape = RoundedCornerShape(24.dp),
        ) {
            Text("REPRODUCIR AMBIENTACIÓN", fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp)
        }
        BottomNav(AppTab.Map, onTab)
    }
}
