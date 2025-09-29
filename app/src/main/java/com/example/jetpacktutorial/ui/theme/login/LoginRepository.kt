package com.example.jetpacktutorial.ui.theme.login

import com.example.jetpacktutorial.network.ApiClient
import retrofit2.Response


class LoginRepository {

    suspend fun loginAPI(request: LoginReqModel) : Response<LoginResModel> {
        return ApiClient.apiService.login(request)
    }
}