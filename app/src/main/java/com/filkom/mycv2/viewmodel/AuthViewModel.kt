package com.filkom.mycv2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class UserData(
    val nim: String = "",
    val nama: String = "",
    val email: String = "",
    val alamat: String = ""
)

enum class AuthFlow {
    LOGIN, DAFTAR
}

class AuthViewModel : ViewModel() {

    private val _userData = MutableStateFlow(UserData())
    val userData: StateFlow<UserData> = _userData

    private val _authFlow = MutableStateFlow<AuthFlow?>(null)
    val authFlow: StateFlow<AuthFlow?> = _authFlow

    // Login State
    private val _loginNim = MutableStateFlow("")
    val loginNim: StateFlow<String> = _loginNim

    private val _loginNama = MutableStateFlow("")
    val loginNama: StateFlow<String> = _loginNama

    // Daftar State
    private val _daftarNim = MutableStateFlow("")
    val daftarNim: StateFlow<String> = _daftarNim

    private val _daftarNama = MutableStateFlow("")
    val daftarNama: StateFlow<String> = _daftarNama

    private val _daftarEmail = MutableStateFlow("")
    val daftarEmail: StateFlow<String> = _daftarEmail

    private val _daftarAlamat = MutableStateFlow("")
    val daftarAlamat: StateFlow<String> = _daftarAlamat

    fun onLoginNimChange(nim: String) {
        _loginNim.value = nim
    }

    fun onLoginNamaChange(nama: String) {
        _loginNama.value = nama
    }

    fun onDaftarNimChange(nim: String) {
        _daftarNim.value = nim
    }

    fun onDaftarNamaChange(nama: String) {
        _daftarNama.value = nama
    }

    fun onDaftarEmailChange(email: String) {
        _daftarEmail.value = email
    }

    fun onDaftarAlamatChange(alamat: String) {
        _daftarAlamat.value = alamat
    }

    fun login() {
        viewModelScope.launch {
            _authFlow.value = AuthFlow.LOGIN
            _userData.value = UserData(nim = _loginNim.value, nama = _loginNama.value, email = "", alamat = "")
            println("Proses Login dengan NIM: ${_loginNim.value} dan Nama: ${_loginNama.value}")
        }
    }

    fun daftar() {
        viewModelScope.launch {
            _authFlow.value = AuthFlow.DAFTAR
            _userData.value = UserData(
                nim = _daftarNim.value,
                nama = _daftarNama.value,
                email = _daftarEmail.value,
                alamat = _daftarAlamat.value
            )
            println("Proses Daftar dengan data:")
            println("NIM: ${_daftarNim.value}")
            println("Nama: ${_daftarNama.value}")
            println("Email: ${_daftarEmail.value}")
            println("Alamat: ${_daftarAlamat.value}")
        }
    }
}