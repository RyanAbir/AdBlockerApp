package com.example.ad_blocker_app

import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor
import android.util.Log
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.FileInputStream
import java.io.IOException

class MyVpnService : VpnService() {

    private var vpnInterface: ParcelFileDescriptor? = null
    private val serviceScope = CoroutineScope(Dispatchers.IO + Job())

    companion object {
        private const val TAG = "MyVpnService"
        
        // Modern StateFlow for UI observation
        private val _vpnRunningState = MutableStateFlow(false)
        val vpnRunningState: StateFlow<Boolean> = _vpnRunningState.asStateFlow()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == "STOP") {
            stopVpn()
            return START_NOT_STICKY
        }
        
        startVpn()
        return START_STICKY
    }

    private fun startVpn() {
        if (vpnInterface != null) return

        try {
            val builder = Builder()
                .setSession("Shield Ad Blocker")
                .setMtu(1500)
                .addAddress("10.0.0.2", 32)
                .addDnsServer("94.140.14.14")
                .addDnsServer("94.140.15.15")

            vpnInterface = builder.establish()
            
            if (vpnInterface != null) {
                _vpnRunningState.value = true
                startTrafficLoop()
                Log.i(TAG, "VPN Started")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to start VPN", e)
            stopVpn()
        }
    }

    private fun startTrafficLoop() {
        serviceScope.launch {
            try {
                val inputStream = FileInputStream(vpnInterface?.fileDescriptor)
                val buffer = ByteArray(32767)
                
                while (isActive && _vpnRunningState.value && vpnInterface != null) {
                    val length = inputStream.read(buffer)
                    if (length == -1) break
                    // Packet processing would happen here in a real VPN
                }
            } catch (e: Exception) {
                Log.e(TAG, "Traffic loop error", e)
            } finally {
                stopVpn()
            }
        }
    }

    private fun stopVpn() {
        try {
            vpnInterface?.close()
            vpnInterface = null
            _vpnRunningState.value = false
            serviceScope.coroutineContext.cancelChildren()
            stopSelf()
            Log.i(TAG, "VPN Stopped")
        } catch (e: IOException) {
            Log.e(TAG, "Error stopping VPN", e)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        stopVpn()
        serviceScope.cancel()
    }
}
