package com.example.cs330travelchan.feature.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.cs330travelchan.R
import com.example.cs330travelchan.core.model.UserRole
import com.example.cs330travelchan.feature.TravelVViewModel
import com.example.cs330travelchan.ui.components.OptionRow
import com.example.cs330travelchan.ui.components.TopBar

@Composable
fun ProfileScreen(
    navController:NavController,
    viewModel: TravelVViewModel= hiltViewModel()
){
    val user by viewModel.currentUser.collectAsState()
    val roleLabel= user?.role?.label ?:UserRole.TRAVELER.label

    LazyColumn(modifier=Modifier
        .fillMaxSize()
        .background(colorResource(R.color.lightGrey) ),
        contentPadding = PaddingValues(bottom = 110.dp)
    ) {
        item { TopBar(title="Profile",onBack = {navController.navigateUp()}) }
        item{ Spacer(Modifier.height(16.dp)) }
        item{
            Box(modifier=Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center){
                Image(
                    painter= painterResource(R.drawable.profilechan),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .size(50.dp)
                        .height(220.dp)
                        .clip(RoundedCornerShape(30.dp))

                )

            }
        }
        item{
            Spacer(Modifier.height(16.dp))
        }
        item{ Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier= Modifier.fillMaxWidth()
        ){
            Text(
                text=user?.name ?:"Kojiro Tanne",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color= colorResource(R.color.black)
            )
            Spacer(Modifier.height(4.dp))
            Text(text=user?.email ?: "Kojirotane@yahoo.jp", fontSize =16.sp,
                color= colorResource(id=R.color.black)
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text="Uloga:$roleLabel",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color= colorResource(id=R.color.blue)
            )

        }
        }
        item { Spacer(Modifier.height(24.dp)) }
        item{
            OptionRow(
                title="Change Role($roleLabel)",
                onClick = {viewModel.toggleUserRole()}
            )
        }
        item { OptionRow(title = "Account Information") }
        item { OptionRow(title = "Notifications") }
        item { OptionRow(title = "Language") }
        item { OptionRow(title = "Terms & Condition") }
        item { OptionRow(title = "Privacy Policy") }
        item { Spacer(Modifier.height(8.dp)) }

    }
}

@Preview
@Composable
fun ProfileScreenPreview(){
    val navController= rememberNavController()
    ProfileScreen(navController=navController)
}