package app.jjerrell.proofed.ui.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.jjerrell.proofed.AppBarState
import org.jetbrains.compose.resources.stringResource
import proofit.composeapp.generated.resources.Res
import proofit.composeapp.generated.resources.back_button

/** Composable that displays the topBar and displays back button if back navigation is possible. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProofAppBar(
    appBarState: AppBarState,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val foo = TopAppBarDefaults.topAppBarColors()
    when (appBarState) {
        AppBarState.Gone -> return
        else -> {
            TopAppBar(
                title = { appBarState.title?.invoke() },
                modifier = modifier,
                navigationIcon = {
                    AnimatedVisibility(
                        visible = appBarState.canNavigateBack,
                        modifier = Modifier.padding(top = 8.dp),
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        IconButton(onClick = navigateUp) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = stringResource(Res.string.back_button)
                            )
                        }
                    }
                    appBarState.leadingActions?.invoke()
                },
                actions = { appBarState.trailingActions?.invoke() }
            )
        }
    }
}
