package com.example.jetpacktutorial.ui.theme.login

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpacktutorial.R
import com.example.jetpacktutorial.ui.theme.Lexend

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    viewModel: LoginViewModel = remember { LoginViewModel() }
) {
    // Remember manual ViewModel instance (you asked for remember + manual disposal)
    val inputState by viewModel.inputState.collectAsState()
    val apiState by viewModel.apiState.collectAsState()
    val context = LocalContext.current

    // Show Toast only for non-validation messages (i.e., when no email/password error flags)
    LaunchedEffect(apiState) {
        if (apiState is LoginApiState.Error) {
            Toast.makeText(context, (apiState as LoginApiState.Error).message, Toast.LENGTH_SHORT).show()
        }
        if (apiState is LoginApiState.Success) {
            Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
            onLoginSuccess()
        }
    }

    // Navigate on success
//    LaunchedEffect(uiState.loginSuccess) {
//        if (uiState.loginSuccess) {
//            onLoginSuccess()
//        }
//    }

    // Dispose ViewModel when screen leaves composition
    DisposableEffect(Unit) {
        onDispose {
            // calling public onCleared() to clean up coroutines (you made it public)
            viewModel.onCleared()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(WindowInsets.navigationBars.asPaddingValues()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Top Image & Title
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.loginbg2),
                contentDescription = "",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds
            )
            Text(
                text = "SafeNext",
                color = Color.White,
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Welcome Back!",
            color = Color(0xFF5F5BD5),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.SemiBold,
            fontSize = 24.sp
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Please login first to start LOTO application",
            style = TextStyle(fontSize = 14.sp, color = Color.Gray, fontFamily = Lexend),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(30.dp))

        // Email
        Text(
            text = "Email Address",
            modifier = Modifier
                .align(Alignment.Start)
                .padding(start = 23.dp, bottom = 10.dp),
            style = TextStyle(fontSize = 16.sp, color = Color.Black),
            fontFamily = Lexend
        )
        CustomTextField(
            value = inputState.email,
            onValueChange = { viewModel.updateEmail(it) },
            placeholder = "Enter Email Address",
            isError = inputState.emailError != null
        )

        // Show email error inline (only when emailError true)
        inputState.emailError?.let {
            Text(it, color = Color.Red, fontSize = 12.sp, modifier = Modifier.padding(start = 23.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Password
        Text(
            text = "Password",
            fontFamily = Lexend,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(start = 23.dp, bottom = 10.dp),
            style = TextStyle(fontSize = 16.sp, color = Color.Black)
        )
        CustomTextField(
            value = inputState.password,
            onValueChange = { viewModel.updatePassword(it) },
            placeholder = "Enter Password",
            isError = inputState.passwordError != null,
            isPassword = true,
            passwordVisible = inputState.passwordVisible,
            onPasswordToggle = { viewModel.togglePasswordVisibility() }
        )

        inputState.passwordError?.let {
            Text(it, color = Color.Red, fontSize = 12.sp, modifier = Modifier.padding(start = 23.dp))
        }

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(
            onClick = { /* Forgot password */ },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text(
                text = "Forget Password ?",
                color = Color(0xFF383777),
                fontFamily = Lexend,
                style = TextStyle(textDecoration = TextDecoration.Underline),
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )
        }

        // Login Button
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 28.dp, start = 23.dp, end = 23.dp)
        ) {
            Button(
                onClick = { viewModel.onLoginClick() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp)
                    .align(Alignment.BottomCenter),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5C3DFF)),
                shape = RoundedCornerShape(50.dp)
            ) {
                Text("Log In", fontSize = 16.sp, color = Color.White, fontFamily = Lexend)
            }


            Spacer(modifier = Modifier.height(8.dp))

            // show a small loading indicator above the button when loading
            if (apiState is LoginApiState.Loading) {
                CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp))
            }
        }
    }
}

/** Custom text field used in the screen (keeps visual behavior you had previously) */
@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isError: Boolean = false,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onPasswordToggle: (() -> Unit)? = null
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        textStyle = TextStyle(
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = Lexend,
            color = Color.Black,
        ),
        visualTransformation = if (isPassword && !passwordVisible) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        decorationBox = { innerTextField ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(Color.White, RoundedCornerShape(50.dp))
                    .border(
                        width = 0.5.dp,
                        color = if (isError) Color.Red else Color(0xFF76747E),
                        shape = RoundedCornerShape(50.dp)
                    )
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                if (value.isEmpty()) {
                    Text(
                        text = placeholder,
                        fontSize = 15.sp,
                        color = Color.LightGray,
                        fontFamily = Lexend
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        innerTextField()
                    }
                    if (isPassword && onPasswordToggle != null) {
                        IconButton(onClick = onPasswordToggle) {
                            val icon = if (passwordVisible)
                                painterResource(android.R.drawable.ic_menu_view)
                            else
                                painterResource(R.drawable.iconpass)

                            Icon(
                                painter = icon,
                                contentDescription = null,
                                modifier = Modifier.size(25.dp),
                                tint = Color(0xFFD9D9D9)
                            )
                        }
                    }
                }
            }
        },
        modifier = Modifier.padding(horizontal = 16.dp)
    )
}
