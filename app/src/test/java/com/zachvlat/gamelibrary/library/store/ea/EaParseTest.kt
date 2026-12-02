package com.zachvlat.gamelibrary.library.store.ea

import org.junit.Assert.assertEquals
import org.junit.Test

class EaParseTest {

    private fun item(name: String, type: String = "SALES", status: String = "FULFILLED") =
        EaOrderItem(name = name, thumbnail = "cover.jpg", itemType = type, status = status)

    @Test
    fun `only completed fulfilled sales items become games`() {
        val response = EaOrderHistoryResponse(
            result = EaResult(
                orders = listOf(
                    EaOrder(
                        date = "2024-01-01",
                        status = "Completed",
                        items = listOf(
                            item("Mass Effect"),
                            item("Mass Effect"),
                            item("Soundtrack", type = "OTHER"),
                            item("Broken", status = "CANCELLED")
                        )
                    ),
                    EaOrder(
                        date = "2024-02-01",
                        status = "Pending",
                        items = listOf(item("Dragon Age"))
                    )
                )
            )
        )

        val games = EaStoreClient.parseGames(response)

        assertEquals(listOf("Mass Effect"), games.map { it.title })
        assertEquals("ea_mass_effect", games.single().appName)
        assertEquals("2024-01-01", games.single().releaseDate)
    }
}
