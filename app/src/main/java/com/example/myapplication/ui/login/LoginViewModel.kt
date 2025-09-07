package com.example.myapplication.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.R
import com.example.myapplication.data.LoginRepository
import com.example.myapplication.data.Result
import kotlinx.coroutines.launch

class LoginViewModel(private val loginRepository: LoginRepository) : ViewModel() {

    private val _loginResult = MutableLiveData<LoginResult>()
    val loginResult: LiveData<LoginResult> = _loginResult

    fun login(username: String, password: String) {
        viewModelScope.launch {
            val result = loginRepository.login(username, password)

            if (result is Result.Success) {
                val user = result.data
                _loginResult.value = LoginResult(
                    success = LoggedInUserView(
                        displayName = username,
                        userId = user.userId
                    )
                )
            } else {
                _loginResult.value = LoginResult(error = R.string.login_failed)
            }
        }
    }
}



//package com.example.myapplication.ui.login
//
//import androidx.lifecycle.LiveData
//import androidx.lifecycle.MutableLiveData
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.myapplication.R
//import com.example.myapplication.data.LoginRepository
//import com.example.myapplication.data.Result
//import kotlinx.coroutines.launch
//
//class LoginViewModel(private val loginRepository: LoginRepository) : ViewModel() {
//
//    private val _loginResult = MutableLiveData<LoginResult>()
//    val loginResult: LiveData<LoginResult> = _loginResult
//
//    fun login(username: String, password: String) {
//        viewModelScope.launch {
//            val result = loginRepository.login(username, password)
//
//            if (result is Result.Success) {
//                val user = result.data
//                _loginResult.value = LoginResult(
//                    success = LoggedInUserView(
//                        displayName = username,
//                        userId = user.userId
//                    )
//                )
//            } else {
//                _loginResult.value = LoginResult(error = R.string.login_failed)
//            }
//        }
//    }
//}

