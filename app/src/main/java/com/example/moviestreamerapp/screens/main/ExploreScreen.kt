package com.example.moviestreamerapp.screens.main

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviestreamerapp.R
import com.example.moviestreamerapp.customLayouts.CustomSearchField
import com.example.moviestreamerapp.customLayouts.MainHeader
import com.example.moviestreamerapp.customLayouts.MovieCardItem
import com.example.moviestreamerapp.general.utils.Reason
import com.example.moviestreamerapp.model.Genre
import com.example.moviestreamerapp.model.MovieDetails
import com.example.moviestreamerapp.stateEventControl.ExploreState
import com.example.moviestreamerapp.stateEventControl.SearchState
import com.example.moviestreamerapp.ui.theme.categoryButtonColor
import com.example.moviestreamerapp.ui.theme.categoryButtonStyle
import com.example.moviestreamerapp.ui.theme.jakartaMedium

@Composable
fun ExploreScreen(modifier: Modifier,
                  searchState: SearchState,
                  movieState: ExploreState,
                  searchQuery: CharSequence,
                  searchVM: SearchViewModel){
    var activateSearchField by remember { mutableStateOf(false) }

    var categoryId by remember { mutableStateOf(0) }


    LazyVerticalGrid(columns = GridCells.Fixed(2),
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.Top),
        horizontalArrangement = Arrangement.spacedBy(24.dp)) {
        stickyHeader {
            if (activateSearchField){
                CustomSearchField(searchState = searchVM.textFieldState)
            } else {
                Row(Modifier.fillMaxWidth()) {
                    MainHeader(Modifier, mainIcon = R.drawable.vector_right_icon,{},
                        onSearchClick = {
                            activateSearchField=!activateSearchField
                        },stringResource(R.string.explore_header), Reason.Search )
                }
            }

        }
        item(span ={GridItemSpan(2)} ){
            Box(Modifier.fillMaxWidth()) {


                    LazyRow(horizontalArrangement = Arrangement.spacedBy(4.dp)){
                        item {
                            FilledTonalButton(
                                onClick = {
                                    categoryId=0

                                },
                                Modifier.height(30.dp),
                                colors = categoryButtonColor(categoryId==0),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
                            ) {
                                Text(text = "All Categories",
                                    fontSize = 14.sp,
                                    fontFamily = jakartaMedium
                                )
                            }
                        }
                        items(movieState.genre){genre->
                            FilledTonalButton(
                                onClick = {
                                    categoryId=genre.id?:0
                                },
                                Modifier.height(30.dp),
                                colors =  categoryButtonColor(categoryId==genre.id),
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
                            ) {
                                Text(text = genre.name.toString(),
                                    fontSize = 14.sp,
                                    fontFamily = jakartaMedium
                                )
                            }
                        }
                    }
                }



        }
        items(
            if(categoryId==0){
           movieState.movies
        } else {
            movieState.movies.filter {
                it.genreIds.contains(categoryId)
            }
        }
           ){movieItem->

                MovieCardItem(movieItem,{}, index = null, listLogo = null)


        }
    }
}