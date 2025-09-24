package com.example.menusencompose.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF0B63E5),
    onPrimary = Color.White,
    secondary = Color(0xFF006B5A),
    background = Color(0xFFF5F7FA),
    surface = Color.White,
    onBackground = Color(0xFF222222),
)

@Composable
fun MenusEnComposeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = androidx.compose.material3.Typography(),
        shapes = androidx.compose.material3.Shapes(),
        content = content
    )
}

