package com.example.moviestreamerapp.screens.main

import android.R.attr.fontFamily
import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.moviestreamerapp.R
import com.example.moviestreamerapp.customLayouts.AddListButton
import com.example.moviestreamerapp.customLayouts.CustomButton
import com.example.moviestreamerapp.customLayouts.MainHeader
import com.example.moviestreamerapp.customLayouts.MovieCardItem
import com.example.moviestreamerapp.customLayouts.SeeMoreDetailsHeader
import com.example.moviestreamerapp.general.utils.Reason
import com.example.moviestreamerapp.stateEventControl.HomeUiState
import com.example.moviestreamerapp.ui.theme.MainBackgroundColor
import com.example.moviestreamerapp.ui.theme.PrimaryRed
import com.example.moviestreamerapp.ui.theme.PurpleFF
import com.example.moviestreamerapp.ui.theme.jakartaBold
import com.example.moviestreamerapp.ui.theme.jakartaMedium



@SuppressLint("SuspiciousIndentation")
@Composable
fun HomeScreen(modifier: Modifier, state: HomeUiState, onSeeNewMoviesClick:()->Unit,onSeeTopMoviesClick:()->Unit,onMovieDetailsClick:(it:Int?)->Unit){

val randomMovie = remember(state.popularMovies) { state.popularMovies.randomOrNull() }
  var randomGenre=mutableListOf<String>()
    randomMovie?.genreIds?.forEach {genre->
        state.genre.forEach {
            if (it.id==genre) randomGenre.add(it.name?:"")
        }

    }



var listState= rememberLazyListState()
    val headerShow by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex !=0 ||
            listState.firstVisibleItemScrollOffset>100
        }
    }


    LazyColumn(state = listState,modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
       ) {


        stickyHeader {
            Box() {
                AnimatedVisibility(visible = !headerShow,
                    enter = fadeIn(tween(500))+ slideInVertically{-it} + expandVertically(),
                    exit = fadeOut(tween(500))+ slideOutVertically{-it} + shrinkVertically()
                ){
                    Row(Modifier.fillMaxWidth()
                        .background(MainBackgroundColor)
                        .shadow(elevation = 2.dp, clip = false,shape= RectangleShape, spotColor = Color.Black)


                    ){

                        Row(modifier = Modifier.padding(horizontal = 24.dp)) {
                            MainHeader(modifier = Modifier.height(80.dp),
                                mainIcon = R.drawable.vector_right_icon,
                                {},
                                {},
                                stringResource(R.string.home_header),
                                reason = Reason.Search)
                        }
                    }
                }


                Row(Modifier.fillMaxWidth()) {
                    AnimatedVisibility(visible = headerShow,
                        enter = fadeIn(tween(500))+ slideInVertically{-it} + expandVertically(),
                        exit = fadeOut(tween(500))+ slideOutVertically{-it} + shrinkVertically()
                    ) {
                        Row(Modifier.fillMaxWidth()
                            .padding(horizontal = 36.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically){
                            Text(text = "M",
                                Modifier.dropShadow(
                                    shape = RoundedCornerShape(100),
                                    shadow = androidx.compose.ui.graphics.shadow.Shadow(
                                        radius =20.dp,
                                        color = PrimaryRed.copy(alpha = 0.5f),
                                        offset = DpOffset(x=(0).dp,y=(0).dp)
                                    )
                                ),
                                color = MaterialTheme.colorScheme.primary,
                                fontFamily = jakartaBold,
                                fontSize =28.sp
                            )
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                                verticalAlignment = Alignment.CenterVertically
                            ) {Box(Modifier.size(45.dp).
                            background(MainBackgroundColor,RoundedCornerShape(100)),
                                contentAlignment = Alignment.Center) {
                                Icon(painter = painterResource(R.drawable.search_icon),
                                    contentDescription = null,
                                    Modifier.size(17.dp).fillMaxSize(),
                                    tint = Color.White)
                            }
                                Box(Modifier.size(45.dp).background(MainBackgroundColor,RoundedCornerShape(100)),
                                    contentAlignment = Alignment.Center) {
                                    Icon(painter = painterResource(R.drawable.notification_icon),
                                        contentDescription = null,
                                        Modifier.size(17.dp),
                                        tint = Color.White)
                                }

                            }
                        }
                    }
                }
            }
            }
        item {
Box(Modifier.fillMaxWidth().height(520.dp)) {
if (randomMovie !=null){
    AsyncImage(model =if(state.success) "https://image.tmdb.org/t/p/w500${randomMovie.posterPath}" else "",
        contentDescription = null,
        Modifier.fillMaxSize().clip(RectangleShape),
        contentScale = ContentScale.Crop
    )
    Box(Modifier.fillMaxSize().background(brush = Brush.verticalGradient(colors=listOf(
        MainBackgroundColor,
        MainBackgroundColor.copy(0.4f),
        MainBackgroundColor
    ))))
    Column(Modifier.fillMaxWidth()
        .padding(horizontal = 24.dp)
        .align(Alignment.BottomStart),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Column() {
            Text(text =randomMovie.title.toString(),
                color = Color.White,
                fontSize = 24.sp,
                fontFamily = jakartaBold)
            Row(horizontalArrangement = Arrangement.Center) {
                randomGenre.forEachIndexed { index, string ->
                    if (randomGenre.size-1==index){
                        Text(text =string,
                            color = PurpleFF,
                            fontSize = 12.sp,
                            fontFamily = jakartaMedium,

                            )
                    } else   Text(text ="$string, ",
                        color = PurpleFF,
                        fontSize = 12.sp,
                        fontFamily = jakartaMedium,

                        )

                }
            }



        }

        Row(Modifier,
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CustomButton(Modifier,containerColor=PrimaryRed, onPlayClick = {}, contentColor = Color.White, verticalPadding = 14.dp, horizontalPadding = 24.dp, title ="Play", icon = R.drawable.play_icon)
            AddListButton {  }
        }
    }
}
}
        }
        item {
            Spacer(Modifier.height(16.dp))
                    SeeMoreDetailsHeader(modifier=  Modifier.fillMaxWidth(),text = R.string.top_10, onMovieDetailsClick = {onSeeTopMoviesClick()})
                }
        item {
            LazyRow(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(state.popularMovies.sortedByDescending {
                    it.voteAverage
                }.take(10)) { popularMovie ->
                    MovieCardItem(popularMovie, onMovieClick = {onMovieDetailsClick(it)}, index = null,listLogo = null)

                }

            }
        }
item {
        SeeMoreDetailsHeader(
            modifier = Modifier.fillMaxWidth(),
            text = R.string.new_Movies,
            onMovieDetailsClick = { onSeeNewMoviesClick() })

}
        item {
                LazyRow(Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ){
                    items(state.newReleasedMovies)
                    {newMovies->
                        MovieCardItem(newMovies, onMovieClick = {
                            onMovieDetailsClick(it)},index = null,listLogo = null)

                    }
                }

            }
        }
    }