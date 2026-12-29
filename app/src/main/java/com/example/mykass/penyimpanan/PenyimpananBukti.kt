package com.example.mykass.penyimpanan

import android.content.Context
import java.io.File
import kotlin.math.max

object PenyimpananBukti {
    private const val BATAS_BYTE = 1_900_000L
    private const val SISI_MAKS = 1600

    private fun folder(context: Context): File =
        File(context.filesDir, "bukti").apply { mkdirs() }

    fun berkasBukti(context: Context, idPembayaran: Int): File =
        File(folder(context), "bukti_$idPembayaran.jpg")
}