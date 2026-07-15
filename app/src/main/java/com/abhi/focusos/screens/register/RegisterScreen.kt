package com.abhi.focusos.screens.register

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.abhi.focusos.components.AppTextField
import com.abhi.focusos.components.PasswordTextField
import com.abhi.focusos.components.PrimaryButton
import com.abhi.focusos.model.Routes
import com.abhi.focusos.viewmodel.AuthViewModel

@Composable
fun RegisterScreen(
    navController: NavController
) {

    val context = LocalContext.current

    val authViewModel: AuthViewModel = viewModel()

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Create Account 🚀",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(30.dp))

        AppTextField(
            value = name,
            onValueChange = { name = it },
            label = "Full Name"
        )

        Spacer(modifier = Modifier.height(16.dp))

        AppTextField(
            value = email,
            onValueChange = { email = it },
            label = "Email"
        )

        Spacer(modifier = Modifier.height(16.dp))

        PasswordTextField(
            value = password,
            onValueChange = { password = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        PrimaryButton(
            text = "Create Account"
        ) {

            if (name.isBlank() || email.isBlank() || password.isBlank()) {

                Toast.makeText(
                    context,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT
                ).show()

                return@PrimaryButton
            }

            authViewModel.register(

                email = email,

                password = password,

                onSuccess = {

                    Toast.makeText(
                        context,
                        "Account Created Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.LOGIN) {
                            inclusive = true
                        }
                    }

                },

                onFailure = {

                    Toast.makeText(
                        context,
                        it,
                        Toast.LENGTH_LONG
                    ).show()

                }

            )

        }

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(
            onClick = {
                navController.popBackStack()
            }
        ) {

            Text("Already have an account? Login")

        }

    }

}

