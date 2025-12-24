package com.example.superheroapiusage.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [HeroEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class HeroDatabase : RoomDatabase() {
    abstract fun heroDao(): HeroDao
}
