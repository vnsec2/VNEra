package com.music.spotui.data.preferences

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/** Independent of the library/listen-sync account. Enabling this never changes that account. */
object YtmAudioSourcePref {
    private const val KEY = "ytm_audio_source"
    var on by mutableStateOf(com.music.spotui.di.Graph.app
        .getSharedPreferences("settings_prefs", Context.MODE_PRIVATE).getBoolean(KEY, false))
        private set

    fun set(context: Context, enabled: Boolean) {
        if (on == enabled) return
        on = enabled
        context.getSharedPreferences("settings_prefs", Context.MODE_PRIVATE).edit().putBoolean(KEY, enabled).apply()
        com.music.spotui.di.YtmRuntime.startIfChosen()
        com.music.spotui.extensions.Extensions.setSessionSource(null)
        com.music.spotui.extensions.Extensions.streamingPolicyChanged()
        com.music.spotui.extensions.ExtensionAudio.forgetAllBut(
            com.music.spotui.di.LocalPlayer.current()?.uri?.takeIf { it.scheme == com.music.spotui.extensions.ExtensionAudio.SCHEME }?.lastPathSegment)
    }
}
