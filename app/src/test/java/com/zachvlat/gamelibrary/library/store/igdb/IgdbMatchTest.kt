package com.zachvlat.gamelibrary.library.store.igdb

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class IgdbMatchTest {

    private fun game(name: String) = IgdbGame(id = name.hashCode().toLong(), name = name)

    @Test
    fun `exact title wins over a containing title`() {
        val results = listOf(game("Hades II"), game("Hades"))
        assertEquals("Hades", IgdbClient.pickBestMatch(results, "Hades")?.name)
    }

    @Test
    fun `containing title is used when there is no exact match`() {
        val results = listOf(game("Hades II"), game("Hades"))
        assertEquals("Hades II", IgdbClient.pickBestMatch(results, "Hades II Soundtrack")?.name)
    }

    @Test
    fun `short result name inside long title matches`() {
        val results = listOf(game("The Witcher 3"))
        assertEquals("The Witcher 3", IgdbClient.pickBestMatch(results, "The Witcher 3: Wild Hunt")?.name)
    }

    @Test
    fun `falls back to the first result`() {
        val results = listOf(game("Alpha"), game("Beta"))
        assertEquals("Alpha", IgdbClient.pickBestMatch(results, "Gamma")?.name)
    }

    @Test
    fun `no results gives null`() {
        assertNull(IgdbClient.pickBestMatch(emptyList(), "Hades"))
    }
}
