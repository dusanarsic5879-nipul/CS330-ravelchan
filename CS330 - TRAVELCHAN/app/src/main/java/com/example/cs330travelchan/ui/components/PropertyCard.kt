package com.example.cs330travelchan.ui.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cs330travelchan.R
import com.example.cs330travelchan.core.model.Destination
import com.example.cs330travelchan.util.getDrawableId

@Composable
fun PropertyCard(item:  Destination){
    val white= colorResource(id= R.color.white)
    val blue= colorResource(id= R.color.blue)
    val black= colorResource(id= R.color.black)
    val grey= colorResource(id=R.color.grey)

    Column(modifier= Modifier
        .padding(horizontal = 16.dp, vertical = 8.dp)
        .height(320.dp)
        .fillMaxWidth()
        .clip(RoundedCornerShape(30.dp))
        .background(white)
    ){
        Box {
            Image(
                painter = painterResource(getDrawableId(item.pickPath)), contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(white)
                    .height(233.dp)
                    .padding(12.dp)
                    .clip(RoundedCornerShape(30.dp)),
                contentScale = ContentScale.Crop
            )
            Text(
                text = "$${item.price}",
                color = colorResource(R.color.white),
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                modifier = Modifier
                    .padding(start = 28.dp, bottom = 28.dp)
                    .align(Alignment.BottomStart)
                    .clip(RoundedCornerShape(50.dp))
                    .background(blue)
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }
            Column(
                modifier= Modifier
                    .clip(RoundedCornerShape(30.dp))
                    .padding(horizontal = 16.dp)
            ){
                Spacer(Modifier.height(8.dp))
                Text(
                    text=item.title,
                    color = black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text=item.address,
                    color=grey,
                    fontSize = 13.sp
                )
                Spacer(Modifier.height(8.dp))
                Row(modifier= Modifier
                    .fillMaxWidth()
                    .padding(bottom=12.dp),
                    horizontalArrangement = Arrangement.Absolute.SpaceBetween
                ) {
                    MetaChip(R.drawable.bed,"${item.bed} Bed")
                    MetaChip(R.drawable.bath,"${item.bath} Bath")
                    MetaChip(R.drawable.garage, if(item.isGarage)" Garage for vehicles" else "NO Garage for vehicles")
                    MetaChip(R.drawable.size,"${item.size} m2")

                }
            }

    }
}

@Preview
@Composable
fun PropertyCardPreview(){
    val destination= Destination(
        type = "Japan",
        title = "Tokyo",
        address = "Montogramy Ginza",
        pickPath = "pic_2",
        price = 1000,
        bed = 1,
        bath = 2,
        size = 500,
        isGarage = false,
        score = 4.9,
        description = "Cuveni japanski grad"

    )
    PropertyCard(item = destination)
}