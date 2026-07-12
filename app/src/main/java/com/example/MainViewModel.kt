package com.example

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

class MainViewModel : ViewModel() {

    private val _projectDetails = MutableStateFlow(ProjectDetails())
    val projectDetails: StateFlow<ProjectDetails> = _projectDetails.asStateFlow()

    private val _visualBible = MutableStateFlow<VisualBible?>(null)
    val visualBible: StateFlow<VisualBible?> = _visualBible.asStateFlow()

    private val _characters = MutableStateFlow<List<CharacterAsset>>(emptyList())
    val characters: StateFlow<List<CharacterAsset>> = _characters.asStateFlow()

    private val _locations = MutableStateFlow<List<LocationAsset>>(emptyList())
    val locations: StateFlow<List<LocationAsset>> = _locations.asStateFlow()

    private val _props = MutableStateFlow<List<PropAsset>>(emptyList())
    val props: StateFlow<List<PropAsset>> = _props.asStateFlow()

    private val _shots = MutableStateFlow<List<Shot>>(emptyList())
    val shots: StateFlow<List<Shot>> = _shots.asStateFlow()

    private val _isAnalyzingScript = MutableStateFlow(false)
    val isAnalyzingScript: StateFlow<Boolean> = _isAnalyzingScript.asStateFlow()

    private val _isGeneratingStoryboard = MutableStateFlow(false)
    val isGeneratingStoryboard: StateFlow<Boolean> = _isGeneratingStoryboard.asStateFlow()

    fun updateProjectDetails(details: ProjectDetails) {
        _projectDetails.value = details
    }

    fun analyzeScriptAndCreateAssets() {
        viewModelScope.launch {
            _isAnalyzingScript.value = true
            // Simulate deep analysis
            delay(2000)
            
            _visualBible.value = VisualBible(
                mainTheme = "Conflict and Resolution",
                mood = "Dark, Tense, Atmospheric",
                structure = "3-Act Structure",
                visualMotifs = "Shadows, Neon lights, Reflections",
                era = _projectDetails.value.eraAndLocation,
                colorPalette = "Teal and Orange contrast, Deep blacks",
                lighting = "High contrast, Chiaroscuro",
                materials = "Wet asphalt, Leather, Metal",
                environmentStyle = _projectDetails.value.visualStyle,
                characterDesign = "Gritty, Realistic proportions",
                cameraLanguage = "Handheld for action, slow push-ins for dialogue",
                rules = "1. No extreme wide lenses. 2. Always keep the protagonist in frame center."
            )

            // Mock Data Generation
            _characters.value = listOf(
                CharacterAsset(
                    id = UUID.randomUUID().toString(),
                    name = "Anna",
                    role = "Protagonist",
                    age = "28",
                    traits = "Determined, Silent, Observant",
                    arc = "From victim to master of her fate",
                    scenes = listOf("1", "2", "5"),
                    appearance = "Tall, athletic build, short dark hair",
                    clothing = "Dark leather jacket, combat boots",
                    colorCode = "Red accents",
                    masterPrompt = "Portrait of Anna, 28 years old, short dark hair, wearing dark leather jacket, determined expression, cinematic lighting, highly detailed, 8k, photorealistic"
                )
            )

            _locations.value = listOf(
                LocationAsset(
                    id = UUID.randomUUID().toString(),
                    name = "Abandoned Warehouse",
                    timeOfDay = "NIGHT",
                    scenes = listOf("1", "2"),
                    architecture = "Industrial, rusted pillars, broken windows",
                    lighting = "Moonlight through skylights, harsh shadows",
                    masterPrompt = "Abandoned industrial warehouse interior at night, moonlight streaming through broken skylights, rusted pillars, wet concrete floor, cinematic, dramatic lighting"
                )
            )

            _props.value = listOf(
                PropAsset(
                    id = UUID.randomUUID().toString(),
                    name = "Antique Pocket Watch",
                    significance = "Family heirloom, key to the vault",
                    masterPrompt = "Close up of an ornate silver antique pocket watch, intricate gears visible, glowing faintly, photorealistic, macro photography"
                )
            )

            _isAnalyzingScript.value = false
        }
    }

    fun approveCharacter(id: String) {
        _characters.value = _characters.value.map {
            if (it.id == id) it.copy(status = AssetStatus.APPROVED) else it
        }
    }

    fun approveLocation(id: String) {
        _locations.value = _locations.value.map {
            if (it.id == id) it.copy(status = AssetStatus.APPROVED) else it
        }
    }

    fun approveProp(id: String) {
        _props.value = _props.value.map {
            if (it.id == id) it.copy(status = AssetStatus.APPROVED) else it
        }
    }

    fun generateStoryboard() {
        viewModelScope.launch {
            _isGeneratingStoryboard.value = true
            delay(2000)

            _shots.value = listOf(
                Shot(
                    sceneId = "1",
                    shotId = "1.1",
                    duration = "00:05",
                    shotType = "Wide Shot (WS)",
                    cameraAngle = "Low Angle",
                    action = "Anna walks into the abandoned warehouse.",
                    dialogue = "",
                    imagePrompt = "Wide shot, low angle. Anna (28 years old, short dark hair, wearing dark leather jacket) walking into an abandoned industrial warehouse at night. Moonlight streaming through broken skylights. Cinematic, 8k.",
                    charactersInShot = listOf("Anna")
                ),
                Shot(
                    sceneId = "1",
                    shotId = "1.2",
                    duration = "00:03",
                    shotType = "Medium Close-up (MCU)",
                    cameraAngle = "Eye Level",
                    action = "Anna looks around, eyes darting in the shadows.",
                    dialogue = "Who's there?",
                    imagePrompt = "Medium close-up, eye level. Anna (28 years old, short dark hair, dark leather jacket) looking around with a determined expression. Dark shadows in the background. Cinematic lighting, photorealistic.",
                    charactersInShot = listOf("Anna")
                ),
                Shot(
                    sceneId = "1",
                    shotId = "1.3",
                    duration = "00:04",
                    shotType = "Extreme Close-up (ECU)",
                    cameraAngle = "High Angle",
                    action = "Anna takes out the antique pocket watch.",
                    dialogue = "",
                    imagePrompt = "Extreme close-up, high angle. Ornate silver antique pocket watch held in a hand. Intricate gears visible. Cinematic, macro photography.",
                    charactersInShot = listOf()
                )
            )
            _isGeneratingStoryboard.value = false
        }
    }
}
