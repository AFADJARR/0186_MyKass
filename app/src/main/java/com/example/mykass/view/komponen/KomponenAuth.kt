package com.example.mykass.view.komponen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mykass.R

@Composable
fun KepalaAuth(
    judul: String,
    subjudul: String,
    modifier: Modifier = Modifier
) {
    val navy = colorResource(R.color.mykass_navy)
    val emas = colorResource(R.color.mykass_emas)
    val krem = colorResource(R.color.mykass_krem)
    val putih = colorResource(R.color.mykass_putih)

    Box(modifier = modifier
        .fillMaxWidth()
        .background(navy)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(start = 24.dp, end = 24.dp, top = 32.dp, bottom = 72.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(emas, RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.auth_logo),
                    color = navy,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(
                text = judul,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = emas
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = subjudul,
                style = MaterialTheme.typography.bodyMedium,
                color = putih,
                textAlign = TextAlign.Center
            )
        }

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .align(Alignment.BottomCenter)
        ) {
            val lebar = size.width
            val tinggi = size.height

            val isi = Path().apply {
                moveTo(0f, tinggi * 0.85f)
                cubicTo(lebar * 0.3f, tinggi * 1.15f, lebar * 0.6f, tinggi * 0.3f, lebar, tinggi * 0.65f)
                lineTo(lebar, tinggi)
                lineTo(0f, tinggi)
                close()
            }
            val garis = Path().apply {
                moveTo(0f, tinggi * 0.7f)
                cubicTo(lebar * 0.3f, tinggi * 1.0f, lebar * 0.6f, tinggi * 0.1f, lebar, tinggi * 0.45f)
            }
            drawPath(garis, color = emas, style = Stroke(width = 3.dp.toPx()))
            drawPath(isi, color = krem)
        }
    }
}

@Composable
fun KolomAuth(
    nilai: String,
    onUbah: (String) -> Unit,
    label: String,
    ikon: ImageVector,
    aktif: Boolean,
    modifier: Modifier = Modifier,
    jenisKeyboard: KeyboardType = KeyboardType.Text,
    kataSandi: Boolean = false
) {
    var tampil by remember { mutableStateOf(false) }
    val putih = colorResource(R.color.mykass_putih)

    OutlinedTextField(
        value = nilai,
        onValueChange = onUbah,
        label = { Text(label) },
        leadingIcon = { Icon(ikon, contentDescription = null) },
        trailingIcon = if (kataSandi) {
            {
                TextButton(onClick = { tampil = !tampil }) {
                    Text(
                        text = stringResource(
                            if (tampil) R.string.auth_sembunyikan else R.string.auth_tampilkan
                        ),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        } else null,
        singleLine = true,
        enabled = aktif,
        visualTransformation = if (kataSandi && !tampil) PasswordVisualTransformation()
        else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = jenisKeyboard),
        shape = MaterialTheme.shapes.medium,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = putih,
            unfocusedContainerColor = putih,
            disabledContainerColor = putih,
            unfocusedBorderColor = colorResource(R.color.mykass_lavender)
        ),
        modifier = modifier.fillMaxWidth()
    )
}