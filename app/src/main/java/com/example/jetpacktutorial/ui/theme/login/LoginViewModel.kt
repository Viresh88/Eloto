package com.example.jetpacktutorial.ui.theme.login

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    private val loginRepo = LoginRepository()

    private val _inputState = MutableStateFlow(LoginUiStateModel())
    val inputState: StateFlow<LoginUiStateModel> = _inputState

    private val _apiState = MutableStateFlow<LoginApiState>(LoginApiState.Idle)
    val apiState: StateFlow<LoginApiState> = _apiState

    fun updateEmail(email: String) {
        _inputState.value = _inputState.value.copy(email = email, emailError = null)
    }

    fun updatePassword(password: String) {
        _inputState.value = _inputState.value.copy(password = password, passwordError = null)
    }

    fun togglePasswordVisibility() {
        _inputState.value = _inputState.value.copy(
            passwordVisible = !_inputState.value.passwordVisible
        )
    }


    // ✅ Single validation function (shows one error at a time)

    fun validateInputs(): Boolean {
        val email =_inputState.value.email.trim()
        val password = _inputState.value.password.trim()
        var emailError: String? = null
        var passwordError: String? = null

        if (email.isBlank()) {
            emailError = "Email cannot be empty"
        } /*else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailError = "Enter a valid email"
        }*/

        if (password.isBlank()) {
            passwordError = "Password cannot be empty"
        }

        _inputState.value = _inputState.value.copy(
            emailError = emailError,
            passwordError = passwordError
        )

        return emailError == null && passwordError == null
    }

    fun onLoginClick() {
        if (!validateInputs()) return
        loginApi(_inputState.value.email, _inputState.value.password)
    }



    private fun loginApi(userName: String, password: String) {
        val loginReqModel = LoginReqModel(userName, password, "androidMob", "", "")

        viewModelScope.launch {
            _apiState.value = LoginApiState.Loading

            try {
                val response = loginRepo.loginAPI(loginReqModel)

                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null && body.status == 200) {
                        _apiState.value = LoginApiState.Success(
                            token = body.token,
                            username = body.userData.username
                        )
                    } else {
                        _apiState.value = LoginApiState.Error("Invalid response")
                    }
                } else {
                    val errorMsg = try {
                        response.errorBody()?.string()
                    } catch (e: Exception) {
                        null
                    }
                    _apiState.value = LoginApiState.Error(
                        "API Error ${response.code()}: ${errorMsg ?: "Unknown error"}"
                    )
                }

            } catch (e: Exception) {
                _apiState.value = LoginApiState.Error("Unexpected error: ${e.message}")
            }
        }
    }

    public override fun onCleared() {
        super.onCleared()
        // ✅ Cancel coroutines & cleanup
        viewModelScope.cancel()
    }
}

sealed class LoginApiState {
    object Idle : LoginApiState()
    object Loading : LoginApiState()
    data class Success(val token: String, val username: String) : LoginApiState()
    data class Error(val message: String) : LoginApiState()
}
