package dev.ymuratov.navigation3

import kotlinx.serialization.Serializable

sealed class Screen {
    @Serializable
    data object RouteA : Screen()

    @Serializable
    data class RouteB(val id: String) : Screen()
}