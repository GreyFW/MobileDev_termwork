package com.example.superheroapiusage.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "heroes")
data class HeroEntity(
    @PrimaryKey val id: String,
    val name: String,

    // Powerstats
    val intelligence: String,
    val strength: String,
    val speed: String,
    val durability: String,
    val power: String,
    val combat: String,

    // Biography
    val fullName: String,
    val alterEgos: String?,
    val aliases: List<String>,
    val placeOfBirth: String,
    val firstAppearance: String,
    val publisher: String,
    val alignment: String,

    // Appearance
    val gender: String,
    val race: String?,
    val height: List<String>,
    val weight: List<String>,
    val eyeColor: String,
    val hairColor: String,

    // Work
    val occupation: String,
    val base: String,

    // Connections
    val groupAffiliation: String,
    val relatives: String,

    // Image
    val imageUrl: String
)
