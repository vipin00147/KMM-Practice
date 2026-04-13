package com.example.kmmpracticecode// androidMain
import android.widget.Toast
import android.content.Context

lateinit var appContext: Context

fun initToast(context: Context) {
    appContext = context
}

fun showToast(message: String) {
    Toast.makeText(appContext, message, Toast.LENGTH_SHORT).show()
}