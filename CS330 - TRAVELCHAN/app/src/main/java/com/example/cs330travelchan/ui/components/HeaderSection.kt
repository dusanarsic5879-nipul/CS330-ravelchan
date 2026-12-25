package com.example.cs330travelchan.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cs330travelchan.R

@Composable
@Preview
fun HeaderSection(userName: String= "kojiro Tanne")
{
  Row(
    modifier= Modifier
    .padding(horizontal= 16.dp, vertical= 24.dp)
    .fillMaxWidth()
    .statusBarsPadding(),
    verticalAlignment = Alignment.CenterVertically

  )
  {
    Image(painter= painterResource(id= R.drawable.profilechan),
          contentDescription= null, modifier=Modifier
            .size(45.dp)
            .clip(CircleShape)
      )
    Column(modifier= Modifier
      .padding(start=8.dp)
      .weight(1f))
    {
      Text("Welcome", color=colorResource(R.color.teal_200),
      fontSize= 14.sp)
      Text(text=userName,
        color= colorResource(R.color.black),
        fontSize=20.sp,
        fontWeight = FontWeight.Bold
      )
    }
    Image(painter= painterResource(R.drawable.bell_icon),
      contentDescription = null,
      modifier = Modifier.size(48.dp)
    )
  }
}