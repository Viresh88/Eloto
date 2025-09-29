package com.example.jetpacktutorial.ui.theme.login

data class LoginResModel(
    val status:Int,
    val message:String,
    val token: String,
    val userData: UserData
)

data class UserData(
    val username: String,
    val userid: String,
    val rolename: String
)
