package com.example.cs330travelchan.feature.bookmark

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.cs330travelchan.R
import com.example.cs330travelchan.feature.TravelVViewModel
import com.example.cs330travelchan.ui.components.PropertyCard
import com.example.cs330travelchan.ui.components.TopBar

@Composable
fun BookmarkScreen(
    onBack: () ->Unit,
    OnDestinationClick:(Int)->Unit,
    viewModel: TravelVViewModel= hiltViewModel()
){
    val destinations by viewModel.destinations.collectAsState()
    val bookmarkedIds by viewModel.bookmarkedIds.collectAsState()


    val savedDestinations=destinations
        .filter { it.id in bookmarkedIds }

    Column(
        modifier=Modifier
            .fillMaxSize()
            .background(colorResource(R.color.lightGrey))
    ){
        TopBar(title="Saved (${savedDestinations.size})",onBack=onBack)

        if(savedDestinations.isEmpty()){
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                Text(
                    "No saved destinations yet...",
                    color= colorResource(R.color.grey),
                    fontSize = 16.sp
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom=110.dp)
            ) {
                items(savedDestinations, key={it.id}){destination->
                    PropertyCard(
                        item = destination,
                        isBookmarked = true,
                        onBookmarkClick = {viewModel.toggleBookmark(destination.id)},
                        onClick = {OnDestinationClick(destination.id)}
                    )
                }
            }
        }
    }
}