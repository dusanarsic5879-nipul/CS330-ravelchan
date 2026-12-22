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
import androidx.compose.ui.input.key.Key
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
    onBack:() ->Unit,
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
    var pickPath by remember { mutableStateOf(existing?.pickPath ?: "pic_1") }
    var showError by remember{ mutableStateOf(false) }

    val avalibleImages=listOf("pic_1","pic_2","pic_3","pic_4")

    Column(
        modifier=Modifier
            .fillMaxSize()
            .background(colorResource(R.color.lightGrey))
            .verticalScroll(rememberScrollState())
            .padding(bottom=32.dp)
    ){
        TopBar(
            title=if(existing==null)"New Destination" else "Change Destination",
            onBack=onBack
        )
        Column(
            modifier=Modifier
                .padding(horizontal = 16.dp)
                .background(Color.White, RoundedCornerShape(24.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = {title=it; showError=false},
                label={Text("Location name")},
                modifier=Modifier.fillMaxWidth(),
                singleLine=true
            )
            OutlinedTextField(
                value = type,
                onValueChange = {type=it; showError=false},
                label={Text("Region")},
                modifier=Modifier.fillMaxWidth(),
                singleLine=true
            )
            OutlinedTextField(
                value = adress,
                onValueChange = {adress=it; showError=false},
                label={Text("Adresa")},
                modifier=Modifier.fillMaxWidth(),
                singleLine=true
            )

            Text("Category place", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ){
                TravelRepositoryMemory.categories.forEach{cat->
                    FilterChip(
                        selected=selectedCategoryId==cat.id,
                        onClick = {selectedCategoryId=cat.id},
                        label = {Text(cat.name, fontSize = 11.sp)}
                    )
                }
            }

            Text("Place image", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Row(
                modifier=Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ){
                avalibleImages.forEach{img->
                    FilterChip(
                        selected=pickPath==img,
                        onClick = {pickPath=img},
                        label={Text(img)}
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
                OutlinedTextField(
                    value = price,
                    onValueChange = {price=it},
                    label={Text("Price($)")},
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number ),
                    modifier=Modifier.weight(1f),
                    singleLine=true
                )
                OutlinedTextField(
                    value = size,
                    onValueChange = {size=it},
                    label={Text("Size($)")},
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number ),
                    modifier=Modifier.weight(1f),
                    singleLine=true
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
                OutlinedTextField(
                    value = bed,
                    onValueChange = {bed=it},
                    label={Text("Rooms")},
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number ),
                    modifier=Modifier.weight(1f),
                    singleLine=true
                )
                OutlinedTextField(
                    value = bath,
                    onValueChange = {bath=it},
                    label={Text("Bathroom")},
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number ),
                    modifier=Modifier.weight(1f),
                    singleLine=true
                )
            }

            Row(
                modifier=Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text("Garage for vehicles", fontSize = 15.sp)
                Switch(checked=isGarage, onCheckedChange = {isGarage=it})
            }
            OutlinedTextField(
                value = description,
                onValueChange = {description=it},
                label={Text("description")},
                modifier=Modifier.fillMaxWidth(),
                minLines = 3
            )

            if(showError){
                Text(
                    text="Please input name and country",
                    color=Color.Red,
                    fontSize = 13.sp
                )
            }

            Button(
                onClick={
                    if(title.isBlank()||type.isBlank()){
                        showError=true
                        return@Button
                    }
                    val destObj=Destination(
                        id=existing?.id?:0,
                        categoryId = selectedCategoryId,
                        hostId = existing?.hostId ?:TravelRepositoryMemory.currentUser.id,
                        type=type.trim(),
                        title=title.trim(),
                        address=adress.trim().ifBlank{"Center"},
                        pickPath=pickPath,
                        price=price.toIntOrNull()?:500,
                        bed=bed.toIntOrNull()?:1,
                        bath=bath.toIntOrNull()?:1,
                        size=size.toIntOrNull()?:100,
                        isGarage=isGarage,
                        score=existing?.score ?: 4.8,
                        description=description.trim()
                    )
                    if(existing==null){
                        TravelRepositoryMemory.addDestination(destObj)
                    } else{
                        TravelRepositoryMemory.updateDestination(destObj)
                    }
                    onDone()
                },
                modifier=Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape= RoundedCornerShape(50.dp),
                colors=ButtonDefaults.buttonColors(containerColor = colorResource(R.color.blue))
            ){
                Text(
                    text=if(existing==null) "Save destination" else "Save changes",
                    color=Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

        }
    }

}