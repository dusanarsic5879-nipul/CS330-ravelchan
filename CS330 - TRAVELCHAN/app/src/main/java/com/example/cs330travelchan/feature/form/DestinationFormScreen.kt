package com.example.cs330travelchan.feature.form

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cs330travelchan.R
import com.example.cs330travelchan.core.data.TravelRepositoryMemory
import com.example.cs330travelchan.core.model.Destination
import com.example.cs330travelchan.ui.components.TopBar


@Composable
fun DestinationFormScreen(
    destinationId: Int?, //null=novi unosm !=null= izmena destinacije
    onDone:()->Unit
){
    val existing=destinationId?.let{TravelRepositoryMemory.getDestinationById(it)}

    var title by remember{ mutableStateOf(existing?.title?:"") }
    var type by remember{ mutableStateOf(existing?.type?:"") }
    var adress by remember{ mutableStateOf(existing?.address?:"") }
    var price by remember{ mutableStateOf(existing?.price?.toString()?:"500") }
    var bed by remember{ mutableStateOf(existing?.bed?.toString()?:"2") }
    var bath by remember{ mutableStateOf(existing?.bath?.toString()?:"1") }
    var size by remember{ mutableStateOf(existing?.size?.toString()?:"100") }
    var isGarage by remember{ mutableStateOf(existing?.isGarage?:false) }
    var description by remember{ mutableStateOf(existing?.description?:"") }
    var selectedCategoryId by remember{ mutableStateOf(existing?.categoryId?:1) }

}