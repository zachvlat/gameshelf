package com.zachvlat.gamelibrary.library.cache

import com.zachvlat.gamelibrary.library.model.GameInfo
import com.zachvlat.gamelibrary.library.model.Store
import org.junit.Assert.assertEquals
import org.junit.Test

class CacheMergeTest {

    private fun game(
        title: String = "Team Fortress 2",
        developer: String? = null,
        description: String? = null,
        genres: List<String>? = null,
        playtimeMinutes: Int? = null,
        playtimeText: String? = null,
        lastPlayedText: String? = null,
        rating: Int? = null,
        platforms: List<String>? = null,
        gameModes: List<String>? = null,
        themes: List<String>? = null,
        timeToBeatNormallyMinutes: Int? = null
    ) = GameInfo(
        store = Store.STEAM,
        appName = "tf2",
        title = title,
        developer = developer,
        description = description,
        artCover = null,
        artSquare = null,
        artLogo = null,
        artBackground = null,
        releaseDate = null,
        genres = genres,
        canRunOffline = false,
        storeUrl = null,
        isLinuxNative = false,
        isMacNative = false,
        playtimeMinutes = playtimeMinutes,
        playtimeText = playtimeText,
        lastPlayedText = lastPlayedText,
        rating = rating,
        platforms = platforms,
        gameModes = gameModes,
        themes = themes,
        timeToBeatNormallyMinutes = timeToBeatNormallyMinutes
    )

    @Test
    fun `store refresh keeps cached IGDB fields`() {
        val cached = game(
            developer = "Valve",
            description = "Class-based shooter",
            genres = listOf("Shooter"),
            rating = 82,
            platforms = listOf("PC"),
            gameModes = listOf("Multiplayer"),
            themes = listOf("Action"),
            timeToBeatNormallyMinutes = 720
        )
        val fresh = game(playtimeMinutes = 150)

        val merged = fresh.mergeMissingFrom(cached)

        assertEquals("Valve", merged.developer)
        assertEquals("Class-based shooter", merged.description)
        assertEquals(listOf("Shooter"), merged.genres)
        assertEquals(82, merged.rating)
        assertEquals(listOf("PC"), merged.platforms)
        assertEquals(listOf("Multiplayer"), merged.gameModes)
        assertEquals(listOf("Action"), merged.themes)
        assertEquals(720, merged.timeToBeatNormallyMinutes)
        assertEquals(150, merged.playtimeMinutes)
    }

    @Test
    fun `fresh store values win`() {
        val cached = game(
            playtimeText = "10 hours",
            lastPlayedText = "yesterday",
            platforms = listOf("PS4")
        )
        val fresh = game(
            playtimeText = "12 hours",
            lastPlayedText = "today",
            platforms = listOf("PS5")
        )

        val merged = fresh.mergeMissingFrom(cached)

        assertEquals("12 hours", merged.playtimeText)
        assertEquals("today", merged.lastPlayedText)
        assertEquals(listOf("PS5"), merged.platforms)
    }

    @Test
    fun `blank fresh text does not erase cached text`() {
        val merged = game(playtimeText = "  ").mergeMissingFrom(game(playtimeText = "10 hours"))

        assertEquals("10 hours", merged.playtimeText)
    }
}
