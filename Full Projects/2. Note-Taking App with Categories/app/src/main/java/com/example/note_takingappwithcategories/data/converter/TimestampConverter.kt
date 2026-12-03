package com.example.note_takingappwithcategories.data.converter

import androidx.room.TypeConverter
import java.time.Instant

class TimestampConverter {
    @TypeConverter
    fun instantToLong(instant: Instant?) = instant?.toEpochMilli()

    @TypeConverter
    fun longToInstant(value: Long?) = value?.let { Instant.ofEpochMilli(it) }
}