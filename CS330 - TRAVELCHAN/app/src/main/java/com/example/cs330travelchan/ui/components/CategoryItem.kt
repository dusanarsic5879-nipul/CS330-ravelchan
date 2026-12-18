package com.example.cs330travelchan.ui.components

import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cs330travelchan.R


@Composable
fun CategoryItem(
    icon: Int,
    title: String,
    isSelected:Boolean=false,
    onClick:()->Unit={},
    modifier: Modifier=Modifier
)
{
   Column(
       modifier = Modifier.clickable { onClick() },
       horizontalAlignment = Alignment.CenterHorizontally
   ) {
       Box(
           modifier= Modifier
               .size(45.dp)
               .clip(RoundedCornerShape(30.dp))
               .background(if (isSelected)colorResource(R.color.blue) else colorResource(R.color.white))
               .border(
                   width = if(isSelected) 2.dp else 0.dp,
                   color=if(isSelected) colorResource(R.color.black) else Color.Transparent,
                   shape= RoundedCornerShape(30.dp)
               ),
           contentAlignment = Alignment.Center
       ){
           Image(
               painter = painterResource(icon),
               contentDescription = null,
               modifier = Modifier.size(20.dp)
           )
       }
       Spacer(Modifier.height(8.dp))
       Text(
           text=title,
           color= if(isSelected) colorResource(R.color.blue) else colorResource(R.color.black),
           fontSize = 10.sp,
           fontWeight = FontWeight.Bold,
           textAlign = TextAlign.Center,
           maxLines = 1,
           overflow = TextOverflow.Ellipsis
       )

   }
}

@Preview
@Composable
fun CategoryItemPreview()
{
    CategoryItem(
        icon=R.drawable.ic_launcher_background,
        title="Sample Category"
    )
}