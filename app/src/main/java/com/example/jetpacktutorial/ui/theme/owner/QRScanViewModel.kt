package com.example.jetpacktutorial.ui.theme.owner

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request

class QRScanViewModel : ViewModel() {
    var data by mutableStateOf<ApiResponse?>(null)

    var isLoading by mutableStateOf(false)

    var errorMessage by mutableStateOf<String?>(null)


    fun fetchDataFromLink(link: String) {
        viewModelScope.launch {
            isLoading = true

            try {
                Log.d("tag", "Fetching data from: $link")

                val result = withContext(Dispatchers.IO) {
                    val client = OkHttpClient()
                    val request = Request.Builder()
                        .url(link)
                        .build()

                    val response = client.newCall(request).execute()

                    if (!response.isSuccessful) {
                        throw Exception("HTTP error: ${response.code}")
                    }

                    response.body?.string() ?: throw Exception("Empty response body")
                }

                val gson = Gson()
                data = gson.fromJson(result, ApiResponse::class.java)

            } catch (e: Exception) {
                errorMessage = e.message
            } finally {
                isLoading = false
            }
        }
    }
}