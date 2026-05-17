package com.example.prathamchikitse

import android.graphics.Typeface
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class EmergencyDetailActivity : AppCompatActivity() {
    private lateinit var ttsManager: TTSManager
    private lateinit var emergency: Emergency
    private var kannada = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_emergency_detail)

        val emergencyId = intent.getIntExtra(EXTRA_EMERGENCY_ID, 1)
        kannada = intent.getBooleanExtra(EXTRA_KANNADA, false)
        emergency = EmergencyRepository(this).getEmergencies().first { it.id == emergencyId }
        ttsManager = TTSManager(this)
        ttsManager.setKannada(kannada)

        findViewById<TextView>(R.id.tvTitle).text = if (kannada) emergency.titleKn else emergency.titleEn
        findViewById<TextView>(R.id.tvSubtitle).text = if (kannada) emergency.titleEn else emergency.titleKn

        val container: LinearLayout = findViewById(R.id.contentContainer)
        addSection(container, if (kannada) "ಹಂತಗಳು" else "Steps", emergency.steps, true)
        addSection(container, if (kannada) "ಮಾಡಬೇಕು" else "Do's", emergency.dos, false)
        addSection(container, if (kannada) "ಮಾಡಬಾರದು" else "Don'ts", emergency.donts, false)

        val speakButton: Button = findViewById(R.id.btnSpeak)
        val stopButton: Button = findViewById(R.id.btnStop)
        speakButton.text = if (kannada) "ಧ್ವನಿ" else "Audio"
        stopButton.text = if (kannada) "ನಿಲ್ಲಿಸಿ" else "Stop"

        speakButton.setOnClickListener {
            ttsManager.speak(buildSpeechText())
        }
        stopButton.setOnClickListener {
            ttsManager.stop()
        }
    }

    override fun onDestroy() {
        ttsManager.shutdown()
        super.onDestroy()
    }

    private fun addSection(parent: LinearLayout, title: String, items: List<String>, numbered: Boolean) {
        val titleView = TextView(this).apply {
            text = title
            textSize = 20f
            setTypeface(typeface, Typeface.BOLD)
            setTextColor(getColor(R.color.ink))
            setPadding(0, 10, 0, 8)
        }
        parent.addView(titleView)

        items.forEachIndexed { index, item ->
            val textView = TextView(this).apply {
                text = if (numbered) "${index + 1}. $item" else "• $item"
                textSize = 17f
                setTextColor(getColor(R.color.ink))
                setLineSpacing(4f, 1.05f)
                setPadding(0, 7, 0, 7)
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            }
            parent.addView(textView)
        }
    }

    private fun buildSpeechText(): String {
        val title = if (kannada) emergency.titleKn else emergency.titleEn
        return buildString {
            append(title).append(". ")
            emergency.steps.forEachIndexed { index, step ->
                append("Step ").append(index + 1).append(". ").append(step).append(". ")
            }
            append("Do. ")
            emergency.dos.forEach { append(it).append(". ") }
            append("Do not. ")
            emergency.donts.forEach { append(it).append(". ") }
        }
    }

    companion object {
        const val EXTRA_EMERGENCY_ID = "extra_emergency_id"
        const val EXTRA_KANNADA = "extra_kannada"
    }
}
