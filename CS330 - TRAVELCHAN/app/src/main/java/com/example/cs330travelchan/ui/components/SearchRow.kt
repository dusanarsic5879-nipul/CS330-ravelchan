package com.example.cs330travelchan.ui.components



import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.TextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cs330travelchan.R


@Composable
fun SearchRow(
    query:String,
    onQueryChange:(String)->Unit,
    onFilterClick:()->Unit={}
)
{
    Row(
        modifier= Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically

    ) {
        TextField(
            value=query,
            onValueChange = onQueryChange,
            singleLine = true,
            placeholder = {
                Text("Pretrazi",
                    color= colorResource(R.color.grey)
                )

            },
            leadingIcon = {
                Image(painter= painterResource(R.drawable.search_icon),
                    contentDescription = null,
                   modifier= Modifier.size(18.dp)
                )
            },
            modifier = Modifier
                .weight(1f)
                .height(56.dp)
                .clip(RoundedCornerShape(30.dp)),
            colors=TextFieldDefaults.colors(
                focusedContainerColor = colorResource(R.color.white),
                unfocusedContainerColor= colorResource(R.color.white),
                disabledContainerColor = colorResource(R.color.white),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                cursorColor = colorResource(R.color.black)

            )
        )
        Spacer(Modifier.width(16.dp))
        Box(modifier = Modifier
            .size(45.dp)
            .clip(RoundedCornerShape(50.dp))
            .background(colorResource(R.color.blue))
            .clickable { onFilterClick() },
            contentAlignment = Alignment.Center
        ){
            Image(painter=painterResource(R.drawable.settings),
                contentDescription = "Filter",
                modifier=Modifier.size(20.dp))
        }
    }
}