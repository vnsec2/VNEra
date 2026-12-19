package com.music.spotui.extensions

import app.myspoti.extensions.AudioStream
import app.myspoti.extensions.TrackInfo
import com.music.spotui.di.YtmRuntime

/** Matches through the independent signed-in YTM session. Audio stays in its own web player. */
object YtmAudioSource {
    private val resolver = YtmSourceResolver(
        signedIn = { YtmRuntime.refreshSession() },
        search = { YtmRuntime.account.metadata.tracks(it, 0, 20).items },
    )

    suspend fun audio(track: TrackInfo): AudioStream? {
        if (!com.music.spotui.data.preferences.YtmAudioSourcePref.on || com.music.spotui.data.DataSaver.active) return null
        return resolver.resolve(track)
    }
}
