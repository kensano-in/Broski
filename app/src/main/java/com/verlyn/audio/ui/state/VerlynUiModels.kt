package com.verlyn.audio.ui.state

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import com.verlyn.audio.bluetooth.ClassicRfcommEngine
import com.verlyn.audio.data.EqPreset
import kotlinx.coroutines.flow.asStateFlow

@Immutable
data class VerlynProUiState(
    val selectedTab: Int,
    val audioConnected: Boolean,
    val a2dpConnected: Boolean,
    val headsetConnected: Boolean,
    val bleState: String,
    val rfcommState: String,
    val batteryPercent: Int?,
    val batteryDetail: String,
    val route: String,
    val appStatus: String,
    val scanning: Boolean,
    val classicDeviceFound: Boolean,
    val classicSdpStatus: String,
    val classicSdpUuids: List<String>,
    val gattSnapshotTitle: String,
    val gattSnapshotLines: List<String>,
    val airohaListening: Boolean,
    val airohaCanListen: Boolean,
    val airohaCaptureLog: List<String>,
    val rfcommCaptureLog: List<String>,
    val packetLog: List<String>,
    val gains: List<Float>,
    val eqEnabled: Boolean,
    val preamp: Float,
    val limiterEnabled: Boolean,
    val effectStatus: String,
    val selectedPreset: String,
    val customPresets: List<EqPreset>,
    val balanceEnabled: Boolean,
    val balance: Float,
    val sessionCompatibility: Boolean,
    val triggerActions: Map<String, String>,
    val accessibilityEnabled: Boolean,
    val noiseMode: String = "Unknown",
    val noiseControlReady: Boolean = false,
    val noiseSupportedModes: List<String> = emptyList(),
    val noiseStatus: String = "",
    val bassBoostEnabled: Boolean = false,
    val spatialEnabled: Boolean = false,
    val clarity: Float = 0f,
    val firmwareVersion: String = "",
    val modelId: String = "",
    val batterySource: String = "Unavailable",
    val audioSessionBindings: List<String> = emptyList(),
    val raceLog: List<String> = emptyList(),
    val ttsStatus: String = "TTS initializing",
    val testAudioStatus: String = "",
    val smartKeyStatus: String = "Waiting for headset assistant command",
    val engineMode: String = "native",
    val headsetGesturesEnabled: Boolean = false,
    val headsetTriggerActions: Map<String, String> = emptyMap(),
    val manualRfcommTargetUuid: String = ClassicRfcommEngine.JBL_VENDOR_UUID.toString(),
    val manualRfcommHex: String = "",
    val companionConfigured: Boolean = false,
    val batteryUnrestricted: Boolean = false,
    val assistantSelected: Boolean = false,
    val quickSetupDismissed: Boolean = false,
    val nativeBandCentersHz: List<Int> = emptyList(),
    val globalMixFallbackEnabled: Boolean = false,
    val rfcommProbeStatus: String = "Not probed",
    val audioBypassed: Boolean = false,
    val bassPunch: Float = 0f,
    val vocalPresence: Float = 0f,
    val trebleAir: Float = 0f,
    val bassBoostStrength: Float = 65f,
    val spatialStrength: Float = 65f,
    val autoEqRules: Map<String, String> = emptyMap(),
    val codecStatus: String = "Unavailable",
    val lastCrashReport: String = ""
)

@Immutable
data class VerlynProUiActions(
    val onTabChange: (Int) -> Unit,
    val onConnectHeadset: () -> Unit,
    val onDisconnectHeadset: () -> Unit,
    val onScan: () -> Unit,
    val onBleConnect: () -> Unit,
    val onBleDisconnect: () -> Unit,
    val onRfcommConnect: (String) -> Unit,
    val onRfcommDisconnect: () -> Unit,
    val onScanClassicSdp: () -> Unit,
    val onAirohaListener: () -> Unit,
    val onCopyDump: () -> Unit,
    val onGainChange: (Int, Float) -> Unit,
    val onGlobalMixFallbackChange: (Boolean) -> Unit = {},
    val onProbeAllRfcommUuids: () -> Unit = {},
    val onEqEnabledChange: (Boolean) -> Unit,
    val onPreset: (String) -> Unit,
    val onPreampChange: (Float) -> Unit,
    val onSavePreset: (String) -> Unit,
    val onRenamePreset: (String, String) -> Unit,
    val onDuplicatePreset: (String, String) -> Unit = { _, _ -> },
    val onDeletePreset: (String) -> Unit,
    val onBalanceEnabledChange: (Boolean) -> Unit,
    val onBalanceChange: (Float) -> Unit,
    val onLimiterChange: (Boolean) -> Unit,
    val onSessionCompatibilityChange: (Boolean) -> Unit,
    val onTriggerActionChange: (String, String) -> Unit,
    val onOpenAccessibilitySettings: () -> Unit,
    val onTestVoice: () -> Unit,
    val onNoiseModeChange: (String) -> Unit = {},
    val onBassBoostChange: (Boolean) -> Unit = {},
    val onSpatialChange: (Boolean) -> Unit = {},
    val onClarityChange: (Float) -> Unit = {},
    val onTestEq: () -> Unit = {},
    val onPowerOffHeadset: () -> Unit = {},
    val onEngineModeChange: (String) -> Unit = {},
    val onManualRfcommTargetChange: (String) -> Unit = {},
    val onManualRfcommHexChange: (String) -> Unit = {},
    val onSendRfcommHex: () -> Unit = {},
    val onHeadsetGesturesEnabledChange: (Boolean) -> Unit = {},
    val onHeadsetTriggerActionChange: (String, String) -> Unit = { _, _ -> },
    val onAssociateHeadset: () -> Unit = {},
    val onRequestBatteryUnrestricted: () -> Unit = {},
    val onOpenVoiceInputSettings: () -> Unit = {},
    val onDismissQuickSetup: () -> Unit = {},
    val onEqBypassChange: (Boolean) -> Unit = {},
    val onMbcTuningChange: (String, Float) -> Unit = { _, _ -> },
    val onBassStrengthChange: (Float) -> Unit = {},
    val onSpatialStrengthChange: (Float) -> Unit = {},
    val onFindHeadsetPing: () -> Unit = {},
    val onAutoEqRuleChange: (String, String) -> Unit = { _, _ -> },
    val onCopyCrashTrace: () -> Unit = {},
    val onDismissCrashReport: () -> Unit = {}
)


@Immutable
data class ConnectionUiState(
    val audioConnected: Boolean = false,
    val audioSessionBindings: List<String> = emptyList(),
    val batteryPercent: Int? = null,
    val batteryDetail: String = "Unavailable",
    val codecStatus: String = "Unavailable",
    val companionConfigured: Boolean = false,
    val noiseControlReady: Boolean = false,
    val noiseMode: String = "Unknown",
    val noiseStatus: String = "",
    val route: String = "No active output route",
    val rfcommState: String = "Disconnected",
    val firmwareVersion: String = "",
    val assistantSelected: Boolean = false,
    val batteryUnrestricted: Boolean = false,
    val quickSetupDismissed: Boolean = false
)

@Immutable
data class AudioUiState(
    val audioBypassed: Boolean = false,
    val audioSessionBindings: List<String> = emptyList(),
    val balance: Float = 0f,
    val balanceEnabled: Boolean = false,
    val bassPunch: Float = 0f,
    val clarity: Float = 0f,
    val customPresets: List<EqPreset> = emptyList(),
    val effectStatus: String = "Waiting for playback session",
    val engineMode: String = "native",
    val eqEnabled: Boolean = true,
    val gains: List<Float> = emptyList(),
    val globalMixFallbackEnabled: Boolean = false,
    val limiterEnabled: Boolean = false,
    val nativeBandCentersHz: List<Int> = emptyList(),
    val preamp: Float = 0f,
    val selectedPreset: String = "Flat",
    val testAudioStatus: String = "",
    val trebleAir: Float = 0f,
    val vocalPresence: Float = 0f,
    val bassBoostEnabled: Boolean = false,
    val bassBoostStrength: Float = 65f,
    val spatialEnabled: Boolean = false,
    val spatialStrength: Float = 65f
)

@Immutable
data class SmartUiState(
    val assistantSelected: Boolean = false,
    val triggerActions: Map<String, String> = emptyMap(),
    val autoEqRules: Map<String, String> = emptyMap(),
    val customPresets: List<EqPreset> = emptyList(),
    val headsetTriggerActions: Map<String, String> = emptyMap()
)

@Immutable
data class InspectorUiState(
    val audioConnected: Boolean = false,
    val audioSessionBindings: List<String> = emptyList(),
    val batteryPercent: Int? = null,
    val batterySource: String = "Unavailable",
    val bleState: String = "DISCONNECTED",
    val classicSdpUuids: List<String> = emptyList(),
    val codecStatus: String = "Unavailable",
    val effectStatus: String = "Waiting for playback session",
    val firmwareVersion: String = "",
    val lastCrashReport: String = "",
    val manualRfcommHex: String = "",
    val manualRfcommTargetUuid: String = ClassicRfcommEngine.JBL_VENDOR_UUID.toString(),
    val modelId: String = "",
    val noiseMode: String = "Unknown",
    val noiseStatus: String = "",
    val packetLog: List<String> = emptyList(),
    val raceLog: List<String> = emptyList(),
    val rfcommCaptureLog: List<String> = emptyList(),
    val rfcommProbeStatus: String = "Not probed",
    val rfcommState: String = "Disconnected",
    val smartKeyStatus: String = "Waiting for headset assistant command",
    val ttsStatus: String = "TTS initializing",
    val globalMixFallbackEnabled: Boolean = false
)

@Stable
class VerlynUiStateStore {
    private val _connection = kotlinx.coroutines.flow.MutableStateFlow(ConnectionUiState())
    private val _audio = kotlinx.coroutines.flow.MutableStateFlow(AudioUiState())
    private val _smart = kotlinx.coroutines.flow.MutableStateFlow(SmartUiState())
    private val _inspector = kotlinx.coroutines.flow.MutableStateFlow(InspectorUiState())

    val connection = _connection.asStateFlow()
    val audio = _audio.asStateFlow()
    val smart = _smart.asStateFlow()
    val inspector = _inspector.asStateFlow()

    fun publish(state: VerlynProUiState) {
        _connection.value = ConnectionUiState(
            audioConnected = state.audioConnected,
            audioSessionBindings = state.audioSessionBindings,
            batteryPercent = state.batteryPercent,
            batteryDetail = state.batteryDetail,
            codecStatus = state.codecStatus,
            companionConfigured = state.companionConfigured,
            noiseControlReady = state.noiseControlReady,
            noiseMode = state.noiseMode,
            noiseStatus = state.noiseStatus,
            route = state.route,
            rfcommState = state.rfcommState,
            firmwareVersion = state.firmwareVersion,
            assistantSelected = state.assistantSelected,
            batteryUnrestricted = state.batteryUnrestricted,
            quickSetupDismissed = state.quickSetupDismissed
        )
        _audio.value = AudioUiState(
            audioBypassed = state.audioBypassed,
            audioSessionBindings = state.audioSessionBindings,
            balance = state.balance,
            balanceEnabled = state.balanceEnabled,
            bassPunch = state.bassPunch,
            clarity = state.clarity,
            customPresets = state.customPresets,
            effectStatus = state.effectStatus,
            engineMode = state.engineMode,
            eqEnabled = state.eqEnabled,
            gains = state.gains,
            globalMixFallbackEnabled = state.globalMixFallbackEnabled,
            limiterEnabled = state.limiterEnabled,
            nativeBandCentersHz = state.nativeBandCentersHz,
            preamp = state.preamp,
            selectedPreset = state.selectedPreset,
            testAudioStatus = state.testAudioStatus,
            trebleAir = state.trebleAir,
            vocalPresence = state.vocalPresence,
            bassBoostEnabled = state.bassBoostEnabled,
            bassBoostStrength = state.bassBoostStrength,
            spatialEnabled = state.spatialEnabled,
            spatialStrength = state.spatialStrength
        )
        _smart.value = SmartUiState(
            assistantSelected = state.assistantSelected,
            triggerActions = state.triggerActions,
            autoEqRules = state.autoEqRules,
            customPresets = state.customPresets,
            headsetTriggerActions = state.headsetTriggerActions
        )
        _inspector.value = InspectorUiState(
            audioConnected = state.audioConnected,
            audioSessionBindings = state.audioSessionBindings,
            batteryPercent = state.batteryPercent,
            batterySource = state.batterySource,
            bleState = state.bleState,
            classicSdpUuids = state.classicSdpUuids,
            codecStatus = state.codecStatus,
            effectStatus = state.effectStatus,
            firmwareVersion = state.firmwareVersion,
            lastCrashReport = state.lastCrashReport,
            manualRfcommHex = state.manualRfcommHex,
            manualRfcommTargetUuid = state.manualRfcommTargetUuid,
            modelId = state.modelId,
            noiseMode = state.noiseMode,
            noiseStatus = state.noiseStatus,
            packetLog = state.packetLog,
            raceLog = state.raceLog,
            rfcommCaptureLog = state.rfcommCaptureLog,
            rfcommProbeStatus = state.rfcommProbeStatus,
            rfcommState = state.rfcommState,
            smartKeyStatus = state.smartKeyStatus,
            ttsStatus = state.ttsStatus,
            globalMixFallbackEnabled = state.globalMixFallbackEnabled
        )
    }
}
