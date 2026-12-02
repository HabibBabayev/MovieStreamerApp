package com.example.moviestreamerapp.customLayouts

import android.R.attr.fontFamily
import android.R.attr.label
import android.R.attr.radius
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarScrollBehavior
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonShapes
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults.verticalAlignment
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.remote.creation.dsl.round
import androidx.compose.remote.creation.dsl.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.blur.BlurRadiusSpec
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.moviestreamerapp.navigation.NavBar
import com.example.moviestreamerapp.R
import com.example.moviestreamerapp.general.utils.Reason
import com.example.moviestreamerapp.model.MovieDetails
import com.example.moviestreamerapp.ui.theme.LighterGray
import com.example.moviestreamerapp.ui.theme.MainBackgroundColor
import com.example.moviestreamerapp.ui.theme.PrimaryLightGrayColor
import com.example.moviestreamerapp.ui.theme.PrimaryRed
import com.example.moviestreamerapp.ui.theme.PurpleFF
import com.example.moviestreamerapp.ui.theme.Red69
import com.example.moviestreamerapp.ui.theme.jakartaBold
import com.example.moviestreamerapp.ui.theme.jakartaMedium
import com.example.moviestreamerapp.ui.theme.jakartaSemiBold
@Composable
fun MovieCardItem(item: MovieDetails,onMovieClick:()-> Unit){

    Card(
        Modifier.width(155.dp)
            .height(240.dp)
            .clip(RectangleShape)
            .clickable(enabled = true, onClick = {onMovieClick()}),
        shape = ShapeDefaults.Small,
        elevation = CardDefaults.cardElevation(pressedElevation = .1.dp, hoveredElevation = 10.dp, disabledElevation = 24.dp)
    ) {
        Box(Modifier.fillMaxSize()) {
            AsyncImage(model ="https://image.tmdb.org/t/p/w500${item.posterPath}", contentDescription = item.title,
                Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop

            )
            Row(Modifier.wrapContentSize()
                .align(Alignment.TopStart)
                .padding(start = 8.dp, top = 8.dp)) {
                //to round number to specific digit
                Text(text = "%.1f".format(item.voteAverage),
                    Modifier

                        .background(PrimaryRed, shape = ShapeDefaults.Medium)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                        .dropShadow(
                            shape = RoundedCornerShape(10.dp),
                            shadow = androidx.compose.ui.graphics.shadow.Shadow(
                                radius =20.dp,
                                color = PrimaryRed.copy(alpha = 0.6f),
                                offset = DpOffset(x=0.dp,y=(5).dp)
                            )
                        ),
                    color=Color.White,
                    fontFamily = jakartaBold,
                    fontSize = 12.sp
                )
            }



        }

    }
}
@Composable
fun NavBarScreen(modifier: Modifier,
                 scrollBehavior: BottomAppBarScrollBehavior,
                 navController: NavController
){

    val navBarContent=listOf(
        NavBar.Home,
        NavBar.Explore,
        NavBar.MyList,
        NavBar.Downloads,
        NavBar.Profile
    )
    val startDestination= NavBar.Home
    var selectedDestination by rememberSaveable { mutableStateOf(startDestination.route) }
    var selected by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource(

    ) }


    BottomAppBar(Modifier
        .fillMaxWidth()
        .dropShadow(
            shape = RoundedCornerShape(10.dp),
            shadow = androidx.compose.ui.graphics.shadow.Shadow(
                radius =15.dp,
                color = Color.Black.copy(alpha = 0.6f),
                offset = DpOffset(x=0.dp,y=(-4).dp)
            )
        )
        .padding(top = 5.dp),
        windowInsets = NavigationBarDefaults.windowInsets,
        containerColor = PrimaryLightGrayColor,
        scrollBehavior = scrollBehavior,
        ) {
        navBarContent.forEach { item ->
            val selectedColor=if (selectedDestination==item.route) PrimaryRed else PurpleFF
            NavigationBarItem(selected =selectedDestination==item.route,
                icon = {
                    Icon(painter = painterResource(item.icon),
                        contentDescription = item.title,
                        Modifier.size(20.dp),
                        tint = selectedColor,

                    )
                },
                onClick = {
                    navController.navigate(route = item.route)
                    selectedDestination=item.route
                    selected=!selected
                },
                label={
                    Text(text = item.title,
                        style = TextStyle(
                            color = selectedColor,
                            fontFamily = jakartaMedium,
                            fontSize = 10.sp
                        )
                    )
                },
                colors = NavigationBarItemColors(
                    selectedIconColor = PrimaryRed,
                    selectedTextColor = PrimaryRed,
                    selectedIndicatorColor = Color.Transparent,
                    unselectedTextColor = PurpleFF,
                    unselectedIconColor = PurpleFF,
                    disabledTextColor = PurpleFF,
                    disabledIconColor = PurpleFF
                )

            )
        }
    }
}

@Composable
fun SeeMoreDetailsHeader(modifier: Modifier, text: Int, onMovieDetailsClick:()->Unit){
    val intSource = remember{
        MutableInteractionSource()
    }
    Row(Modifier.padding(horizontal = 24.dp).fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.Top){
    Row(Modifier.fillMaxWidth(),horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically) {
        Text(text = stringResource(text),
            color = Color.White,
            fontSize = 18.sp,
            fontFamily = jakartaBold
        )

            Text(text = "See More",
                Modifier.clickable(enabled = true, onClick = onMovieDetailsClick, interactionSource = intSource),
                color = PrimaryRed,
                fontSize = 14.sp

            )
        }
    }

}

@Composable
fun MainHeader(modifier: Modifier,
               mainIcon:Int,
               onMainIconClick:()->Unit,
               title: String,
               reason: Reason){

    Row(modifier=modifier.fillMaxWidth()
        .background(MainBackgroundColor)
       ,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically) {
        Row(Modifier,
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically) {
            when(reason){
                Reason.Search->{

                    Box(Modifier.size(36.dp)
                        .background(PrimaryRed)

                       ,
                        contentAlignment = Alignment.Center) {
                        Icon(painter = painterResource(mainIcon),
                            contentDescription = null,
                            Modifier.size(12.dp)
                                .clickable(enabled = true,
                                    onClick = {onMainIconClick()}),
                            tint = Color.Unspecified)
                    }

                }
                Reason.Sharing->{
                    Box(Modifier.size(36.dp)
                        .background(PrimaryRed),
                        contentAlignment = Alignment.Center){
                        Icon(painter = painterResource(mainIcon),
                            contentDescription = null,
                            Modifier.size(12.dp)
                                .clickable(enabled = true,
                                    onClick = {onMainIconClick()}),
                            tint = Color.Unspecified)
                    }

                }
            }

            Text(text = title,
                color = Color.White,
                fontSize = 18.sp,
                fontFamily = jakartaSemiBold
            )
        }
        Row( horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            when(reason){
                Reason.Search->{
                    Icon(
                        painter = painterResource(R.drawable.search_icon),
                        contentDescription = null,
                        Modifier.padding(14.dp),
                        tint = Color.White)
                    Icon(painter = painterResource(R.drawable.notification_icon),
                        contentDescription = null,
                        Modifier.padding(14.dp),
                        tint = Color.White)
                    Box(Modifier.size(44.dp)
                        .background(color = PurpleFF, shape = RoundedCornerShape(100)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(painter = painterResource(R.drawable.profile_logo),
                            contentDescription = null,
                            Modifier.size(12.dp),
                            tint = Red69
                        )
                    }
                }
                Reason.Sharing->{
                    Icon(painter = painterResource(R.drawable.share_icon),
                        contentDescription = null,
                        Modifier.padding(10.dp),
                        tint = Color.White)
                    Box(Modifier.size(32.dp)
                        .background(color = PurpleFF, shape = RoundedCornerShape(100)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(painter = painterResource(R.drawable.profile_blank),
                            contentDescription = null,
                            Modifier.size(12.dp),
                            tint = Red69
                        )
                    }
                }
            }
        }
    }

}

@Composable
fun PlayButton(onPlayClick:()-> Unit){
    FilledTonalButton(onClick = onPlayClick,
        Modifier
            .dropShadow(
            shape =ShapeDefaults.ExtraLarge,
            shadow = androidx.compose.ui.graphics.shadow.Shadow(
                radius =10.dp,
        color = PrimaryRed.copy(alpha = 0.3f),
        offset = DpOffset(x=(0).dp,y=(5).dp)
    )),
        shape= ShapeDefaults.ExtraLarge,
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = PrimaryRed
        ),
        contentPadding = PaddingValues(vertical = 14.dp, horizontal = 24.dp)) {
        Row(Modifier,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,) {
            Icon(imageVector = ImageVector.vectorResource(R.drawable.play_icon),
                contentDescription = null,
                tint = Color.White)
            Text(text = "Play",
                fontFamily=jakartaBold,
                fontSize = 14.sp,
                color = Color.White)
        }
    }
}

@Composable
fun AddListButton(onPlayClick:()-> Unit){
    FilledTonalButton(onClick = onPlayClick,
        Modifier,
        shape= ShapeDefaults.ExtraLarge,
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor =PrimaryLightGrayColor
        ),
        border = BorderStroke(width = 1.dp, LighterGray),
        contentPadding = PaddingValues(vertical = 14.dp, horizontal = 24.dp)
    ) {
        Row(Modifier,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,) {

            Text(text = "+  My List",
                fontFamily=jakartaBold,
                fontSize = 14.sp,
                color = Color.White)
        }
    }
}