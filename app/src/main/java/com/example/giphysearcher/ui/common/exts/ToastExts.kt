package com.example.giphysearcher.ui.common.exts

import android.content.Context
import android.widget.Toast

fun Context.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}

fun Context.showToastException(t: Throwable) {
    Toast.makeText(this, t.message ?: "Unexpected exception", Toast.LENGTH_SHORT).show()
}