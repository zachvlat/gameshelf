package com.zachvlat.gamelibrary.library.cache

import com.zachvlat.gamelibrary.library.model.GameInfo
import com.zachvlat.gamelibrary.library.model.Store

class LibraryCache(private val database: AppDatabase) {

    companion object {
        private const val DEFAULT_TTL_MS = 7 * 24 * 60 * 60 * 1000L
    }

    private val dao = database.gameCacheDao()

    suspend fun getCachedGames(store: Store, ttlMs: Long = DEFAULT_TTL_MS): List<GameInfo>? {
        val lastFetched = dao.getLastFetchedAt(store.name) ?: return null
        if (System.currentTimeMillis() - lastFetched > ttlMs) {
            return null
        }
        return dao.getGamesForStore(store.name).map { it.toGameInfo() }
    }

    suspend fun cacheGames(store: Store, games: List<GameInfo>): List<GameInfo> {
        val now = System.currentTimeMillis()
        val existing = dao.getGamesForStore(store.name).associateBy { it.appName }
        val merged = games.map { it.mergeMissingFrom(existing[it.appName]?.toGameInfo()) }
        dao.replaceGamesForStore(store.name, merged.map { it.toCachedGame(now) })
        return merged
    }

    suspend fun getGame(store: Store, appName: String): GameInfo? {
        return dao.getGame(store.name, appName)?.toGameInfo()
    }

    suspend fun updateGame(game: GameInfo) {
        dao.insertGame(game.toCachedGame(System.currentTimeMillis()))
    }

    suspend fun deleteGame(store: Store, appName: String) {
        dao.deleteGame(store.name, appName)
    }

    suspend fun hasGame(store: Store, appName: String): Boolean {
        return dao.countGame(store.name, appName) > 0
    }

    suspend fun invalidate(store: Store) {
        dao.deleteGamesForStore(store.name)
    }

    suspend fun invalidateAll() {
        dao.deleteAll()
    }
}

internal fun GameInfo.mergeMissingFrom(old: GameInfo?): GameInfo {
    if (old == null) return this
    return copy(
        developer = developer ?: old.developer,
        description = description ?: old.description,
        artCover = artCover ?: old.artCover,
        artSquare = artSquare ?: old.artSquare,
        artLogo = artLogo ?: old.artLogo,
        artBackground = artBackground ?: old.artBackground,
        releaseDate = releaseDate ?: old.releaseDate,
        genres = genres?.takeUnless { it.isEmpty() } ?: old.genres,
        storeUrl = storeUrl ?: old.storeUrl,
        playtimeMinutes = playtimeMinutes ?: old.playtimeMinutes,
        playtimeText = playtimeText?.takeUnless { it.isBlank() } ?: old.playtimeText,
        lastPlayedText = lastPlayedText?.takeUnless { it.isBlank() } ?: old.lastPlayedText,
        rating = rating ?: old.rating,
        platforms = platforms?.takeUnless { it.isEmpty() } ?: old.platforms,
        gameModes = gameModes?.takeUnless { it.isEmpty() } ?: old.gameModes,
        themes = themes?.takeUnless { it.isEmpty() } ?: old.themes,
        timeToBeatHastilyMinutes = timeToBeatHastilyMinutes ?: old.timeToBeatHastilyMinutes,
        timeToBeatNormallyMinutes = timeToBeatNormallyMinutes ?: old.timeToBeatNormallyMinutes,
        timeToBeatCompletelyMinutes = timeToBeatCompletelyMinutes ?: old.timeToBeatCompletelyMinutes
    )
}

private fun CachedGame.toGameInfo(): GameInfo {
    return GameInfo(
        store = Store.valueOf(store),
        appName = appName,
        title = title,
        developer = developer,
        description = description,
        artCover = artCover,
        artSquare = artSquare,
        artLogo = artLogo,
        artBackground = artBackground,
        releaseDate = releaseDate,
        genres = genres?.split(",")?.filter { it.isNotBlank() },
        canRunOffline = canRunOffline,
        storeUrl = storeUrl,
        isLinuxNative = isLinuxNative,
        isMacNative = isMacNative,
        playtimeMinutes = playtimeMinutes,
        playtimeText = playtimeText,
        lastPlayedText = lastPlayedText,
        rating = rating,
        platforms = platforms?.split(",")?.filter { it.isNotBlank() },
        gameModes = gameModes?.split(",")?.filter { it.isNotBlank() },
        themes = themes?.split(",")?.filter { it.isNotBlank() },
        timeToBeatHastilyMinutes = timeToBeatHastilyMinutes,
        timeToBeatNormallyMinutes = timeToBeatNormallyMinutes,
        timeToBeatCompletelyMinutes = timeToBeatCompletelyMinutes
    )
}

private fun GameInfo.toCachedGame(fetchedAt: Long): CachedGame {
    return CachedGame(
        id = "${store.name}_${appName}",
        store = store.name,
        appName = appName,
        title = title,
        developer = developer,
        description = description,
        artCover = artCover,
        artSquare = artSquare,
        artLogo = artLogo,
        artBackground = artBackground,
        releaseDate = releaseDate,
        genres = genres?.joinToString(","),
        canRunOffline = canRunOffline,
        storeUrl = storeUrl,
        isLinuxNative = isLinuxNative,
        isMacNative = isMacNative,
        playtimeMinutes = playtimeMinutes,
        playtimeText = playtimeText,
        lastPlayedText = lastPlayedText,
        rating = rating,
        platforms = platforms?.joinToString(","),
        gameModes = gameModes?.joinToString(","),
        themes = themes?.joinToString(","),
        timeToBeatHastilyMinutes = timeToBeatHastilyMinutes,
        timeToBeatNormallyMinutes = timeToBeatNormallyMinutes,
        timeToBeatCompletelyMinutes = timeToBeatCompletelyMinutes,
        lastFetchedAt = fetchedAt
    )
}
