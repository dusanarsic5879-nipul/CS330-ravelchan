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
fun CategoriesRow(){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top=16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        CategoryItem(R.drawable.cat_1,"Hotel", Modifier.weight(1f))
        CategoryItem(R.drawable.cat_2,"Villa", Modifier.weight(1f))
        CategoryItem(R.drawable.cat_3,"Kulla", Modifier.weight(1f))
        CategoryItem(R.drawable.cat_4,"Grand", Modifier.weight(1f))
        CategoryItem(R.drawable.cat_5,"Trailer", Modifier.weight(1f))
    }
}