package com.example.cs330travelchan.feature.detail

import android.app.AlertDialog
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cs330travelchan.R
import androidx.compose.runtime.Composable
import com.example.cs330travelchan.core.data.TravelRepositoryMemory
import com.example.cs330travelchan.core.model.TripNote
import com.example.cs330travelchan.ui.components.MetaChip
import com.example.cs330travelchan.ui.components.TopBar
import com.example.cs330travelchan.util.getDrawableId
import kotlin.math.sin

@Composable
fun DestinationDetailScreen(
    destinationId:Int,
    onBack:()->Unit,
    onEditDestination:(Int)->Unit
){
    val destination= TravelRepositoryMemory.getDestinationById(destinationId)
    //pratimo beleske
    val notes=TravelRepositoryMemory.tripNotes.filter { it.destinationId==destinationId }
    //stamke za dijalog
    var showNoteDialog by remember { mutableStateOf(false) }
    var editingNote by remember { mutableStateOf<TripNote?>(null) }

    if(destination==null){
        Box(Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center){
            Text("Destination not found")
        }
        return
    }
    val drawableId= getDrawableId(destination.pickPath).let {if(it !=0) it else R.drawable.pic_1}

    LazyColumn(
        modifier=Modifier
            .fillMaxSize()
            .background(colorResource(R.color.lightGrey)),
        contentPadding = PaddingValues(32.dp)
    ) {
        item{ TopBar(title=destination.title, onBack=onBack) }

        //slika i osnovni podaci
        item{
            Column(
                modifier=Modifier
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White)
                    .padding(16.dp)
            ){
                Image(
                    painter = painterResource(drawableId),
                    contentDescription = destination.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier=Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Text("${destination.title}* ${destination.type}", fontSize=20.sp, fontWeight = FontWeight.Bold)
                    Text("$${destination.price}", fontSize = 18.sp, fontWeight = FontWeight.Bold, color= colorResource(R.color.blue))
                }
                Text(destination.address, color= colorResource(R.color.grey), fontSize = 14.sp)
                Spacer(Modifier.height(8.dp))
                Text(destination.description, fontSize = 14.sp)
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                    MetaChip(R.drawable.bed, "${destination.bed}Bed")
                    MetaChip(R.drawable.bath, "${destination.bath}Bath")
                    MetaChip(R.drawable.garage, "${destination.isGarage}Garage")
                    MetaChip(R.drawable.size, "${destination.size}m2")
                }
                Spacer(Modifier.height(16.dp))
                //dugmad za izmenu
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)){
                    Button(
                        onClick = {onEditDestination(destination.id)},
                        modifier=Modifier.weight(1f),
                        colors=ButtonDefaults.buttonColors(containerColor = colorResource(R.color.blue))
                    ){
                        Icon(Icons.Default.Edit, contentDescription = null, modifier=Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Edit", color = Color.White)
                    }
                    Button(
                        onClick = {
                            TravelRepositoryMemory.deleteDestination(destinationId)
                            onBack()
                        },
                        modifier=Modifier.weight(1f),
                        colors=ButtonDefaults.buttonColors(containerColor = Color.Red)
                    ){
                        Icon(Icons.Default.Delete, contentDescription = null,modifier=Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Delete",color=Color.Red)
                    }
                }
            }
        }
        //zaglavlje za beleske
        item{
            Row(
                modifier=Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text("NOTES*(${notes.size})", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Button(
                    onClick = {
                        editingNote=null
                        showNoteDialog=true
                    },
                    colors=ButtonDefaults.buttonColors(containerColor = colorResource(R.color.blue))
                ){
                    Icon(Icons.Default.Add, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text("Add notes",color=Color.White)
                }
            }
        }
        //lista povezanih beleski
        if(notes.isEmpty()){
            item{
                Text("No Notes",
                    modifier=Modifier.padding(horizontal = 16.dp),
                    color = colorResource(R.color.grey)
                )
            }
        } else{
            items(notes,key={it.id}){ note->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    colors=CardDefaults.cardColors(containerColor = Color.White),
                    shape= RoundedCornerShape(16.dp)
                ){
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Column(modifier=Modifier.weight(1f)){
                            Text("${note.title}(${note.month})", fontWeight =FontWeight.Bold, fontSize = 16.sp )
                            Spacer(Modifier.height(4.dp))
                            Text(note.content, fontSize = 14.sp, color=Color.DarkGray)

                        }
                        //izmena beleske
                        IconButton(onClick = {
                            editingNote=note
                            showNoteDialog=true
                        }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit", tint= colorResource(R.color.blue))

                        }
                        //brisanje
                        IconButton(onClick = {
                            TravelRepositoryMemory.deleteTripNote(note.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint=Color.Red)

                        }
                    }
                }
            }
        }
    }
    //dijalog za unos
    if(showNoteDialog){
        TripNoteDialog(
            existingNote=editingNote,
            onDismiss={showNoteDialog=false},
            onSave={month,title,content->
                if(editingNote==null){
                    TravelRepositoryMemory.addTripNote(destinationId,month,title,content)

                }else{
                    TravelRepositoryMemory.updateTripNote(
                        editingNote!!.copy(month=month, title=title, content = content)
                    )
                }
                showNoteDialog=false
            }
        )
    }
}

@Composable
private fun TripNoteDialog(
    existingNote:TripNote?,
    onDismiss:()->Unit,
    onSave:(month:String,title:String,content:String)->Unit
){
    var title by remember { mutableStateOf(existingNote?.title?:"") }
    var month by remember { mutableStateOf(existingNote?.month?:"Jul") }
    var content by remember { mutableStateOf(existingNote?.content?:"") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title={Text(if(existingNote==null)"New" else "edit") },
        text={
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)){
                OutlinedTextField(
                    value = title,
                    onValueChange = {title=it},
                    label={Text("Name")},
                    singleLine = true
                )
                OutlinedTextField(
                    value=month,
                    onValueChange = {month=it},
                    label={Text("Month")},
                    singleLine = true
                )
                OutlinedTextField(
                    value=content,
                    onValueChange = {content=it},
                    label={Text("")},
                    minLines = 2

                )
            }
        },
        confirmButton = {
            Button(onClick = {
                if (title.isNotBlank()){
                    onSave(month.ifBlank { "Januar" },title,content)
                }
            }
            ){
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )

}