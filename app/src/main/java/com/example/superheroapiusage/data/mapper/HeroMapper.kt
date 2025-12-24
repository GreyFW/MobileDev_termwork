package com.example.superheroapiusage.data.mapper

import com.example.superheroapiusage.data.local.HeroEntity
import com.example.superheroapiusage.data.model.Hero

fun Hero.toEntity(): HeroEntity = HeroEntity(
    id = id,
    name = name,

    // Powerstats
    intelligence = powerstats.intelligence,
    strength = powerstats.strength,
    speed = powerstats.speed,
    durability = powerstats.durability,
    power = powerstats.power,
    combat = powerstats.combat,

    // Biography
    fullName = biography.fullName,
    alterEgos = biography.alterEgos,
    aliases = biography.aliases,
    placeOfBirth = biography.placeOfBirth,
    firstAppearance = biography.firstAppearance,
    publisher = biography.publisher,
    alignment = biography.alignment,

    // Appearance
    gender = appearance.gender,
    race = appearance.race,
    height = appearance.height,
    weight = appearance.weight,
    eyeColor = appearance.eyeColor,
    hairColor = appearance.hairColor,

    // Work
    occupation = work.occupation,
    base = work.base,

    // Connections
    groupAffiliation = connections.groupAffiliation,
    relatives = connections.relatives,

    // Image
    imageUrl = image.url
)
