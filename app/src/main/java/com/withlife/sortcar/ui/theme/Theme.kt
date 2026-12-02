package com.withlife.sortcar.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// TODO: 브랜드 색상/타이포그래피 정의
private val LightColors = lightColorScheme()

@Composable
fun SortCarTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content,
    )
}
