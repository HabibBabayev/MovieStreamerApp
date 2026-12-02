package com.example.moviestreamerapp.screens.main

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.BottomAppBarScrollBehavior
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHost
import androidx.navigation.Navigation
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.moviestreamerapp.customLayouts.NavBarScreen
import com.example.moviestreamerapp.navigation.Graph
import com.example.moviestreamerapp.navigation.NavBar
import com.example.moviestreamerapp.navigation.NavRoutes
import com.example.moviestreamerapp.stateEventControl.HomeEvent
import com.example.moviestreamerapp.ui.theme.MainBackgroundColor


fun NavGraphBuilder.mainNavigation(modifier: Modifier,navController: NavController){

    navigation(startDestination = NavRoutes.Home.route,route= Graph.main){

        composable(route= NavRoutes.Home.route){

            val viewModel: HomeViewModel= hiltViewModel()
            val state by viewModel.uiState.collectAsStateWithLifecycle()
            val scrollBehavior= BottomAppBarDefaults.exitAlwaysScrollBehavior()
            Scaffold(modifier=Modifier.fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection),
                bottomBar = {
                    NavBarScreen(modifier=Modifier,scrollBehavior=scrollBehavior,navController=navController)
                },
                containerColor = MainBackgroundColor
            ) {innerPadding->
                HomeScreen(modifier = Modifier
                    ,
                    state=state,
                    onDetailClick={},
                    innerPadding = innerPadding)
            }
        }
        composable(route= NavBar.Explore.route) {
            val scrollBehavior= BottomAppBarDefaults.exitAlwaysScrollBehavior()
            Scaffold(modifier=Modifier.fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection),
                bottomBar = {
                    NavBarScreen(modifier=Modifier,scrollBehavior=scrollBehavior,navController=navController)
                },
                containerColor = MainBackgroundColor
            ) {innerPadding->
               ExploreScreen(Modifier.padding(innerPadding))
            }
        }
    }
}