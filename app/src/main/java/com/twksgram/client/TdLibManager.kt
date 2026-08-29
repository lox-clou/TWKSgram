package com.twksgram.client

import android.util.Log
import org.drinkless.tdlib.Client
import org.drinkless.tdlib.TdApi

class TdLibManager {

    companion object {
        private const val TAG = "TWKSgram_Core"
        private var isNativeLibraryLoaded = false

        fun init() {
            if (!isNativeLibraryLoaded) {
                // System.loadLibrary("tdjni") // закомментировано пока нет реальной библиотеки
                isNativeLibraryLoaded = true
                Log.d(TAG, "TDLib initialized (mock mode)")
            }
        }
    }

    fun testConnection() {
        Log.d(TAG, "Creating TDLib client...")
        
        val client = Client.create({ update ->
            Log.d(TAG, "TDLib Update: ${update.constructor}")
        }, { exception ->
            Log.e(TAG, "TDLib Exception", exception)
        }, null)

        Log.d(TAG, "Sending GetAuthorizationState...")
        client.send(TdApi.GetAuthorizationState()) { response ->
            if (response != null) {
                Log.d(TAG, "TDLib Response: ${response.constructor}")
            } else {
                Log.e(TAG, "TDLib Response is null")
            }
        }
    }
}
