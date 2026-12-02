package com.withlife.sortcar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.withlife.sortcar.ui.navigation.SortCarNavHost
import com.withlife.sortcar.ui.theme.SortCarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SortCarTheme {
                SortCarNavHost()
            }
        }
    }
}
