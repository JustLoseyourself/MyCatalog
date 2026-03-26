package com.justloseyourself.mycatalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.justloseyourself.mycatalog.core.designsystem.MyCatalogTheme
import com.justloseyourself.mycatalog.navigation.CatalogNavGraph
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCatalogTheme {
                CatalogNavGraph()
            }
        }
    }
}