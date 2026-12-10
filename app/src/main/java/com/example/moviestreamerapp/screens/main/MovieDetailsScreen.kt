package com.example.moviestreamerapp.screens.main
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ShapeDefaults
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Alignment

import com.example.moviestreamerapp.customLayouts.MainHeader
import com.example.moviestreamerapp.stateEventControl.SingleMovieUiState
import com.example.moviestreamerapp.R
import com.example.moviestreamerapp.customLayouts.CustomButton
import com.example.moviestreamerapp.general.utils.Reason
import com.example.moviestreamerapp.model.modelOfMD.CastDetails
import com.example.moviestreamerapp.ui.theme.MainBackgroundColor
import com.example.moviestreamerapp.ui.theme.PrimaryDarkGrayColor
import com.example.moviestreamerapp.ui.theme.PrimaryRed
import com.example.moviestreamerapp.ui.theme.PurpleFF
import com.example.moviestreamerapp.ui.theme.WhiteFF
import com.example.moviestreamerapp.ui.theme.darkOverlay
import com.example.moviestreamerapp.ui.theme.jakartaBold
import com.example.moviestreamerapp.ui.theme.jakartaLight
import com.example.moviestreamerapp.ui.theme.jakartaMedium
import com.example.moviestreamerapp.ui.theme.jakartaSemiBold
import com.example.moviestreamerapp.ui.theme.roundToOneDigits
@Composable
fun MovieDetailsScreen(modifier: Modifier,paddingValues: PaddingValues,state: SingleMovieUiState,onBackClick:()->Unit,onReviewClick:(id:Int)->Unit){

    var listState= rememberLazyListState()
    val headerShow by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex !=0 ||
                    listState.firstVisibleItemScrollOffset>100
        }
    }
    var enlargeText by remember { mutableStateOf(false) }
    val textState= if (enlargeText) "View Less" else "View More"

    var featureId by remember { mutableIntStateOf(0) }
    LazyColumn (Modifier.fillMaxSize(),
        state=listState,
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        stickyHeader {
            AnimatedVisibility(visible = !headerShow,
                enter = fadeIn(tween(500))+ slideInVertically{-it} + expandVertically(),
                exit = fadeOut(tween(500))+ slideOutVertically{-it} + shrinkVertically()
            ){
                Box(modifier.fillMaxWidth().background(MainBackgroundColor)) {
                    MainHeader(Modifier,
                        mainIcon = R.drawable.back_stroke,
                        onMainIconClick = {onBackClick()},
                        {},
                        title = stringResource(R.string.details_header),
                        reason = Reason.Sharing
                    )
                }
            }
            AnimatedVisibility(visible = headerShow,
                enter = fadeIn(tween(500))+ slideInVertically{-it} + expandVertically(),
                exit = fadeOut(tween(500))+ slideOutVertically{-it} + shrinkVertically()
            ){
                Box(modifier.fillMaxWidth()) {
                    Row(Modifier.fillMaxWidth().height(40.dp),
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        Box(Modifier.size(40.dp).clickable(onClick = {onBackClick()}).background(MainBackgroundColor, shape = CircleShape),
                            contentAlignment = Alignment.Center){
                            Icon(imageVector = ImageVector.vectorResource(R.drawable.back_stroke),
                                contentDescription = null,
                                Modifier.size(22.dp),
                                tint = Color.Unspecified)
                        }
                        Box(Modifier.size(40.dp).background(MainBackgroundColor, shape = CircleShape),
                            contentAlignment = Alignment.Center){
                            Icon(imageVector = ImageVector.vectorResource(R.drawable.connect_tv_icon),
                                contentDescription = null,
                                Modifier.size(22.dp),
                                tint = Color.Unspecified)
                        }
                    }
                }
            }
        }
        item {


            Box(Modifier.fillMaxWidth().height(270.dp),
                ) {
                AsyncImage(
                    model = "https://image.tmdb.org/t/p/w500${state.movie?.backdropPath}",
                    contentDescription = state.movie?.title,
                    Modifier.fillMaxWidth()
                        .background(brush = darkOverlay),
                    contentScale = ContentScale.Crop
                )
                Box(Modifier.background(brush = darkOverlay).fillMaxSize()) {

                }
            }
        }
        item {
            Column(Modifier.padding(paddingValues).fillMaxWidth()) {
                Text(text = state.movie?.title?:"",
                    Modifier.padding(top=16.dp),
                    fontFamily = jakartaBold,
                    fontSize = 24.sp,
                    color = WhiteFF
                )
            }
        }
        item {
            Row(Modifier.padding(paddingValues), horizontalArrangement = Arrangement.spacedBy(8.dp,
                Alignment.CenterHorizontally), verticalAlignment = Alignment.CenterVertically) {
                Row(Modifier, horizontalArrangement = Arrangement.spacedBy(4.dp,
                    Alignment.CenterHorizontally), verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(R.drawable.filled_star),
                        contentDescription = null,
                        Modifier.size(18.dp),
                        tint = PrimaryRed
                    )
                    Text(text = state.movie?.voteAverage.roundToOneDigits(),
                        fontFamily = jakartaSemiBold,
                        fontSize = 14.sp,
                        color = WhiteFF
                    )
                    Icon(painterResource(R.drawable.right_stroke),
                        contentDescription = null,
                        Modifier.size(9.dp),
                        tint = PrimaryRed
                    )
                }
                Text(text = state.movie?.releaseDate?.take(4).toString(),
                    color = PurpleFF,
                    fontFamily =jakartaSemiBold
                )
                Text(text = "13+",
                    Modifier.background(PrimaryDarkGrayColor).padding(vertical=1.dp, horizontal = 10.dp),
                    color = PurpleFF,
                    fontFamily = jakartaBold,
                    fontSize = 10.sp
                )
                state.movie?.originCountry?.forEach{
                    Text(text =  it,
                        Modifier.background(PrimaryDarkGrayColor).padding(vertical=1.dp, horizontal = 10.dp),
                        color = PurpleFF,
                        fontFamily = jakartaBold,
                        fontSize = 10.sp
                    )
                }

            }
        }

        item {
            Row(Modifier.fillMaxWidth().padding(paddingValues), horizontalArrangement = Arrangement.spacedBy(16.dp,
                Alignment.CenterHorizontally), verticalAlignment = Alignment.CenterVertically){
                CustomButton(Modifier.weight(1f).height(50.dp),
                    PrimaryRed,
                    Color.White,
                    horizontalPadding = 0.dp,
                    verticalPadding = 0.dp,
                    title =  "Play",
                    onPlayClick = {},
                    icon = R.drawable.play_button2
                )
                CustomButton(Modifier.weight(1f).height(50.dp),
                    PrimaryDarkGrayColor,
                    PurpleFF,
                    horizontalPadding = 0.dp,
                    verticalPadding = 0.dp,
                    title =  "Download",
                    onPlayClick = {},
                    icon = R.drawable.download_logo
                )

            }
        }
        item {
            Column(Modifier.fillMaxWidth().padding(paddingValues)) {
                Row(Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "Genres: ",
                        fontFamily = jakartaLight,
                        fontSize = 12.sp,
                        color=PurpleFF)

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        state.movie?.genres?.forEachIndexed {index, genre->
                            if (state.movie.genres.size-1==index)
                            {Text(text = "${genre.name.toString()}, ",
                                fontFamily = jakartaLight,
                                fontSize = 12.sp,
                                color=PurpleFF
                            )} else  {Text(text = "${genre.name.toString()}...",
                                fontFamily = jakartaLight,
                                fontSize = 12.sp,
                                color=PurpleFF
                            )}
                        }
                    }
                }
                Text(text = state.movie?.overview?:"",
                    fontFamily = jakartaLight,
                    color=WhiteFF,
                    maxLines = if (enlargeText) 10 else 3 ,
                    overflow = TextOverflow.Ellipsis)

                TextButton(onClick = {enlargeText=!enlargeText},
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(text = textState,
                        color = PrimaryRed,
                        fontFamily = jakartaSemiBold,
                    )

                }


            }
        }
        item {
            LazyRow(
                Modifier.fillMaxWidth().padding(paddingValues),
                horizontalArrangement = Arrangement.spacedBy(16.dp,Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically

            ) {
                items(state.cast.sortedBy {it.popularity }.reversed().take(5)){cast->
                    cast.knownForDepartment
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically) {

                        AsyncImage(model = "https://image.tmdb.org/t/p/w500${cast.profilePath}", contentDescription = cast.name,
                            modifier=Modifier.size(50.dp).clip(CircleShape)
                                .background(Color.Unspecified, shape = CircleShape),
                            contentScale = ContentScale.Crop,
                        )
                        Column() {
                            Text(text = cast.name?:"",
                                color = WhiteFF,
                                fontFamily=jakartaMedium)
                            Text(text = cast.knownForDepartment?:"",
                                color = PurpleFF,
                                fontSize = 12.sp,
                                fontFamily=jakartaLight)
                        }
                    }
                }
            }
        }

        item {
            Row(Modifier.fillMaxWidth().padding(paddingValues),
                horizontalArrangement = Arrangement.spacedBy(15.dp),
                verticalAlignment = Alignment.CenterVertically){
                state.movieFeatures.forEachIndexed {index, feature ->
                    val isActive=featureId==index

                    Button(onClick = {
                        if (featureId!=index){
                            featureId=index
                            if (feature=="Comments") onReviewClick(state.movie?.id?:0)

                        }
                    },
                        shape = ShapeDefaults.ExtraSmall,
                        contentPadding = PaddingValues(0.dp),

                        colors = ButtonColors(containerColor = Color.Transparent,
                            contentColor = if (isActive) PrimaryRed else WhiteFF ,
                            disabledContentColor = if (isActive) PrimaryRed else WhiteFF,
                            disabledContainerColor = Color.Transparent)) {
                        Text(
                            text = feature,
                            fontSize = 16.sp,
                            fontFamily = jakartaSemiBold,
                            maxLines = 1,

                            )


                    }

                }
            }
        }
        }

    }
