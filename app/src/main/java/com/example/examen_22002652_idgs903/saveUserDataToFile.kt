package com.example.examen_22002652_idgs903

import android.content.Context
import java.io.IOException
import android.widget.Toast
import android.util.Log

fun saveUserDataToFile(context: Context, userData: String) {
    val fileName = "user_data.txt"
    try {
        context.openFileOutput(fileName, Context.MODE_APPEND).use {
            it.write(userData.toByteArray())
            it.write("\n".toByteArray())
        }
        Toast.makeText(context, "Datos guardados en $fileName", Toast.LENGTH_SHORT).show()
        Log.d("FileSave", "Datos de usuario guardados exitosamente en $fileName")
    } catch (e: IOException) {
        e.printStackTrace()
        val errorMessage = "Error al guardar datos en $fileName: ${e.message}"
        Toast.makeText(context, errorMessage, Toast.LENGTH_LONG).show()
        Log.e("FileSave", errorMessage, e)
    }
}