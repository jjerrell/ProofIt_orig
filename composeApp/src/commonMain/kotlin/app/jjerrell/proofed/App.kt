package app.jjerrell.proofed

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import app.jjerrell.proofed.ui.component.ProofAppBar
import app.jjerrell.proofed.ui.navigation.ProofNavHost
import app.jjerrell.proofed.ui.navigation.ProofScreen
import app.jjerrell.proofed.ui.theme.WarmLoafTheme
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinContext

@Composable
@Preview
fun App(navController: NavHostController = rememberNavController()) {
    // Get current back stack entry
    val backStackEntry by navController.currentBackStackEntryAsState()
    // Get the name of the current screen
//    val currentScreen = ProofScreen.fromRoute(backStackEntry?.destination?.route)

    // Prepare for control of the Scaffold
    var scaffoldState: AppBarState by remember { mutableStateOf(AppBarState.Default) }

    KoinContext {
        WarmLoafTheme {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                topBar = {
                    ProofAppBar(
                        appBarState = scaffoldState,
                        navigateUp = { navController.navigateUp() }
                    )
                },
                floatingActionButton = { scaffoldState.fab?.invoke() }
            ) { innerPadding ->
                ProofNavHost(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(horizontal = 16.dp),
                    navController = navController,
                    setAppBarState = { scaffoldState = it ?: AppBarState.Default }
                )
            }
        }
    }
}

sealed interface AppBarState {
    val title: @Composable (() -> Unit)??
        get() = null

    val canNavigateBack: Boolean
        get() = false

    val leadingActions: @Composable (() -> Unit)?
        get() = null

    val trailingActions: @Composable (() -> Unit)?
        get() = null

    val fab: @Composable (() -> Unit)?
        get() = null

    data class Visible(
        override val title: @Composable (() -> Unit)? = null,
        override val canNavigateBack: Boolean = false,
        override val leadingActions: @Composable (() -> Unit)? = null,
        override val trailingActions: @Composable (() -> Unit)? = null,
        override val fab: @Composable (() -> Unit)? = null
    ) : AppBarState {
        constructor(
            titleRes: StringResource?,
            canNavigateBack: Boolean = false,
            leadingActions: @Composable (() -> Unit)? = null,
            trailingActions: @Composable (() -> Unit)? = null,
            fab: @Composable (() -> Unit)? = null
        ) : this(
            title = { titleRes?.let { Text(stringResource(it)) } },
            canNavigateBack = canNavigateBack,
            leadingActions = leadingActions,
            trailingActions = trailingActions,
            fab = fab
        )

        constructor(
            title: String?,
            canNavigateBack: Boolean = false,
            leadingActions: @Composable (() -> Unit)? = null,
            trailingActions: @Composable (() -> Unit)? = null,
            fab: @Composable (() -> Unit)? = null
        ) : this(
            title = { title?.let { Text(it) } },
            canNavigateBack = canNavigateBack,
            leadingActions = leadingActions,
            trailingActions = trailingActions,
            fab = fab
        )
    }

    data object Default : AppBarState

    data object Gone : AppBarState
}
