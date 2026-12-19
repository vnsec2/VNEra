package com.music.spotui.extensions

/** Reserved ids live outside the extension registry; source order and session overrides include them. */
object BuiltinAudioSources {
    const val YTM = "revera:ytmusic"
    fun name(id: String?): String? = if (id == YTM) "YouTube Music" else null

    /** Spotify terminates local routing; a source below it is deliberately not asked. */
    fun beforeAccount(order: List<String>): List<String> = order.takeWhile { it != ACCOUNT_SOURCE }

    /** Keep extension racing within contiguous groups, while respecting the built-in source's rank. */
    fun groups(order: List<String>): List<List<String>> {
        val result = mutableListOf<List<String>>()
        var extensions = mutableListOf<String>()
        for (id in beforeAccount(order)) {
            if (id == YTM) {
                if (extensions.isNotEmpty()) result += extensions.toList()
                extensions = mutableListOf()
                result += listOf(YTM)
            } else extensions += id
        }
        if (extensions.isNotEmpty()) result += extensions
        return result
    }
}
