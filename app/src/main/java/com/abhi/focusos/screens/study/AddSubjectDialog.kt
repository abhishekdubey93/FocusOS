package com.abhi.focusos.screens.study

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddSubjectDialog(
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {

    var name by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }

    AlertDialog(

        onDismissRequest = onDismiss,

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
                        Text("Subject Name")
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

                        onSave(
                            name,
                            duration
                        )

                    }

                }
            ) {

                Text("Save")

            }

        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {

                Text("Cancel")

            }

        }

    )

}