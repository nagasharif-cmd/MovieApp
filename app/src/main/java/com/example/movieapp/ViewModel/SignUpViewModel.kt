package com.example.movieapp.ViewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.repositorry.ApiRepository
import com.example.movieapp.domain.model.SignupRequest
import com.example.movieapp.ui.signup.SignupEvent
import com.example.movieapp.ui.signup.SignupState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SignupViewModel : ViewModel() {
    private val _state = MutableStateFlow(SignupState())
    val state =_state.asStateFlow()

    fun onEvent(event: SignupEvent){
        when (event){
            is SignupEvent.NameChanged ->{
                _state.value =_state.value.copy(name = event.value)
            }
            is SignupEvent.SurnameChanged ->{
                _state.value = _state.value.copy(surname = event.value)}
            is SignupEvent.EmailChanged ->{
                _state.value = _state.value.copy(emailId = event.value)}
            is SignupEvent.PasswordChanged ->{
                _state.value = _state.value.copy(password = event.value)}
            is SignupEvent.ConfirmPasswordChanged ->{
                _state.value = _state.value.copy(confirmPassword = event.value)}
            is SignupEvent.Submit -> {
               validateSignUp()
            }
            is SignupEvent.ClearToast -> {
                _state.value = _state.value.copy(toastMessage = "")
            }



        }
    }
    private val repository = ApiRepository()
    fun validateSignUp(){
        val s= _state.value
        if(s.name.isBlank() ||
            s.surname.isBlank() ||
            s.password.isBlank() ||
            s.confirmPassword.isBlank()||
            s.emailId.isBlank()){
           _state.value = s.copy(toastMessage = "please fill all fields ")
            return
        }
        if (s.password != s.confirmPassword)
        {
            _state.value = s.copy(toastMessage = " passwords do not match ")
            return
        }

        _state.value =s.copy(loading = true, toastMessage = "")

        viewModelScope.launch {
            try {
                val response = repository.signup(
                    SignupRequest(
                        name = s.name,
                        surname = s.surname,
                        emailId = s.emailId,
                        password = s.password
                    )
                )
                _state.value = _state.value.copy(
                    loading = false,
                    signupSuccess = true,
                    toastMessage = "signup successful,details saved"
                )
            }
            catch (e: Exception){
                _state.value=s.copy(
                    loading = false,
                    toastMessage = "failed to save details ,${e.message}")
            }
        }

    }

}
