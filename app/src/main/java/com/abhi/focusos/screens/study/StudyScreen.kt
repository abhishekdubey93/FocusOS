package com.abhi.focusos.screens.study

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.abhi.focusos.model.Subject
import com.abhi.focusos.viewmodel.StudyViewModel

@Composable
fun StudyScreen() {

    val viewModel: StudyViewModel = viewModel()

    val subjects by viewModel.subjects.collectAsState()

    var showDialog by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }

    val completed = subjects.count { it.completed }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Button(
            onClick = {
                showDialog = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Icon(Icons.Default.Add, null)

            Spacer(modifier = Modifier.width(8.dp))

            Text("Add Subject")

        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Completed : $completed / ${subjects.size}",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {

            items(subjects) { subject ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),

                        verticalAlignment = Alignment.CenterVertically,

                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Checkbox(

                                checked = subject.completed,

                                onCheckedChange = {

                                    viewModel.updateSubject(
                                        subject.copy(
                                            completed = it
                                        )
                                    )

                                }

                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Column {

                                Text(
                                    text = subject.name,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(subject.duration)

                            }

                        }

                        IconButton(
                            onClick = {

                                viewModel.deleteSubject(subject)

                            }
                        ) {

                            Icon(
                                Icons.Default.Delete,
                                contentDescription = null
                            )

                        }

                    }

                }

            }

        }

    }

    if (showDialog) {

        AlertDialog(

            onDismissRequest = {

                showDialog = false

            },

            title = {

                Text("Add Subject")

            },

            text = {

                Column {

                    OutlinedTextField(
                        value = name,
                        onValueChange = {
                            name = it
                        },
                        label = {
                            Text("Subject")
                        }
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = duration,
                        onValueChange = {
                            duration = it
                        },
                        label = {
                            Text("Duration")
                        }
                    )

                }

            },

            confirmButton = {

                Button(
                    onClick = {

                        if (name.isNotBlank() && duration.isNotBlank()) {

                            viewModel.addSubject(
                                name,
                                duration
                            )

                            name = ""
                            duration = ""

                            showDialog = false

                        }

                    }
                ) {

                    Text("Save")

                }

            },

            dismissButton = {

                TextButton(
                    onClick = {

                        showDialog = false

                    }
                ) {

                    Text("Cancel")

                }

            }

        )

    }

}

