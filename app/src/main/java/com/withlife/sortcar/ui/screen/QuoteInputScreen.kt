package com.withlife.sortcar.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

/**
 * 견적 입력 화면
 * - 차량 사이즈 선택 (VehicleSizeSelector)
 * - 화물(물류) 사이즈/중량 입력 (CargoSizeInput)
 * - 견적 요청
 */
@Composable
fun QuoteInputScreen(
    onRequestQuote: () -> Unit = {},
) {
    // TODO: 입력 UI 및 견적 요청 버튼 구현
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(text = "배차 견적", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(text = "견적 입력 화면 (준비 중)")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun QuoteInputScreenPreview() {
    QuoteInputScreen()
}
