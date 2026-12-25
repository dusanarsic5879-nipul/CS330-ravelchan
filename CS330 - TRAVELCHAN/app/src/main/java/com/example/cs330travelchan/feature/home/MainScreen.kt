package com.example.cs330travelchan.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.cs330travelchan.R
import com.example.cs330travelchan.feature.TravelVViewModel
import com.example.cs330travelchan.ui.components.CategoriesRow
import com.example.cs330travelchan.ui.components.HeaderSection
import com.example.cs330travelchan.ui.components.PropertyCard
import com.example.cs330travelchan.ui.components.SearchRow


@Composable
fun MainScreen(
    onDestinationClick:(Int) ->Unit,
    onAddDestinationClick:()->Unit,
    viewModel: TravelVViewModel= hiltViewModel()
)
{
    val destinations by viewModel.destinations.collectAsState()
    val bookmarkedIds by viewModel.bookmarkedIds.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategoryId by remember { mutableStateOf<Int?>(null) }

    //filtriranje liste u memoriji na osnovu pretrage i izabrane kategorije
    val filteredDestinations=destinations.filter { dest->
        val matchesQuery=dest.title.contains(searchQuery, ignoreCase = true)||
                dest.type.contains(searchQuery, ignoreCase = true)||
                dest.address.contains(searchQuery, ignoreCase = true)
        val matchesCat=selectedCategoryId==null || dest.categoryId==selectedCategoryId
        matchesQuery && matchesCat
    }
    Scaffold(
        containerColor= colorResource(R.color.lightGrey),
        //dugme za dodavanje nove destinacije
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddDestinationClick,
                containerColor = colorResource(R.color.blue),
                contentColor = Color.White,
                modifier = Modifier.padding(bottom = 84.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Nova destinacija")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(colorResource(R.color.lightGrey)),
            contentPadding = PaddingValues(bottom = 110.dp)
        ) {
            item{ HeaderSection() }
            item{
                SearchRow(query = searchQuery,
                    onQueryChange = {searchQuery=it},
                    onFilterClick = {selectedCategoryId=null}//resetuje filter
                )
            }
            item{
                CategoriesRow(
                    selectedCategoryId=selectedCategoryId,
                    onCategorySelect = {selectedCategoryId=it}
                )
            }
            item{Spacer(Modifier.height(8.dp))}
            items(filteredDestinations, key = {it.id}){destination->
                PropertyCard(
                    item=destination,
                    isBookmarked = destination.id in bookmarkedIds,
                    onBookmarkClick = {viewModel.toggleBookmark(destination.id)},
                    onClick = {onDestinationClick(destination.id)}
                )

            }
        }


    }
}
