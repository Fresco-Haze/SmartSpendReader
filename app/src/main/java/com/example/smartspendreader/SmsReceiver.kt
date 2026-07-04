package com.example.smartspendreader

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class SmsReceiver : BroadcastReceiver() {

    private val client = OkHttpClient()
    private val serverUrl = Secrets.SERVER_URL
    private val apiToken = Secrets.API_TOKEN

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return

        val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)

        for (message in messages) {
            val sender = message.originatingAddress ?: ""
            val body = message.messageBody ?: ""

            if (isMpesaSender(sender)) {
                sendToServer(body)
            }
        }
    }

    private fun isMpesaSender(sender: String): Boolean {
        return sender.contains("MPESA", ignoreCase = true)
    }

    private fun sendToServer(smsText: String) {
        Thread {
            try {
                val json = JSONObject()
                json.put("sms_text", smsText)

                val body = json.toString()
                    .toRequestBody("application/json".toMediaType())

                val request = Request.Builder()
                    .url(serverUrl)
                    .addHeader("X-API-Key", apiToken)
                    .post(body)
                    .build()

                client.newCall(request).execute()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }.start()
    }
}