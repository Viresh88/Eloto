package com.example.jetpacktutorial.ui.theme.login


data class LoginUiStateModel(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val passwordVisible: Boolean = false
)

