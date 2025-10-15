package com.example.a8137769assignment2.ui.login

// In ui.login package
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.a8137769assignment2.data.model.AuthResponse
import com.example.a8137769assignment2.data.repository.AuthRepository
import com.example.a8137769assignment2.util.Resource

@HiltViewModel
class LoginViewModel @Inject constructor(private val repository: AuthRepository) : ViewModel() {

    private val _loginState = MutableStateFlow<Resource<AuthResponse>>(Resource.Idle())
    val loginState: StateFlow<Resource<AuthResponse>> = _loginState

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _loginState.value = Resource.Loading()
            val result = repository.login(username, password)
            _loginState.value = result
        }
    }
}