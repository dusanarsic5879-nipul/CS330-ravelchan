package com.example.cs330travelchan.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cs330travelchan.R


@Composable
fun CategoriesRow(
    selectedCategoryId: Int?,
    onCategorySelect:(Int?)->Unit
){
    val icons= listOf(
        1 to R.drawable.cat_1,
        2 to R.drawable.cat_2,
        3 to R.drawable.cat_3,
        4 to R.drawable.cat_4,
        5 to R.drawable.cat_5
    )
    val names= mapOf(1 to "Hotel", 2 to "Villa", 3 to "Kula", 4 to "Grand",5 to "Trailer")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top=16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        icons.forEach{ (id ,iconRes)->
            CategoryItem(
                icon=iconRes,
                title = names[id]?:" ",
                isSelected = selectedCategoryId==id,
                //ponovni klik na vec izabranu kategoriju ponistava filter
                onClick = {onCategorySelect(if(selectedCategoryId==id) null else id)},
                modifier = Modifier.weight(1f)

            )

        }
    }

}