package com.abhi.focusos.screens.main

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.abhi.focusos.components.DashboardCard
import com.abhi.focusos.components.GreetingCard
import com.abhi.focusos.components.ProgressCard
import com.abhi.focusos.components.QuickActionCard

data class DashboardItem(
    val emoji: String,
    val title: String,
    val description: String
)

@Composable
fun DashboardScreen() {

    val items = listOf(

        DashboardItem("🤖","AI Assistant","Ask anything"),

        DashboardItem("📚","Study Planner","Manage Study"),

        DashboardItem("📝","Notes","Save Notes"),

        DashboardItem("📅","Calendar","Upcoming Events"),

        DashboardItem("⏰","Reminder","Important Tasks"),

        DashboardItem("👤","Profile","Your Account")

    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        item { GreetingCard() }

        item { Spacer(Modifier.height(16.dp)) }

        item { ProgressCard() }

        item { Spacer(Modifier.height(16.dp)) }

        item { QuickActionCard() }

        item {

            Spacer(Modifier.height(20.dp))

        }

        item {

            LazyVerticalGrid(

                columns = GridCells.Fixed(2),

                modifier = Modifier.height(500.dp)

            ) {

                items(items) { item ->

                    DashboardCard(

                        title = item.title,

                        description = item.description,

                        emoji = item.emoji

                    )

                }

            }

        }

    }

}