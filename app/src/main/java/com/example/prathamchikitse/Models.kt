package com.example.prathamchikitse

data class Emergency(
    val id: Int,
    val titleEn: String,
    val titleKn: String,
    val steps: List<String>,
    val dos: List<String>,
    val donts: List<String>
)

data class Hospital(
    val name: String,
    val type: String,
    val distance: String,
    val phone: String
)
