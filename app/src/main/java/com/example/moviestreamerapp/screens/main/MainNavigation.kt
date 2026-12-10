package com.example.moviestreamerapp.screens.main

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.moviestreamerapp.navigation.Graph
import com.example.moviestreamerapp.navigation.NavBar
import com.example.moviestreamerapp.navigation.NavRoutes
import com.example.moviestreamerapp.stateEventControl.ExploreEvent
import com.example.moviestreamerapp.stateEventControl.ReviewEvent
import com.example.moviestreamerapp.stateEventControl.SingleMovieEvent


fun NavGraphBuilder.mainNavigation(modifier: Modifier,navController: NavController){

    navigation(startDestination = NavRoutes.Home.route,route= Graph.main){

        composable(route= NavRoutes.Home.route){
            val viewModel: HomeViewModel= hiltViewModel()
            val state by viewModel.uiState.collectAsStateWithLifecycle()
                HomeScreen(modifier = Modifier,
                    state=state,
                    onMovieDetailsClick = {
                        navController.navigate(NavRoutes.MovieDetails.getId(it?:0))
                    },
                    onSeeNewMoviesClick = {

                    },
                    onSeeTopMoviesClick = {
                        navController.navigate(NavRoutes.TopMovies.route)
                    }
                    )
        }
        composable(route= NavBar.Explore.route) {
            val movieViewModel: ExploreMoviesViewModel=hiltViewModel()
            val movieState by movieViewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(Unit) {
                movieViewModel.onEvent(ExploreEvent.GetAllMovies)
            }
            val searchViewModel: SearchViewModel=hiltViewModel()
            val searchState by searchViewModel.uiState.collectAsStateWithLifecycle()
            val searchQuery=searchViewModel.textFieldState.text
            DisposableEffect(Unit) {
                val job=searchViewModel.getSearchDetails()
                onDispose { job.cancel() }
            }
               ExploreScreen(modifier,searchState=searchState,movieState=movieState,searchQuery=searchQuery,searchVM=searchViewModel)
        }
        composable(route= NavRoutes.TopMovies.route) {
            val viewModel: HomeViewModel= hiltViewModel()
            val state by viewModel.uiState.collectAsStateWithLifecycle()
                TopMoviesScreen(modifier = modifier, onBackClick = {navController.popBackStack()},state)
        }

    }
    navigation(startDestination = NavRoutes.MovieDetails.route, route = Graph.details){
        composable(route= NavRoutes.MovieDetails.route,
            arguments = listOf(navArgument("id"){
                type= NavType.IntType
            })) {
            val viewModel: SingleMovieVM=hiltViewModel()
            val state by viewModel.uiState.collectAsStateWithLifecycle()
            val id=it.arguments?.getInt("id")?:0
            LaunchedEffect(Unit) {
                viewModel.onEvent(SingleMovieEvent.GetMovieDetails(id))
                viewModel.onEvent(SingleMovieEvent.GetMovieCast(id))

            }

            MovieDetailsScreen(modifier = modifier,PaddingValues(horizontal = 24.dp), state = state, onBackClick ={navController.popBackStack()}, onReviewClick = { movie->
                navController.navigate(
                NavRoutes.MovieReviews.getId(movie))} )
        }
        composable(route = NavRoutes.MovieReviews.route,
            arguments = listOf(navArgument("id"){
                type= NavType.IntType
            })
            ) {
            val viewModel: ReviewsVM=hiltViewModel()
            val state by viewModel.uiState.collectAsStateWithLifecycle()
            val id=it.arguments?.getInt("id")?:0
            LaunchedEffect(Unit) {
                viewModel.onEvent(ReviewEvent.GetMovieReviews(id)) }
            ReviewsScreen(modifier=modifier,state=state, onBackClick = {navController.popBackStack()})
        }
    }
}