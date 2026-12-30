package com.example.mykass.view.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mykass.R
import com.example.mykass.modeldata.User
import com.example.mykass.view.komponen.KepalaAuth
import com.example.mykass.view.komponen.KolomAuth
import com.example.mykass.viewmodel.PenyediaViewModel
import com.example.mykass.viewmodel.auth.LoginViewModel

@Composable
fun LoginScreen(
    onBerhasil: (User) -> Unit,
    onKeRegister: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val state = viewModel.uiState

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorResource(R.color.mykass_krem))
            .imePadding()
            .verticalScroll(rememberScrollState())
    ) {
        KepalaAuth(
            judul = stringResource(R.string.auth_merek),
            subjudul = stringResource(R.string.login_tagline)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            KolomAuth(
                nilai = state.email,
                onUbah = viewModel::ubahEmail,
                label = stringResource(R.string.auth_label_email),
                ikon = Icons.Default.Email,
                aktif = !state.sedangMemuat,
                jenisKeyboard = KeyboardType.Email
            )
            Spacer(Modifier.height(12.dp))
            KolomAuth(
                nilai = state.password,
                onUbah = viewModel::ubahPassword,
                label = stringResource(R.string.auth_label_kata_sandi),
                ikon = Icons.Default.Lock,
                aktif = !state.sedangMemuat,
                jenisKeyboard = KeyboardType.Password,
                kataSandi = true
            )

            state.pesanError?.let {
                Spacer(Modifier.height(12.dp))
                Text(text = it, color = MaterialTheme.colorScheme.error)
            }

            Spacer(Modifier.height(24.dp))
            Button(
                onClick = { viewModel.login(onBerhasil) },
                enabled = !state.sedangMemuat,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                if (state.sedangMemuat) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                } else {
                    Text(
                        text = stringResource(R.string.auth_masuk),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            TextButton(onClick = onKeRegister, enabled = !state.sedangMemuat) {
                Text(stringResource(R.string.auth_ke_register))
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}