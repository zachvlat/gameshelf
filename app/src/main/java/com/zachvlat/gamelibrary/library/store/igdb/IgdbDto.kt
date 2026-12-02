package com.zachvlat.gamelibrary.library.store.igdb

import kotlinx.serialization.Serializable

@Serializable
data class IgdbTokenResponse(
    val access_token: String,
    val expires_in: Long,
    val token_type: String = ""
)

@Serializable
data class IgdbGame(
    val id: Long = 0,
    val name: String? = null,
    val summary: String? = null,
    val first_release_date: Long? = null,
    val cover: IgdbCover? = null,
    val involved_companies: List<IgdbInvolvedCompany>? = null,
    val genres: List<IgdbNamed>? = null,
    val platforms: List<IgdbNamed>? = null,
    val game_modes: List<IgdbNamed>? = null,
    val themes: List<IgdbNamed>? = null,
    val rating: Double? = null,
    val aggregated_rating: Double? = null
)

@Serializable
data class IgdbTimeToBeat(
    val game_id: Long = 0,
    val hastily: Int? = null,
    val normally: Int? = null,
    val completely: Int? = null
)

@Serializable
data class IgdbCover(
    val url: String? = null
)

@Serializable
data class IgdbInvolvedCompany(
    val developer: Boolean = false,
    val company: IgdbCompany? = null
)

@Serializable
data class IgdbCompany(
    val name: String? = null
)

@Serializable
data class IgdbNamed(
    val name: String? = null
)