package com.zachvlat.gamelibrary.library.store.ubisoft

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class UbisoftMappingTest {

    @Test
    fun mapsScrapedPlaytimeAndPlatform() {
        val game = UbisoftGameData(
            name = "Assassin's Creed",
            cover = "cover.jpg",
            playTime = "12h 30m",
            lastPlayed = "2 days ago",
            platform = "PC"
        ).toGameInfo()

        assertEquals("12h 30m", game.playtimeText)
        assertEquals("2 days ago", game.lastPlayedText)
        assertEquals(listOf("PC"), game.platforms)
        assertNull(game.playtimeMinutes)
    }

    @Test
    fun blankScrapedValuesAreDropped() {
        val game = UbisoftGameData(
            name = "Far Cry",
            playTime = " ",
            lastPlayed = "",
            platform = ""
        ).toGameInfo()

        assertNull(game.playtimeText)
        assertNull(game.lastPlayedText)
        assertNull(game.platforms)
    }
}
