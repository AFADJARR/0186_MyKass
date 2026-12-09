package com.example.mykass.view.anggota

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun FormAnggota(
    nama: String,
    onNamaChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    pesanError: String?,
    sedangMenyimpan: Boolean,
    teksTombol: String,
    onSimpan: () -> Unit,
    modifier: Modifier = Modifier,
    password: String? = null,
    onPasswordChange: (String) -> Unit = {}
) {}
