package android.reagent.app.navigation

import kotlinx.serialization.Serializable

sealed interface Destination {

    @Serializable
    data object Tester : Destination

    @Serializable
    data object Monitoring : Destination
}