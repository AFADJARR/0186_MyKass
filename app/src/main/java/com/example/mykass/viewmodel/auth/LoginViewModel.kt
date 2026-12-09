package com.example.mykass.viewmodel.auth


data class UIStateLogin(
    val email: String = "",
    val password: String = "",
    val sedangMemuat: Boolean = false,
    val pesanError: String? = null
)
}