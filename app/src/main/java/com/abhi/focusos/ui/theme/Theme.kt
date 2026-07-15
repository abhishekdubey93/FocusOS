package com.abhi.focusos.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(

    primary = Primary,
    secondary = Secondary,

    background = Background,
    surface = Surface,
    surfaceVariant = SurfaceVariant,

    onPrimary = White,
    onSecondary = White,
    onBackground = White,
    onSurface = White

)

private val LightColorScheme = lightColorScheme(

    primary = Primary,
    secondary = Secondary,

    background = White,
    surface = White,

    onPrimary = White,
    onSecondary = White,
    onBackground = Black,
    onSurface = Black

)

@Composable
fun FocusOSTheme(

    darkTheme: Boolean = isSystemInDarkTheme(),

    content: @Composable () -> Unit

) {

    MaterialTheme(

        colorScheme =
            if (darkTheme)
                DarkColorScheme
            else
                LightColorScheme,

        typography = Typography,

        content = content

    )

}