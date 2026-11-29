package com.verlyn.audio.bluetooth

import android.annotation.SuppressLint
import android.bluetooth.BluetoothA2dp
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothHeadset
import android.content.Context
import android.media.AudioDeviceInfo
import android.media.AudioManager

/** Event-driven JBL connection predicate. No scans, RSSI polling or reconnect loops. */
class BluetoothMonitor(context: Context) {
    private val audioManager = context.applicationContext.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    @SuppressLint("MissingPermission")
    fun isConnected(a2dp: BluetoothA2dp?, headset: BluetoothHeadset?, target: BluetoothDevice? = null): Boolean {
        val devices = runCatching { a2dp?.connectedDevices.orEmpty() + headset?.connectedDevices.orEmpty() }
            .getOrDefault(emptyList())
        val profileConnected = devices.any { device ->
            val targetMatches = target == null || runCatching { device.address == target.address }.getOrDefault(false)
            val jbl = runCatching { device.name.orEmpty().contains("JBL Tune 770NC", true) }.getOrDefault(false)
            targetMatches && jbl
        }
        return profileConnected && hasActiveA2dpRoute()
    }

    fun hasActiveA2dpRoute(): Boolean = runCatching {
        audioManager.getDevices(AudioManager.GET_DEVICES_OUTPUTS).any { output ->
            output.type == AudioDeviceInfo.TYPE_BLUETOOTH_A2DP &&
                output.productName.toString().contains("JBL Tune 770NC", true)
        }
    }.getOrDefault(false)
}
