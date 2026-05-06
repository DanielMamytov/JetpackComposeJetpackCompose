package com.example.jetpackcompose.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
){
    data object Home : BottomNavItem(
            route = "home",
            title = "Home",
            icon = Icons.Rounded.Home
        )

    data object Search : BottomNavItem(
            route = "search",
            title = "Search",
            icon = Icons.Default.Search
        )
       data object Profile :BottomNavItem(
            route = "profile",
            title = "Profile",
            icon = Icons.Rounded.Person
        )
}
