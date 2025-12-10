package com.example.projecttemplate.data.local.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.projecttemplate.data.local.room.converter.Converters
import com.example.projecttemplate.data.local.room.dao.PostDao
import com.example.projecttemplate.data.local.room.dao.StoryDao
import com.example.projecttemplate.data.local.room.entity.PostEntity
import com.example.projecttemplate.data.local.room.entity.StoryEntity

@Database(
    entities =
        [
            StoryEntity::class,
            PostEntity::class
        ],
    version = 4,
    exportSchema = false
)

@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase(){
    abstract fun storyDao(): StoryDao
    abstract fun postDao(): PostDao
}