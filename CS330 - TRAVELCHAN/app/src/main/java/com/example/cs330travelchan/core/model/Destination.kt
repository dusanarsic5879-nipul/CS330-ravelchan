package com.example.cs330travelchan.core.model

data class Destination
    (
    val type: String,
    val title:String,
    val address: String,
    val pickPath:String,
    val price: Int,
    val bed: Int,
    val bath:Int,
    val size: Int,
    val isGarage:Boolean,
    val score: Double,
    val description: String

)