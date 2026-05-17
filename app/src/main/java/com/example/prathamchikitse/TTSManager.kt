package com.example.prathamchikitse

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class TTSManager(context: Context) : TextToSpeech.OnInitListener {
    private var textToSpeech: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    private var isReady = false
    private var language = Locale.ENGLISH

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            isReady = true
            textToSpeech?.language = language
        }
    }

    fun setKannada(enabled: Boolean) {
        language = if (enabled) Locale("kn", "IN") else Locale.ENGLISH
        if (isReady) {
            textToSpeech?.language = language
        }
    }

    fun speak(text: String) {
        if (!isReady) return
        textToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "first_aid_audio")
    }

    fun stop() {
        textToSpeech?.stop()
    }

    fun shutdown() {
        textToSpeech?.shutdown()
        textToSpeech = null
    }
}
