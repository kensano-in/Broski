package com.verlyn.audio.data

import android.content.Context
import android.content.SharedPreferences

/** Single SharedPreferences boundary for user settings, headset association and audio profiles. */
class VerlynPreferences(context: Context) {
    val sharedPreferences: SharedPreferences =
        context.applicationContext.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    companion object {
        const val FILE_NAME = "verlyn_audio_preferences"
    }
}
