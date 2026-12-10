package com.example.moviestreamerapp.screens.main

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.ButtonShapes
import androidx.compose.material3.Icon
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviestreamerapp.R
import com.example.moviestreamerapp.customLayouts.MainHeader
import com.example.moviestreamerapp.general.utils.Reason
import com.example.moviestreamerapp.stateEventControl.ReviewUiState
import com.example.moviestreamerapp.ui.theme.MainBackgroundColor
import com.example.moviestreamerapp.ui.theme.PrimaryDarkGrayColor
import com.example.moviestreamerapp.ui.theme.PurpleFF
import com.example.moviestreamerapp.ui.theme.WhiteFF
import com.example.moviestreamerapp.ui.theme.jakartaSemiBold

@Composable
fun ReviewsScreen(modifier: Modifier,state: ReviewUiState,onBackClick:()->Unit){
    val listState= rememberLazyListState()
    val headerShow by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex !=0 ||
                    listState.firstVisibleItemScrollOffset>100
        }
    }
    var sortByRating by remember { mutableStateOf(false) }
    LazyColumn(modifier.fillMaxSize(),state=listState) {
        stickyHeader {
            AnimatedVisibility(visible = !headerShow,
                enter = fadeIn(tween(500))+ slideInVertically{-it} + expandVertically(),
                exit = fadeOut(tween(500))+ slideOutVertically{-it} + shrinkVertically()
            ){
                Box(Modifier.fillMaxWidth().background(MainBackgroundColor)) {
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

            }

        }

        item { Box(Modifier.fillMaxWidth()) {
            Row(Modifier.fillMaxWidth().height(55.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Row (Modifier,
                    horizontalArrangement = Arrangement.Center){
                    Text(text = "${state.totalReviews} Comments",
                        fontFamily = jakartaSemiBold,
                        fontSize = 18.sp,
                        color = WhiteFF)
                }
                Row (Modifier,
                    horizontalArrangement = Arrangement.Center){
                    Button(onClick = {
                        sortByRating=!sortByRating
                    },
                        colors = ButtonDefaults.buttonColors(
                            contentColor = PurpleFF,
                            containerColor = PrimaryDarkGrayColor
                        ),
                        shape = ShapeDefaults.ExtraLarge,
                    ) {
                        Icon(imageVector = ImageVector.vectorResource(R.drawable.sort_icon),
                            contentDescription = null,
                            Modifier.size(16.dp),
                            tint = PurpleFF
                        )
                        Text(text="Top",
                            fontSize = 10.sp,
                            fontFamily = jakartaSemiBold
                        )

                    }
                    Button(onClick = {},
                        Modifier.size(36.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryDarkGrayColor)) {
                        Icon(imageVector = ImageVector.vectorResource(R.drawable.options_icon),
                            contentDescription = null,
                            Modifier.size(20.dp),
                            tint = WhiteFF
                        )
                    }

                }
            }
        } }


    }

}