package dev.forsythe.aimindspace.core.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class AppRoutes {

    @Serializable
    object Home: AppRoutes()
}