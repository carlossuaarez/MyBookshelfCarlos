
package com.example.mybookshelfcarlos.screens.login

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mybookshelfcarlos.R
import com.example.mybookshelfcarlos.ui.theme.Background
import com.example.mybookshelfcarlos.ui.theme.Main
import com.example.mybookshelfcarlos.ui.theme.TextPrimary
import com.example.mybookshelfcarlos.screens.login.LoginViewModel

@Composable
fun LoginScreen(
    loginViewModel: LoginViewModel,
    doLogin: (String) -> Unit
) {

    val userName by loginViewModel.userName.observeAsState("")
    val password by loginViewModel.password.observeAsState("")
    var message by rememberSaveable { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .safeDrawingPadding()
            .imePadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp, end = 12.dp),
            contentAlignment = Alignment.TopEnd
        ) {
            IconButton(
                onClick = {
                    (context as? Activity)?.finish()
                }
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_close),
                    contentDescription = "Cerrar aplicación",
                    tint = Main
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(8.dp))

            Image(
                painter = painterResource(R.drawable.logo_mybookshelf),
                contentDescription = "Logo de MyBookshelf",
                modifier = Modifier.size(155.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "MyBookshelf",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Main
            )

            Text(
                text = "Tu biblioteca personal",
                fontSize = 14.sp,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(28.dp))

            LoginBody(
                userName = userName,
                password = password,
                message = message,
                onUserNameChange = {
                    loginViewModel.onLoginChange(it, password)
                    message = ""
                },
                onPasswordChange = {
                    loginViewModel.onLoginChange(userName, it)
                    message = ""
                },
                onRegister = {
                    message = "El registro estará disponible próximamente."
                },
                onLogin = {
                    doLogin(userName.trim())
                },
                onGoogleLogin = {
                    message = "El acceso con Google estará disponible próximamente."
                }
            )
        }
/*
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp),
            text = "Versión 1.0.0 · Carlos Suarez",
            fontSize = 12.sp,
            color = TextPrimary,
            textAlign = TextAlign.Center
        )*/
    }
}
