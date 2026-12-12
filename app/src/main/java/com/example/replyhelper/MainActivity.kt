package com.example.replyhelper

import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        val prefs = getSharedPreferences("cfg", MODE_PRIVATE)
        fun field(h: String, k: String, d: String = "") = EditText(this).apply {
            hint = h; setText(prefs.getString(k, d))
        }
        val key = field("Gemini API key", "key").apply { inputType = 0x81 }
        val model = field("Model", "model", "gemini-3.5-flash-lite")
        val style = field("آپ کا انداز (مثلاً: دوستانہ اور مختصر)", "style")
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 48)
        }
        listOf(key, model, style).forEach { box.addView(it) }
        box.addView(Button(this).apply {
            text = "محفوظ کریں"
            setOnClickListener {
                prefs.edit().putString("key", key.text.toString().trim())
                    .putString("model", model.text.toString().trim())
                    .putString("style", style.text.toString()).apply()
                Toast.makeText(context, "محفوظ ہو گیا", Toast.LENGTH_SHORT).show()
            }
        })
        box.addView(Button(this).apply {
            text = "نوٹیفکیشن پڑھنے کی اجازت دیں"
            setOnClickListener { startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }
        })
        box.addView(TextView(this).apply {
            text = "آنے والے پیغامات جواب بنانے کے لیے Google کو بھیجے جائیں گے۔"
        })
        setContentView(ScrollView(this).apply { addView(box) })
        if (Build.VERSION.SDK_INT >= 33)
            requestPermissions(arrayOf("android.permission.POST_NOTIFICATIONS"), 1)
    }
}
