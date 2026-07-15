package com.abhi.focusos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.abhi.focusos.navigation.AppNavigation
import com.abhi.focusos.ui.theme.FocusOSTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            FocusOSTheme {
                AppNavigation()
            }
        }
    }
}