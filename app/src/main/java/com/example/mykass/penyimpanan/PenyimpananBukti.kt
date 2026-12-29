package com.example.mykass.penyimpanan

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.math.max

object PenyimpananBukti {
    private const val BATAS_BYTE = 1_900_000L
    private const val SISI_MAKS = 1600

    private fun folder(context: Context): File =
        File(context.filesDir, "bukti").apply { mkdirs() }

    fun berkasBukti(context: Context, idPembayaran: Int): File =
        File(folder(context), "bukti_$idPembayaran.jpg")

    suspend fun simpanKompres(context: Context, uri: Uri, tujuan: File): File =
        withContext(Dispatchers.IO) {
            val resolver = context.contentResolver
            val batas = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            resolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, batas) }

            var sampel = 1
            while (max(batas.outWidth, batas.outHeight) / sampel > SISI_MAKS) sampel *= 2

            val bitmap = resolver.openInputStream(uri)?.use {
                BitmapFactory.decodeStream(
                    it, null, BitmapFactory.Options().apply { inSampleSize = sampel }
                )
            } ?: throw IllegalArgumentException("Gambar tidak bisa dibaca")

            var mutu = 90
            do {
                tujuan.outputStream().use { bitmap.compress(Bitmap.CompressFormat.JPEG, mutu, it) }
                mutu -= 10
            } while (tujuan.length() > BATAS_BYTE && mutu >= 30)
            bitmap.recycle()
            tujuan
        }

    suspend fun bacaBitmap(berkas: File): Bitmap? = withContext(Dispatchers.IO) {
        if (berkas.exists()) BitmapFactory.decodeFile(berkas.path) else null
    }
}