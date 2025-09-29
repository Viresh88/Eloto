package com.example.jetpacktutorial.network

import com.example.jetpacktutorial.ui.theme.login.LoginReqModel
import com.example.jetpacktutorial.ui.theme.login.LoginResModel
import retrofit2.Response

import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("user/api/v1/userLogin")
    suspend fun login(@Body loginReq: LoginReqModel) : Response<LoginResModel>
}
