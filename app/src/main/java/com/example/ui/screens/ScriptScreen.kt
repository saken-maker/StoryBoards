package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.MainViewModel
import com.example.data.ProjectDetails

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScriptScreen(viewModel: MainViewModel, onNavigateToAssets: () -> Unit) {
    val projectDetails by viewModel.projectDetails.collectAsState()
    val isAnalyzing by viewModel.isAnalyzingScript.collectAsState()

    val styles = listOf(
        "Cinematic Realism", "Pixar-inspired 3D", "Stylized 3D Animation",
        "Dark Fantasy", "Science Fiction", "Anime", "Children's Illustration",
        "Architectural Visualization", "Commercial Advertising", "Custom Style"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Настройки проекта", style = MaterialTheme.typography.titleLarge)
        
        OutlinedTextField(
            value = projectDetails.title,
            onValueChange = { viewModel.updateProjectDetails(projectDetails.copy(title = it)) },
            label = { Text("Название проекта") },
            modifier = Modifier.fillMaxWidth()
        )

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = projectDetails.genre,
                onValueChange = { viewModel.updateProjectDetails(projectDetails.copy(genre = it)) },
                label = { Text("Жанр") },
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = projectDetails.audience,
                onValueChange = { viewModel.updateProjectDetails(projectDetails.copy(audience = it)) },
                label = { Text("Целевая аудитория") },
                modifier = Modifier.weight(1f)
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = projectDetails.duration,
                onValueChange = { viewModel.updateProjectDetails(projectDetails.copy(duration = it)) },
                label = { Text("Продолжительность") },
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = projectDetails.aspectRatio,
                onValueChange = { viewModel.updateProjectDetails(projectDetails.copy(aspectRatio = it)) },
                label = { Text("Формат (16:9, 9:16...)") },
                modifier = Modifier.weight(1f)
            )
        }

        OutlinedTextField(
            value = projectDetails.eraAndLocation,
            onValueChange = { viewModel.updateProjectDetails(projectDetails.copy(eraAndLocation = it)) },
            label = { Text("Эпоха и место действия") },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Визуальный стиль", style = MaterialTheme.typography.titleMedium)
        var expanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = projectDetails.visualStyle,
                onValueChange = {},
                readOnly = true,
                label = { Text("Выберите стиль") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                styles.forEach { selectionOption ->
                    DropdownMenuItem(
                        text = { Text(selectionOption) },
                        onClick = {
                            viewModel.updateProjectDetails(projectDetails.copy(visualStyle = selectionOption))
                            expanded = false
                        }
                    )
                }
            }
        }

        Text("Полный текст истории", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = projectDetails.scriptText,
            onValueChange = { viewModel.updateProjectDetails(projectDetails.copy(scriptText = it)) },
            label = { Text("Вставьте полный сценарий или историю...") },
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            maxLines = 100
        )

        Button(
            onClick = {
                viewModel.analyzeScriptAndCreateAssets()
                onNavigateToAssets()
            },
            modifier = Modifier.align(Alignment.End).padding(top = 16.dp),
            enabled = !isAnalyzing
        ) {
            if (isAnalyzing) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary)
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text("ПРОАНАЛИЗИРОВАТЬ И СОЗДАТЬ ASSETS")
        }
    }
}
