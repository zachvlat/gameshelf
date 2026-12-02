package com.zachvlat.gamelibrary.library.model

import kotlinx.serialization.Serializable

@Serializable
data class GameInfo(
    val store: Store,
    val appName: String,
    val title: String,
    val developer: String?,
    val description: String?,
    val artCover: String?,
    val artSquare: String?,
    val artLogo: String?,
    val artBackground: String?,
    val releaseDate: String?,
    val genres: List<String>?,
    val canRunOffline: Boolean,
    val storeUrl: String?,
    val isLinuxNative: Boolean,
    val isMacNative: Boolean,
    val playtimeMinutes: Int? = null,
    val playtimeText: String? = null,
    val lastPlayedText: String? = null,
    val rating: Int? = null,
    val platforms: List<String>? = null,
    val gameModes: List<String>? = null,
    val themes: List<String>? = null,
    val timeToBeatHastilyMinutes: Int? = null,
    val timeToBeatNormallyMinutes: Int? = null,
    val timeToBeatCompletelyMinutes: Int? = null
)
