package com.example.mybookshelfcarlos.screens.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mybookshelfcarlos.R
import com.example.mybookshelfcarlos.ui.theme.Main
import com.example.mybookshelfcarlos.ui.theme.Secondary
import com.example.mybookshelfcarlos.ui.theme.TextPrimary

@Composable
fun LoginBody(
    userName: String,
    password: String,
    message: String,
    onUserNameChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRegister: () -> Unit,
    onLogin: () -> Unit,
    onGoogleLogin: () -> Unit
) {

    var passVisibility by rememberSaveable { mutableStateOf(false) }

    val isLoginEnabled = userName.isNotBlank() && password.isNotBlank()

    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Main,
        unfocusedBorderColor = Secondary,
        focusedLabelColor = Main,
        cursorColor = Main
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = userName,
            onValueChange = onUserNameChange,
            label = {
                Text("Usuario o correo electrónico")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            colors = textFieldColors
        )

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = password,
            onValueChange = onPasswordChange,
            label = {
                Text("Contraseña")
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            visualTransformation = if (passVisibility) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            trailingIcon = {
                IconButton(
                    onClick = {
                        passVisibility = !passVisibility
                    }
                ) {
                    Icon(
                        painter = painterResource(
                            if (passVisibility) {
                                R.drawable.ic_visible
                            } else {
                                R.drawable.ic_not_visible
                            }
                        ),
                        contentDescription = "Mostrar u ocultar contraseña",
                        tint = Main
                    )
                }
            },
            colors = textFieldColors
        )

        Spacer(modifier = Modifier.height(22.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedButton(
                modifier = Modifier.weight(1f),
                onClick = onRegister,
                enabled = isLoginEnabled
            ) {
                Text("Registrarse")
            }

            Button(
                modifier = Modifier.weight(1f),
                onClick = onLogin,
                enabled = isLoginEnabled,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Main
                )
            ) {
                Text("Iniciar sesión")
            }
        }

        if (message.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = message,
                fontSize = 12.sp,
                color = TextPrimary
            )
        }

        Spacer(modifier = Modifier.height(26.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                color = Secondary
            )

            Text(
                text = "O CONTINÚA CON",
                fontSize = 11.sp,
                color = TextPrimary
            )

            HorizontalDivider(
                modifier = Modifier.weight(1f),
                color = Secondary
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = onGoogleLogin
        ) {
            Text(
                text = "G",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4285F4)
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = "Continuar con Google",
                color = TextPrimary
            )
        }
    }
}
