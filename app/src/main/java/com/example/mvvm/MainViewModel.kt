package com.example.mvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    private val _login: MutableLiveData<String> = MutableLiveData()

    fun login(): LiveData<String> {
        return _login
    }

    fun doLogin(name: String) {
        if (name.isEmpty()) {
            _login.value = "Informe seu Nome!"
        } else {
            _login.value = "Login feito com sucesso!"
        }
    }
}