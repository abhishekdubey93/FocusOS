package com.abhi.focusos.screens.main

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.abhi.focusos.components.BottomBar
import com.abhi.focusos.screens.ai.AiScreen
import com.abhi.focusos.screens.notes.NotesScreen
import com.abhi.focusos.screens.profile.ProfileScreen
import com.abhi.focusos.screens.study.StudyScreen
import androidx.compose.foundation.layout.padding
@Composable
fun MainScreen() {

    var selected by remember {
        mutableIntStateOf(0)
    }

    Scaffold(

        bottomBar = {

            BottomBar(

                selected = selected,

                onSelected = {

                    selected = it

                }

            )

        }

    ) { padding ->

        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            when (selected) {

                0 -> DashboardScreen()

                1 -> StudyScreen()

                2 -> AiScreen()

                3 -> NotesScreen()

                4 -> ProfileScreen()

            }

        }

    }

}