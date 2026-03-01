package com.example.mission4

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class contraseñaViewModel : ViewModel() {

    private val _nivel = MutableLiveData<String>()
    val nivel: LiveData<String> = _nivel

    fun verificar(password: String) {
        if (password.length < 5)
            _nivel.value = "Corta"
        else if (password.length <= 10)
            _nivel.value = "Media"
        else
            _nivel.value = "Fuerte"
    }
}