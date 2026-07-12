package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.MainViewModel
import com.example.data.*

@Composable
fun AssetsScreen(viewModel: MainViewModel, onNavigateToStoryboard: () -> Unit) {
    val visualBible by viewModel.visualBible.collectAsState()
    val characters by viewModel.characters.collectAsState()
    val locations by viewModel.locations.collectAsState()
    val props by viewModel.props.collectAsState()

    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Characters", "Locations", "Props", "Visual Bible")

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        Box(modifier = Modifier.weight(1f).padding(16.dp)) {
            when (selectedTab) {
                0 -> CharactersList(characters, onApprove = { viewModel.approveCharacter(it) })
                1 -> LocationsList(locations, onApprove = { viewModel.approveLocation(it) })
                2 -> PropsList(props, onApprove = { viewModel.approveProp(it) })
                3 -> VisualBibleView(visualBible)
            }
        }

        Surface(tonalElevation = 4.dp) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Утверждено: ${characters.count { it.status == AssetStatus.APPROVED }}/${characters.size} персонажей",
                    style = MaterialTheme.typography.bodyMedium
                )
                Button(
                    onClick = {
                        viewModel.generateStoryboard()
                        onNavigateToStoryboard()
                    },
                    // Allow navigation if at least some assets exist
                    enabled = characters.isNotEmpty() || locations.isNotEmpty()
                ) {
                    Text("CREATE STORYBOARD")
                }
            }
        }
    }
}

@Composable
fun CharactersList(characters: List<CharacterAsset>, onApprove: (String) -> Unit) {
    if (characters.isEmpty()) {
        Text("Анализ сценария еще не завершен или персонажи не найдены.")
        return
    }
    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        items(characters) { character ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(character.name, style = MaterialTheme.typography.titleLarge)
                        Badge(containerColor = if (character.status == AssetStatus.APPROVED) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant) {
                            Text(character.status.name)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Роль: ${character.role}", fontWeight = FontWeight.Bold)
                    Text("Возраст: ${character.age}")
                    Text("Сцены: ${character.scenes.joinToString()}")
                    Text("Внешность: ${character.appearance}")
                    Text("Одежда: ${character.clothing}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Master Prompt:", fontWeight = FontWeight.Bold)
                    Text(character.masterPrompt, style = MaterialTheme.typography.bodySmall)

                    Spacer(modifier = Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (character.status != AssetStatus.APPROVED) {
                            Button(onClick = { onApprove(character.id) }) {
                                Text("Approve")
                            }
                        }
                        OutlinedButton(onClick = { /* TODO */ }) {
                            Text("Edit")
                        }
                        OutlinedButton(onClick = { /* TODO */ }) {
                            Text("Regenerate")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LocationsList(locations: List<LocationAsset>, onApprove: (String) -> Unit) {
    if (locations.isEmpty()) {
        Text("Локации не найдены.")
        return
    }
    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        items(locations) { location ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(location.name, style = MaterialTheme.typography.titleLarge)
                        Badge(containerColor = if (location.status == AssetStatus.APPROVED) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant) {
                            Text(location.status.name)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Время суток: ${location.timeOfDay}")
                    Text("Освещение: ${location.lighting}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Master Prompt:", fontWeight = FontWeight.Bold)
                    Text(location.masterPrompt, style = MaterialTheme.typography.bodySmall)

                    Spacer(modifier = Modifier.height(16.dp))
                    if (location.status != AssetStatus.APPROVED) {
                        Button(onClick = { onApprove(location.id) }) {
                            Text("Approve")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PropsList(props: List<PropAsset>, onApprove: (String) -> Unit) {
    if (props.isEmpty()) {
        Text("Предметы не найдены.")
        return
    }
    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        items(props) { prop ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(prop.name, style = MaterialTheme.typography.titleLarge)
                        Badge(containerColor = if (prop.status == AssetStatus.APPROVED) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant) {
                            Text(prop.status.name)
                        }
                    }
                    Text("Значение: ${prop.significance}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Master Prompt:", fontWeight = FontWeight.Bold)
                    Text(prop.masterPrompt, style = MaterialTheme.typography.bodySmall)
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    if (prop.status != AssetStatus.APPROVED) {
                        Button(onClick = { onApprove(prop.id) }) {
                            Text("Approve")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun VisualBibleView(visualBible: VisualBible?) {
    if (visualBible == null) {
        Text("Ожидание анализа...")
        return
    }
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Text("Visual Bible", style = MaterialTheme.typography.headlineMedium) }
        item { Text("Theme: ${visualBible.mainTheme}") }
        item { Text("Mood: ${visualBible.mood}") }
        item { Text("Color Palette: ${visualBible.colorPalette}") }
        item { Text("Lighting: ${visualBible.lighting}") }
        item { Text("Camera Language: ${visualBible.cameraLanguage}") }
        item { Text("Rules: ${visualBible.rules}", fontWeight = FontWeight.Bold) }
    }
}
