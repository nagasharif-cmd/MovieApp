package com.example.movieapp.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.repositorry.ApiRepository
import com.example.movieapp.ui.login.LoginEvent
import com.example.movieapp.ui.login.LoginState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewmodel : ViewModel() {
    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()
    private val repository = ApiRepository()
    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged ->
                _state.value = _state.value.copy(emailId = event.value)

            is LoginEvent.PasswordChanged ->
                _state.value = _state.value.copy(password = event.value)

            is LoginEvent.Submit -> login()
            LoginEvent.ClearToast -> _state.value =_state.value.copy(toastMessage = "")
        }
    }

    fun login() {
        val s = _state.value
        if (s.emailId.isBlank() || s.password.isBlank()) {
            _state.value = s.copy(toastMessage = "please enter email and password ")
            return
        }
        _state.value = _state.value.copy(loading = true)
        viewModelScope.launch {
            try {

                val users = repository.getUser()
                val user = users.find { it.emailId == s.emailId }
                if (user == null) {
                    _state.value = _state.value.copy(
                        loading = false,
                        toastMessage = "email not registered "
                    )
                    return@launch
                }
                if (user.password != s.password) {
                    _state.value = _state.value.copy(
                        loading = false,
                        toastMessage = "wrong password "
                    )
                    return@launch
                }
                //sucess login
                _state.value =
                        _state.value.copy(
                    loading = false,
                    loginSuccess = true,
                    toastMessage = "login successful"
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    loading = false, toastMessage = "Login Failed: ${e.message}"
                )
            }
        }

    }
}