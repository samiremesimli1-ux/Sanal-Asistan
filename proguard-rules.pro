package com.example.voice

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

class VoiceManager(
    private val context: Context,
    private val onListeningStateChange: (Boolean) -> Unit,
    private val onError: (String) -> Unit
) {
    private var tts: TextToSpeech? = null
    private var isTtsInitialized = false
    private var speechRecognizer: SpeechRecognizer? = null

    init {
        initializeTts()
        initializeSpeechRecognizer()
    }

    private fun initializeTts() {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val azLocale = Locale("az")
                val result = tts?.setLanguage(azLocale)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    // Fallback to Turkish which has full Azerbaijani vocal alignment
                    tts?.setLanguage(Locale("tr"))
                }
                isTtsInitialized = true
            } else {
                Log.e("VoiceManager", "TTS Initialization failed")
            }
        }
    }

    private fun initializeSpeechRecognizer() {
        if (SpeechRecognizer.isRecognitionAvailable(context)) {
            speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context)
        }
    }

    fun speak(text: String) {
        if (isTtsInitialized) {
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "AssistantTTS")
        }
    }

    fun startListening(onResult: (String) -> Unit) {
        if (speechRecognizer == null) {
            onError("Bu cihazda səs tanıma mövcud deyil.")
            return
        }

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "az-AZ")
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "az-AZ")
            putExtra(RecognizerIntent.EXTRA_SUPPORTED_LANGUAGES, arrayListOf("az-AZ", "tr-TR"))
        }

        speechRecognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                onListeningStateChange(true)
            }

            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {
                onListeningStateChange(false)
            }

            override fun onError(error: Int) {
                onListeningStateChange(false)
                val message = when (error) {
                    SpeechRecognizer.ERROR_AUDIO -> "Səs yazma xətası."
                    SpeechRecognizer.ERROR_CLIENT -> "Kliant tərəfi xətası."
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Mikrofon icazəsi verilmir."
                    SpeechRecognizer.ERROR_NETWORK -> "Şəbəkə xətası."
                    SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> "Şəbəkə vaxtı keçdi."
                    SpeechRecognizer.ERROR_NO_MATCH -> "Səs başa düşülmədi. Yenidən cəhd edin."
                    SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> "Səs tanıma xidməti məşğuldur."
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "Səs daxil edilmədi."
                    else -> "Səs tanıma zamanı naməlum xəta."
                }
                onError(message)
            }

            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                if (!matches.isNullOrEmpty()) {
                    onResult(matches[0])
                } else {
                    onError("Səs anlaşılan bir mətnə çevrilə bilmədi.")
                }
            }

            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })

        speechRecognizer?.startListening(intent)
    }

    fun stopListening() {
        speechRecognizer?.stopListening()
        onListeningStateChange(false)
    }

    fun destroy() {
        tts?.stop()
        tts?.shutdown()
        speechRecognizer?.destroy()
    }
}
