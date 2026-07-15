package com.abhi.focusos.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NoteAlt
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun BottomBar(
    selected: Int,
    onSelected: (Int) -> Unit
) {

    NavigationBar {

        NavigationBarItem(
            selected = selected == 0,
            onClick = { onSelected(0) },
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = selected == 1,
            onClick = { onSelected(1) },
            icon = { Icon(Icons.Default.MenuBook, null) },
            label = { Text("Study") }
        )

        NavigationBarItem(
            selected = selected == 2,
            onClick = { onSelected(2) },
            icon = { Icon(Icons.Default.SmartToy, null) },
            label = { Text("AI") }
        )

        NavigationBarItem(
            selected = selected == 3,
            onClick = { onSelected(3) },
            icon = { Icon(Icons.Default.NoteAlt, null) },
            label = { Text("Notes") }
        )

        NavigationBarItem(
            selected = selected == 4,
            onClick = { onSelected(4) },
            icon = { Icon(Icons.Default.Person, null) },
            label = { Text("Profile") }
        )
    }
}