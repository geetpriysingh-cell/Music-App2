package com.example.music
import android.content.Context
import android.webkit.JavascriptInterface
import android.widget.Toast

class WebAppInterface(private val context: Context, private val nearbyManager: NearbyTransferManager) {
    @JavascriptInterface
    fun showToast(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }
    @JavascriptInterface
    fun startReceivingMusic() { nearbyManager.startAdvertising() }
    @JavascriptInterface
    fun startSendingMusic() { nearbyManager.startDiscovery() }
}
