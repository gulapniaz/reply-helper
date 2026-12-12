package com.example.replyhelper

import android.app.NotificationManager
import android.app.RemoteInput
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast

class ActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getIntExtra("id", 0)
        val typed = RemoteInput.getResultsFromIntent(intent)?.getCharSequence("text")
        val reply = typed ?: intent.getStringExtra("draft") ?: return
        val action = Pending.actions.remove(id)
        try {
            val inputs = action!!.remoteInputs!!
            val data = Bundle()
            inputs.forEach { data.putCharSequence(it.resultKey, reply) }
            val out = Intent()
            RemoteInput.addResultsToIntent(inputs, out, data)
            action.actionIntent.send(context, 0, out)
        } catch (e: Exception) {
            Toast.makeText(context, "نہیں بھیجا گیا، WhatsApp کھولیں", Toast.LENGTH_LONG).show()
        }
        context.getSystemService(NotificationManager::class.java).cancel(id)
    }
}
