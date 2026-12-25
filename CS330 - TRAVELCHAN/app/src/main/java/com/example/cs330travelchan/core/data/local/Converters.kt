package com.example.cs330travelchan.core.data.local

import androidx.room.TypeConverter
import com.example.cs330travelchan.core.model.UserRole

class Converters {
    @TypeConverter
    fun fromUserRole(role:UserRole):String=role.name
    @TypeConverter
    fun toUserRole(value:String):UserRole=UserRole.valueOf(value)
}