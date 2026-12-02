package com.withlife.sortcar.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * 견적 결과 화면
 * - 추천 차량, 예상 금액 등 표시
 */
@Composable
fun QuoteResultScreen(
    onBack: () -> Unit = {},
) {
    // TODO: 견적 결과 표시 구현
    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center,
        ) {
            Text(text = "견적 결과 화면 (준비 중)")
        }
    }
}
