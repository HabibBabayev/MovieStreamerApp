package com.example.moviestreamerapp.customLayouts

import android.R.attr.fontFamily
import android.R.attr.label
import android.R.attr.radius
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
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarScrollBehavior
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldColors
import androidx.compose.remote.creation.dsl.horizontalWeight
import androidx.compose.remote.creation.dsl.round
import androidx.compose.remote.creation.dsl.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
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
import androidx.compose.ui.graphics.Brush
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
import androidx.compose.ui.unit.Dp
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
import com.example.moviestreamerapp.ui.theme.OutlinedTextFieldColors
import com.example.moviestreamerapp.ui.theme.PrimaryLightGrayColor
import com.example.moviestreamerapp.ui.theme.PrimaryRed
import com.example.moviestreamerapp.ui.theme.PurpleFF
import com.example.moviestreamerapp.ui.theme.Red69
import com.example.moviestreamerapp.ui.theme.dropShadowCustom
import com.example.moviestreamerapp.ui.theme.jakartaBold
import com.example.moviestreamerapp.ui.theme.jakartaMedium
import com.example.moviestreamerapp.ui.theme.jakartaSemiBold
import com.google.api.Backend

@Composable
fun MovieCardItem(item: MovieDetails,onMovieClick:(id:Int?)-> Unit,index:Int?,listLogo:Int?){

    Card(
        Modifier.width(155.dp)
            .height(240.dp)
            .clip(RectangleShape)

            .clickable(enabled = true, onClick = {onMovieClick(item.id)}),
        shape = ShapeDefaults.Small,
        elevation = CardDefaults.cardElevation(pressedElevation = .1.dp, hoveredElevation = 10.dp, disabledElevation = 24.dp)
    ) {
        Box(Modifier.fillMaxSize()) {
            AsyncImage(model ="https://image.tmdb.org/t/p/w500${item.posterPath}", contentDescription = item.title,
                Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop

            )
            Box(Modifier.fillMaxSize().background(brush = Brush.verticalGradient(colors=listOf(
                MainBackgroundColor.copy(0.4f),
                MainBackgroundColor.copy(0.2f),
                MainBackgroundColor.copy(0.8f)
            ))))
            Row(Modifier.wrapContentSize()
                .align(Alignment.TopStart)
                .dropShadow(
                    shape =ShapeDefaults.ExtraLarge,
                    shadow = androidx.compose.ui.graphics.shadow.Shadow(
                        radius =10.dp,
                        color = Color.Black.copy(alpha = 0.3f),
                        offset = DpOffset(x=(0).dp,y=(-5).dp)
                    ))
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
            if (index!=null && listLogo!=null ){
            Row(Modifier.fillMaxWidth()
                .padding(8.dp)
                .align(Alignment.BottomCenter)
                ,
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Text(text = "#${index.toString()}",
                    color = PurpleFF,
                    fontFamily = jakartaBold,
                    fontSize = 18.sp,
                    lineHeight = 24.sp)
                Icon(painterResource(listLogo),
                    contentDescription = null,
                    Modifier.size(15.dp),
                    tint=Color.White
                    )

            }}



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
            Text(text = "See All",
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
               onSearchClick:()->Unit,
               title: String,
               reason: Reason){

    Row(modifier=modifier.fillMaxWidth(),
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
                    Box(Modifier.size(44.dp),
                        contentAlignment = Alignment.CenterStart){
                        Icon(painter = painterResource(mainIcon),
                            contentDescription = null,
                            Modifier.size(24.dp)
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
                        Modifier.padding(14.dp)
                            .clickable(enabled = true, onClick = {onSearchClick()}),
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
fun CustomSearchField(searchState: TextFieldState){
    Row(Modifier.fillMaxWidth().height(60.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
Box(Modifier.weight(1f).border(1.dp,PrimaryLightGrayColor).height(60.dp)) {
    OutlinedTextField(
        state = searchState,
        leadingIcon ={Icon(painterResource(R.drawable.search_icon),contentDescription = null,
            Modifier.size(17.dp),
        )},
        modifier= Modifier.fillMaxSize().border(1.dp,PrimaryLightGrayColor),
        colors = OutlinedTextFieldColors().copy(focusedTextColor = PurpleFF, unfocusedTextColor = PurpleFF,
            unfocusedLeadingIconColor = PurpleFF,
            focusedLeadingIconColor = PurpleFF,
            focusedIndicatorColor = PurpleFF,
            unfocusedPlaceholderColor = PurpleFF,
            focusedPlaceholderColor = PurpleFF,
            unfocusedContainerColor = PrimaryLightGrayColor,
            focusedContainerColor = PrimaryLightGrayColor,
            cursorColor = PurpleFF),
        placeholder = {
            Text(text = "Search",
                fontSize = 16.sp,
                fontFamily=jakartaMedium)
        }
    )
}

        Box(Modifier.fillMaxHeight()
            .width(60.dp)
            .background(PrimaryLightGrayColor)
            .clickable(
                enabled = true,
                onClick = {}
            ),contentAlignment = Alignment.Center) {
            Icon(painter = painterResource(R.drawable.filter_icon),
                contentDescription = null,
                Modifier.size(18.dp),
                tint = PrimaryRed)
        }
    }

}

@Composable
fun CustomButton(modifier: Modifier,containerColor:Color,contentColor:Color,onPlayClick:()-> Unit, horizontalPadding: Dp, verticalPadding: Dp, title: String,icon:Int){
    FilledTonalButton(onClick = onPlayClick,
        modifier.dropShadowCustom(containerColor),
        shape= ShapeDefaults.ExtraLarge,
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = containerColor
        ),
        contentPadding = PaddingValues(vertical = verticalPadding, horizontal = horizontalPadding)) {
        Row(Modifier,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,) {
            Icon(imageVector = ImageVector.vectorResource(icon),
                contentDescription = null,
                tint = contentColor)
            Text(text = title,
                fontFamily=jakartaBold,
                fontSize = 14.sp,
                color = contentColor)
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
@Composable
fun CategoryButtonItem(onClick:()->Unit,title:String,isActive: Boolean){
    if (isActive){
        Button(onClick,
            colors = ButtonColors(containerColor = PrimaryRed,
                contentColor = Color.White,
                disabledContainerColor = PrimaryLightGrayColor,
                disabledContentColor = PurpleFF)
        ){

            Text(text = title,
                fontFamily=jakartaMedium,
                fontSize = 14.sp,
            )


        }
    }else {
        Button(onClick,
            colors = ButtonColors(containerColor = PrimaryRed,
                contentColor = Color.White,
                disabledContainerColor = PrimaryLightGrayColor,
                disabledContentColor = PurpleFF)
        ){

            Text(text = title,
                fontFamily=jakartaMedium,
                fontSize = 14.sp,
            )


        }
    }

}

