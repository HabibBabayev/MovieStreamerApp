package com.example.moviestreamerapp.navigation

import com.example.moviestreamerapp.R

sealed class NavBar(val route: String,val title: String,val icon: Int) {
    data object Home: NavBar(route = "home_screen", title = "Home", icon = R.drawable.home_logo)
    data object Explore: NavBar(route = "explore", title = "Explore", icon = R.drawable.explore_logo)
    data object MyList: NavBar(route = "mylist", title = "Mylist", icon = R.drawable.mylist_logo)
    data object Downloads: NavBar(route = "downloads", title = "Downloads", icon = R.drawable.download_logo)
    data object Profile: NavBar(route = "profile", title = "Profile", icon = R.drawable.profile_logo)
}