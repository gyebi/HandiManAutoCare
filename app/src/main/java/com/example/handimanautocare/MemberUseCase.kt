package com.example.handimanautocare

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import com.example.handimanautocare.domain.repo.UsersRepository
import java.io.ByteArrayOutputStream

class SetUserAvatarUseCase(private val repo: UsersRepository) {
    suspend operator fun invoke(uid: String, image: ByteArray) = repo.setAvatar(uid, image)
}

// Very small JPEG/WebP compressor (quality ~80)
object ImageCompressor {
    fun toJpegBytes(context: Context, uri: Uri, maxSide: Int = 1024, quality: Int = 80): ByteArray {
        val src = context.contentResolver.openInputStream(uri)!!
        val bmp = BitmapFactory.decodeStream(src)
        val (w, h) = bmp.width to bmp.height
        val scale = (maxOf(w, h).toFloat() / maxSide).coerceAtLeast(1f)
        val outBmp = if (scale > 1f)
            Bitmap.createScaledBitmap(bmp, (w/scale).toInt(), (h/scale).toInt(), true)
        else bmp
        val bos = ByteArrayOutputStream()
        outBmp.compress(Bitmap.CompressFormat.JPEG, quality, bos)
        return bos.toByteArray()
    }
}
