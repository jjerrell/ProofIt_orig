package app.jjerrell.proofed.ui.navigation

import org.jetbrains.compose.resources.StringResource
import proofit.composeapp.generated.resources.Res
import proofit.composeapp.generated.resources.app_name

sealed interface Destination {
    val name: String
    val route: String
    val title: StringResource

    data object NavigateUp : Destination {
        override val name: String = ""
        override val route: String = ""
        override val title: StringResource = Res.string.app_name
    }
}

/** enum values that represent the screens in the app */
enum class ProofScreen(override val title: StringResource = Res.string.app_name) : Destination {
    Start,
    Sequence {
        override val route: String = super.route + "/{sequenceId}"
    },
    CreateSequence;

    override val route: String
        get() = name

    companion object {
        fun fromRoute(route: String?): ProofScreen =
            when (route?.substringBefore("/")) {
                Sequence.name -> Sequence
                else -> Start
            }
    }
}
