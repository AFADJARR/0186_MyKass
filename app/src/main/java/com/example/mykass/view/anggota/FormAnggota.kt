package com.example.mykass.view.anggota

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.mykass.R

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
    onPasswordChange: (String) -> Unit = {},
    labelPassword: String = stringResource(R.string.anggota_label_kata_sandi_awal),
    peran: String? = null,
    onPeranChange: (String) -> Unit = {}
) {
    Column(
        modifier = modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        OutlinedTextField(
            value = nama,
            onValueChange = onNamaChange,
            label = { Text(stringResource(R.string.auth_label_nama)) },
            singleLine = true,
            enabled = !sedangMenyimpan,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = { Text(stringResource(R.string.auth_label_email)) },
            singleLine = true,
            enabled = !sedangMenyimpan,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )
        if (password != null) {
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = password,
                onValueChange = onPasswordChange,
                label = { Text(labelPassword) },
                singleLine = true,
                enabled = !sedangMenyimpan,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (peran != null) {
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.anggota_label_peran),
                style = MaterialTheme.typography.labelLarge
            )
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Anggota", "Bendahara").forEach { pilihan ->
                    FilterChip(
                        selected = peran == pilihan,
                        onClick = { onPeranChange(pilihan) },
                        enabled = !sedangMenyimpan,
                        label = { Text(pilihan) }
                    )
                }
            }
        }
        pesanError?.let {
            Spacer(Modifier.height(12.dp))
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }
        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onSimpan,
            enabled = !sedangMenyimpan,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            if (sedangMenyimpan) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
            } else {
                Text(teksTombol)
            }
        }
    }
}