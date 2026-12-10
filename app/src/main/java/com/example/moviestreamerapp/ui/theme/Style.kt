package com.example.moviestreamerapp.ui.theme

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.tween
import androidx.compose.foundation.text.input.TextFieldTextStyles
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ButtonColorStyle(): IconButtonColors{
    val color=IconButtonColors(
        containerColor = PrimaryDarkGrayColor,
        contentColor = Color.Black,
        disabledContentColor = Color.Unspecified,
        disabledContainerColor = PrimaryDarkGrayColor
    )
    return color
}
//@Composable
//fun DefaultShadow():{
//
//}
@Composable
fun OutlinedTextFieldColors(): TextFieldColors{
    val color= TextFieldDefaults.colors(
        unfocusedLeadingIconColor = LighterGray,
        unfocusedPlaceholderColor = LighterGray,
        disabledLeadingIconColor = LighterGray,
        cursorColor = LighterGray,
        disabledIndicatorColor = Color.Transparent,
        focusedIndicatorColor = Color.Transparent,
        errorIndicatorColor = Color.Unspecified,
        unfocusedContainerColor = PrimaryLightGrayColor,
        focusedContainerColor = PrimaryLightGrayColor,
        unfocusedIndicatorColor = PrimaryLightGrayColor,



    )
    return color
}
@Composable
fun forgotPassFieldColor()=OutlinedTextFieldDefaults.colors(
    focusedContainerColor = PrimaryLightGrayColor,
    unfocusedContainerColor = PrimaryLightGrayColor,
    focusedBorderColor = LighterGray,
    unfocusedBorderColor = LighterGray,
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,
    cursorColor = LighterGray

)
val darkOverlay=Brush.verticalGradient(colors=listOf(
    MainBackgroundColor.copy(0.5f),
    MainBackgroundColor.copy(0.1f),
    MainBackgroundColor.copy(0.6f)
))
val authTextFieldTextStyle=TextStyle(color = LighterGray, fontFamily = notoRegular, fontWeight = FontWeight.W400)
fun <T>AnimateChanges(timeMillis: Int): AnimationSpec<T> {
    val animateTo: AnimationSpec<T> = tween(
        durationMillis = timeMillis
    )
    return animateTo
}
fun Modifier.dropShadowCustom(containerColor: Color): Modifier {
   return if (containerColor==PrimaryRed){
        this.dropShadow(
            shape =ShapeDefaults.ExtraLarge,
            shadow = androidx.compose.ui.graphics.shadow.Shadow(
                radius =10.dp,
                color = containerColor.copy(alpha = 0.3f),
                offset = DpOffset(x=(0).dp,y=(5).dp)
            ))
    } else this


}
val categoryButtonStyle=TextStyle(color = Color.White, fontSize = 14.sp, fontFamily = jakartaMedium)
fun Double?.roundToOneDigits(): String{
   return this?.let {
       "%.1f".format(it)
   }?:"0.00"
}

fun categoryButtonColor(isActive:Boolean)= if (isActive){
    ButtonColors(
        containerColor = PrimaryRed,
        contentColor = Color.White,
        disabledContainerColor = PrimaryRed,
        disabledContentColor = Color.White)
} else {
    ButtonColors(
        containerColor = PrimaryLightGrayColor,
        contentColor = PurpleFF,
        disabledContainerColor = PrimaryLightGrayColor,
        disabledContentColor = PurpleFF
    )
}





