package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.MainViewModel
import com.example.data.Shot

@Composable
fun StoryboardScreen(viewModel: MainViewModel) {
    val shots by viewModel.shots.collectAsState()
    val isGenerating by viewModel.isGeneratingStoryboard.collectAsState()

    if (isGenerating) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator()
                Spacer(modifier = Modifier.height(16.dp))
                Text("Генерация Shot List и промптов...")
            }
        }
        return
    }

    if (shots.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Нет данных раскадровки. Вернитесь назад и нажмите CREATE STORYBOARD.")
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Storyboard Grid", style = MaterialTheme.typography.titleLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { /* Export PDF */ }) { Text("Export PDF") }
                OutlinedButton(onClick = { /* Export JSON */ }) { Text("Export JSON") }
            }
        }
        
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("SCRIPT COVERAGE", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(progress = { 0.85f }, modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(8.dp))
                Text("Покрыто 85% сценария. Пропущены реплики в сцене 5. Нарушена визуальная непрерывность (отсутствует референс для 'Old Car').", style = MaterialTheme.typography.bodySmall)
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 300.dp),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(shots) { shot ->
                ShotCard(shot)
            }
        }
    }
}

@Composable
fun ShotCard(shot: Shot) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            // Placeholder for the generated image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Text("Image Placeholder\n(Generate)", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Sc: ${shot.sceneId} | Sh: ${shot.shotId}", fontWeight = FontWeight.Bold)
                    Text(shot.duration)
                }
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(shot.shotType + " - " + shot.cameraAngle, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(shot.action, style = MaterialTheme.typography.bodyMedium)
                
                if (shot.dialogue.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("\"${shot.dialogue}\"", style = MaterialTheme.typography.bodyMedium, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                Text("Prompt:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                Text(shot.imagePrompt, style = MaterialTheme.typography.bodySmall)
                
                Spacer(modifier = Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { /* Generate Image */ }, modifier = Modifier.weight(1f)) {
                        Text("Generate Image")
                    }
                }
            }
        }
    }
}
