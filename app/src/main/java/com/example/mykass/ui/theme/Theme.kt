package com.example.mykass.ui.theme
import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.example.mykass.R
import com.example.mykass.ui.theme.Typography

@Composable
fun MyKassTheme(content: @Composable () -> Unit) {
    val navy = colorResource(R.color.mykass_navy)
    val emas = colorResource(R.color.mykass_emas)
    val putih = colorResource(R.color.mykass_putih)

    val skemaWarna = lightColorScheme(
        primary = emas,
        onPrimary = navy,
        primaryContainer = emas,
        onPrimaryContainer = navy,
        secondary = colorResource(R.color.mykass_biru),
        onSecondary = putih,
        secondaryContainer = navy,
        onSecondaryContainer = putih,
        tertiary = colorResource(R.color.mykass_teks_samar),
        background = colorResource(R.color.mykass_krem),
        onBackground = colorResource(R.color.mykass_teks),
        surface = putih,
        onSurface = colorResource(R.color.mykass_teks),
        surfaceVariant = colorResource(R.color.mykass_lavender),
        onSurfaceVariant = colorResource(R.color.mykass_teks_samar),
        outline = colorResource(R.color.mykass_teks_samar),
        error = colorResource(R.color.mykass_merah),
        onError = putih
    )

    val bentuk = Shapes(
        small = RoundedCornerShape(12.dp),
        medium = RoundedCornerShape(16.dp),
        large = RoundedCornerShape(24.dp)
    )

    // Bar status berwarna navy, jadi ikonnya harus terang
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = skemaWarna,
        shapes = bentuk,
        typography = Typography,
        content = content
    )
}