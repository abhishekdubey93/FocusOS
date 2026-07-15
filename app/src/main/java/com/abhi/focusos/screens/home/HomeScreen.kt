package com.abhi.focusos.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.abhi.focusos.components.cards.FeatureCard

@Composable
fun HomeScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "👋 Good Evening",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Welcome to FocusOS",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(10.dp))

        FeatureCard(
            title = "AI Assistant",
            subtitle = "Ask anything, study, code and plan your day.",
            emoji = "🤖"
        )

        FeatureCard(
            title = "Study Hub",
            subtitle = "Notes, PYQs, Timetable and Quiz.",
            emoji = "📚"
        )

        FeatureCard(
            title = "Tasks & Reminders",
            subtitle = "Stay organized with reminders and alarms.",
            emoji = "⏰"
        )

        FeatureCard(
            title = "Calendar",
            subtitle = "Manage your schedule efficiently.",
            emoji = "📅"
        )

        FeatureCard(
            title = "Profile",
            subtitle = "View and edit your personal details.",
            emoji = "👤"
        )
    }
}