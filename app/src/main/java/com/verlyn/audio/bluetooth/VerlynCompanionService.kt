@file:Suppress("OVERRIDE_DEPRECATION")

package com.verlyn.audio.bluetooth

import com.verlyn.audio.service.VerlynConnectionService

import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.companion.AssociationInfo
import android.companion.CompanionDeviceService
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.core.content.ContextCompat

class VerlynCompanionService : CompanionDeviceService() {
    @Suppress("DEPRECATION")
    override fun onDeviceAppeared(address: String) = startCompanion(address)

    @Suppress("DEPRECATION")
    override fun onDeviceDisappeared(address: String) = stopCompanion()

    override fun onDeviceAppeared(associationInfo: AssociationInfo) {
        startCompanion(associationInfo.deviceMacAddress?.toString().orEmpty())
    }

    override fun onDeviceDisappeared(associationInfo: AssociationInfo) {
        stopCompanion()
    }

    private fun startCompanion(address: String) {
        if (address.isNotBlank()) {
            getSharedPreferences("verlyn_audio_preferences", MODE_PRIVATE).edit()
                .putString("companion_mac", address).putBoolean("companion_device_associated", true).apply()
        }
        runCatching {
            ContextCompat.startForegroundService(
                this,
                Intent(this, VerlynConnectionService::class.java)
                    .setAction(VerlynConnectionService.ACTION_COMPANION_APPEARED)
            )
        }.onFailure { Log.w("VerlynCompanion", "Unable to start the connected-headset service", it) }
    }

    private fun stopCompanion() {
        stopService(Intent(this, VerlynConnectionService::class.java))
        runCatching {
            (getSystemService(NOTIFICATION_SERVICE) as android.app.NotificationManager)
                .cancel(VerlynConnectionService.NOTIFICATION_ID)
        }
    }
}

