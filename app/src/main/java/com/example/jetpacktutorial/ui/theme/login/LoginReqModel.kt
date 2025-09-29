package com.example.jetpacktutorial.ui.theme.login

import com.google.gson.annotations.SerializedName

data class LoginReqModel(
    @SerializedName("name") val name: String,
    @SerializedName("password") val password: String,
    @SerializedName("secretCode") val secretCode: String,
    @SerializedName("macId") val macId: String,
    @SerializedName("fcmToken") val fcmToken: String,
)

