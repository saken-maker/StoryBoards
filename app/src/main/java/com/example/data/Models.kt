package com.example.data

data class ProjectDetails(
    val title: String = "",
    val genre: String = "",
    val audience: String = "",
    val duration: String = "",
    val aspectRatio: String = "16:9",
    val visualStyle: String = "Cinematic Realism",
    val detailLevel: String = "",
    val language: String = "",
    val eraAndLocation: String = "",
    val scriptText: String = ""
)

data class VisualBible(
    val mainTheme: String = "",
    val mood: String = "",
    val structure: String = "",
    val visualMotifs: String = "",
    val era: String = "",
    val colorPalette: String = "",
    val lighting: String = "",
    val materials: String = "",
    val environmentStyle: String = "",
    val characterDesign: String = "",
    val cameraLanguage: String = "",
    val rules: String = ""
)

enum class AssetStatus {
    DRAFT, APPROVED
}

data class CharacterAsset(
    val id: String,
    val name: String,
    val role: String,
    val age: String,
    val traits: String,
    val arc: String,
    val scenes: List<String>,
    val appearance: String,
    val clothing: String,
    val colorCode: String,
    val masterPrompt: String,
    val status: AssetStatus = AssetStatus.DRAFT
)

data class LocationAsset(
    val id: String,
    val name: String,
    val timeOfDay: String,
    val scenes: List<String>,
    val architecture: String,
    val lighting: String,
    val masterPrompt: String,
    val status: AssetStatus = AssetStatus.DRAFT
)

data class PropAsset(
    val id: String,
    val name: String,
    val significance: String,
    val masterPrompt: String,
    val status: AssetStatus = AssetStatus.DRAFT
)

data class Shot(
    val sceneId: String,
    val shotId: String,
    val duration: String,
    val shotType: String,
    val cameraAngle: String,
    val action: String,
    val dialogue: String,
    val imagePrompt: String,
    val charactersInShot: List<String>
)
