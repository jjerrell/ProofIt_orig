package app.jjerrell.proofed.ui.sequence

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.LocalLifecycleOwner
import app.jjerrell.proofed.AppBarState
import app.jjerrell.proofed.ui.step.ProofStepMenuItem
import kotlin.uuid.Uuid

@Composable
fun ProofSequencePage(
    modifier: Modifier = Modifier,
    sequenceId: Uuid,
    viewModel: ProofSequencePageViewModel,
    setAppBarState: (AppBarState?) -> Unit
) {
    LaunchedEffect(Unit) {
        setAppBarState(
            AppBarState.Visible(
                title =
                    (viewModel.state as? ProofSequencePageViewModel.State.Success)?.sequence?.name
            )
        )
    }
    // Setup to ensure the list is refreshed when the screen is shown
    val lifecycle = LocalLifecycleOwner.current
    DisposableEffect(lifecycle) {
        viewModel.getSequence(sequenceId)
        onDispose {}
    }
    val isLoadingOrError =
        viewModel.state is ProofSequencePageViewModel.State.Loading ||
            viewModel.state is ProofSequencePageViewModel.State.Error
    LazyColumn(
        modifier = modifier,
        verticalArrangement =
            if (isLoadingOrError) {
                Arrangement.Center
            } else {
                Arrangement.Top
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (val capturedState = viewModel.state) {
            ProofSequencePageViewModel.State.Loading -> {
                item { CircularProgressIndicator() }
            }
            is ProofSequencePageViewModel.State.Success ->
                items(items = capturedState.sequence.steps, key = { it.id }) { stepItem ->
                    ProofStepMenuItem(sequence = capturedState.sequence, sequenceStep = stepItem)
                }
            is ProofSequencePageViewModel.State.Error -> {
                item {
                    Text(text = "We're sorry, but something went wrong. Please try again.")
                    TextButton(onClick = { viewModel.getSequence(sequenceId) }) {
                        Text(text = "Try Again")
                    }
                }
            }
            null -> {}
        }
    }
}
