package com.example.cs330travelchan.feature.explorer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.cs330travelchan.R
import com.example.cs330travelchan.feature.TravelVViewModel
import com.example.cs330travelchan.core.navigation.Screen
import com.example.cs330travelchan.ui.components.PropertyCard
import com.example.cs330travelchan.ui.components.TopBar

@Composable
fun ExplorerScreen(
    onBack:() ->Unit,
    onDestinationClick: (Int)->Unit,
    viewModel: TravelVViewModel= hiltViewModel()
){
    val destinations by viewModel.destinations.collectAsState()
    val bookmarkedIds by viewModel.bookmarkedIds.collectAsState()

    var onlyWithGarage by remember { mutableStateOf(false) }
    var sortByPriceAsc by remember { mutableStateOf(false) }

    val list=destinations
        .filter { !onlyWithGarage ||it.isGarage }
        .let{if(sortByPriceAsc) it.sortedBy { d->d.price }else it.sortedByDescending { d->d.score }}

    Column(
        modifier=Modifier
            .fillMaxSize()
            .background(colorResource(R.color.lightGrey))
    ){
        TopBar(title="Explore Destinations", onBack=onBack)

        Row(
            modifier=Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ){
            FilterChip(
                selected = onlyWithGarage,
                onClick = {onlyWithGarage= !onlyWithGarage},
                label={Text("With Garage")}
            )
            FilterChip(
                selected = sortByPriceAsc,
                onClick = {sortByPriceAsc= !sortByPriceAsc},
                label={Text(if(sortByPriceAsc)"Price:Lowest" else "Rating:Highest")}
            )
        }
        LazyColumn(
            modifier=Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom=110.dp)
        ) {
            items(list,key={it.id}){destination->
                PropertyCard(
                    item=destination,
                    isBookmarked = destination.id in bookmarkedIds,
                    onBookmarkClick = {viewModel.toggleBookmark(destination.id)},
                    onClick={onDestinationClick(destination.id)}
                )
            }
        }
    }
}