package com.example.cs330travelchan.core.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.composable
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cs330travelchan.R
import com.example.cs330travelchan.feature.bookmark.BookmarkScreen
import com.example.cs330travelchan.feature.detail.DestinationDetailScreen
import com.example.cs330travelchan.feature.explorer.ExplorerScreen
import com.example.cs330travelchan.feature.form.DestinationFormScreen
import com.example.cs330travelchan.feature.home.MainScreen
import com.example.cs330travelchan.feature.profile.ProfileScreen
import com.example.cs330travelchan.feature.splashscreen.SplashScreen

@Composable
fun AppNav(){
    val navController= rememberNavController()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute=backStack?.destination?.route
    val showBottomBar=currentRoute in bottomDestinations.map{it.route}

    
    Scaffold (
        containerColor = colorResource(R.color.lightGrey),
        contentWindowInsets = WindowInsets(0)
        ){inner->
        Box(Modifier.fillMaxSize()
            .padding(inner)){
            NavHost(
                navController=navController,
                startDestination="splash",
                modifier=Modifier.fillMaxSize()
                ){
                composable("splash"){
                    SplashScreen(onStartClick ={
                        navController.navigate(Screen.Home.route){
                            popUpTo("splash"){inclusive=true}
                            launchSingleTop=true

                        }
                    } )
                }
                composable(Screen.Home.route){
                    MainScreen(
                        onDestinationClick = {id->navController.navigate("detail/$id")},
                        onAddDestinationClick = {navController.navigate("form")}
                    ) }
                composable(Screen.Explorer.route){
                    ExplorerScreen(
                        onBack = {navController.navigateUp()},
                        onDestinationClick = {id->navController.navigate("detail/$id")}
                    )
                }
                composable(Screen.Bookmark.route){
                    BookmarkScreen(
                        onBack = {navController.navigateUp()},
                        OnDestinationClick = {id->navController.navigate("detail/$id")}
                    )
                }
                composable(Screen.Profile.route) { ProfileScreen(navController) }

                composable(
                    route="detail/{destinationId}",
                    arguments = listOf(navArgument("destinationId"){type=NavType.IntType})
                ){entry->
                    val id=entry.arguments?.getInt("destinationId") ?: 0
                    DestinationDetailScreen(
                        destinationId = id,
                        onBack = {navController.navigateUp()},
                        onEditDestination = {editId->navController.navigate("form?destinationId=$editId")}
                    )
                }
                composable(
                    route="form?destinationId={destinationId}",
                    arguments = listOf(navArgument("destinationId"){
                        type=NavType.IntType
                        defaultValue=-1
                    })
                ){entry->
                    val rawId=entry.arguments?.getInt("destinationId")?:-1
                    DestinationFormScreen(
                        destinationId = if(rawId==-1) null else rawId,
                        onBack = {navController.navigateUp()},
                        onDone = {navController.navigateUp()}
                    )
                }

            }
            if(showBottomBar){
                BottomBar(
                    navController=navController,
                    modifier=Modifier
                        .align(Alignment.BottomCenter)
                        .navigationBarsPadding()
                        .padding(16.dp)
                )
            }
        }

    }
}

sealed class Screen(val route:String, val icon:Int){
    data object Home:
            Screen("home",R.drawable.bottom_btn1)
    data object Explorer:
        Screen("explorer",R.drawable.bottom_btn2)
    data object Bookmark:
        Screen("Bookmark",R.drawable.bottom_btn3)
    data object Profile:
        Screen("Profile",R.drawable.bottom_btn4)

}

private val bottomDestinations= listOf(
    Screen.Home,
    Screen.Explorer,
    Screen.Bookmark,
    Screen.Profile
)
@Composable
private fun BottomBar(
    navController: NavHostController,
    modifier: Modifier=Modifier
){
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDest=backStackEntry?.destination


    NavigationBar(modifier= modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(50.dp))
        .background(colorResource(R.color.black))
        .height(70.dp)
        .padding(4.dp),
        containerColor= Color.Transparent,
        tonalElevation = 0.dp
    ) {
        bottomDestinations.forEach{screen->
            val selected= currentDest?.hierarchy?.any{it.route==screen.route}==true
            NavigationBarItem(
                selected=selected,
                onClick = {navController.navigate(screen.route) {
                    popUpTo(Screen.Home.route) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                }
                }, icon = {
                    Box(
                        modifier=Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(50.dp))
                            .background(
                                if(selected) colorResource(R.color.blue) else Color.Transparent
                            ),
                        contentAlignment = Alignment.Center

                    ){
                        Image(
                            painter = painterResource(screen.icon),
                            contentDescription = null,
                            modifier=Modifier.size(20.dp)
                        )
                    }
                },
                alwaysShowLabel = false,
                colors=NavigationBarItemDefaults.colors(
                    indicatorColor = Color.Transparent,
                    selectedIconColor = Color.Unspecified,
                    unselectedIconColor = Color.Unspecified
                )
            )

        }

    }

}

@Preview
@Composable
fun BottomBarPreview(){
    val navController= rememberNavController()
    BottomBar(navController=navController)
}