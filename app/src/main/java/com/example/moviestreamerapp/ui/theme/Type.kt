package com.example.moviestreamerapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import com.example.moviestreamerapp.R

// Set of Material typography styles to start with
val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)
val notoRegular= FontFamily(
    Font(R.font.noto_regular, FontWeight.Normal))
val notoSemiBold= FontFamily(
    Font(R.font.noto_semibold, FontWeight.SemiBold))
val notoBold= FontFamily(
    Font(R.font.noto_bold, FontWeight.Bold))
val notoExtraBold= FontFamily(
    Font(R.font.noto_extrabold, FontWeight.ExtraBold))
val notoMedium= FontFamily(
    Font(R.font.noto_medium, FontWeight.Medium))
val notoLight= FontFamily(
    Font(R.font.noto_light, FontWeight.Light))


val jakartaLight= FontFamily(
    Font(R.font.jakarta_light, FontWeight.Light))
val jakartaMedium= FontFamily(
    Font(R.font.jakarta_medium, FontWeight.Medium))
val jakartaBold= FontFamily(
    Font(R.font.jakarta_bold, FontWeight.Bold))
val jakartaSemiBold= FontFamily(
    Font(R.font.jakarta_sans_semibold, FontWeight.SemiBold))
val jakartaExtaBold= FontFamily(
    Font(R.font.jakarta_extrabold, FontWeight.ExtraBold))

val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)