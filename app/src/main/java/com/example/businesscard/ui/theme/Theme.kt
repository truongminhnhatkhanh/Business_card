package com.example.businesscard.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Định nghĩa bảng màu cho Dark Mode (Material 3)
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF3DDC84), // Màu xanh Android
    secondary = Color(0xFF073042),
    tertiary = Color(0xFF006D3B)
)

// Định nghĩa bảng màu cho Light Mode (Material 3)
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF073042),
    secondary = Color(0xFF3DDC84),
    tertiary = Color(0xFF006D3B)
)

@Composable
fun BusinessCardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Đảm bảo bạn đã có file Type.kt
        content = content
    )
}