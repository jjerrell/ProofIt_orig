package app.jjerrell.proofed.ui.sequence.edit

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.LocalLifecycleOwner
import app.jjerrell.proofed.AppBarState
import app.jjerrell.proofed.ui.component.MenuItem
import app.jjerrell.proofed.ui.navigation.ProofScreen
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun EditProofSequencePage(
    modifier: Modifier = Modifier,
    viewModel: EditProofSequencePageViewModel,
    setAppBarState: (AppBarState?) -> Unit,
    onNavigateUp: () -> Unit
) {
    LaunchedEffect(Unit) {
        setAppBarState(
            AppBarState.Visible(
                titleRes = ProofScreen.CreateSequence.title,
                canNavigateBack = true,
                trailingActions = {
                    IconButton(
                        onClick = { viewModel.validateAndSaveSequence(onNavigateUp) },
                        enabled = viewModel.sequenceIsValid,
                        content = {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Save Sequence"
                            )
                        }
                    )
                }
            )
        )
    }
    val lifecycle = LocalLifecycleOwner.current
    DisposableEffect(lifecycle) {
        viewModel.initializeState()
        onDispose {}
    }
    Column(modifier = modifier) {
        when (val currentState = viewModel.state) {
            is EditProofSequencePageViewModel.State.Loading -> {
                CircularProgressIndicator()
            }
            is EditProofSequencePageViewModel.State.Success -> {
                TextField(
                    value = viewModel.sequenceName,
                    onValueChange = { viewModel.validateAndSetSequenceName(it) },
                    label = { Text(text = "Sequence Name") },
                    placeholder = { Text(text = "Sequence Name") },
                    trailingIcon = {
                        // Clear
                        IconButton(onClick = { viewModel.validateAndSetSequenceName("") }) {
                            Icon(Icons.Outlined.Delete, contentDescription = "Clear")
                        }
                    },
                    isError = !viewModel.sequenceNameIsValid,
                    modifier = Modifier.fillMaxWidth()
                )
                currentState.sequence.steps.forEach { currentStep ->
                    val parameter =
                        when (val currentAction = viewModel.action) {
                            is EditProofSequencePageViewModel.Action.EditStep -> currentAction.step
                            else -> null
                        }
                    val key = viewModel.action.hashCode() + (parameter?.hashCode() ?: 0)

                    AnimatedContent(parameter?.id == currentStep.id) { isEditingStep ->
                        if (isEditingStep) {
                            EditProofStep(
                                viewModel =
                                koinViewModel(key = key.toString()) { parametersOf(parameter) },
                                onCancel = { viewModel.cancelAction() },
                                onComplete = { viewModel.addStep(it) }
                            )
                        } else {
                            MenuItem(
                                modifier = Modifier.fillMaxWidth(),
                                onClick = { viewModel.editStepAction(currentStep) },
                                icon = {},
                                content = { Text(currentStep.name) }
                            )
                        }
                    }
                }
            }
            is EditProofSequencePageViewModel.State.Error -> {
                Text(text = "Error")
            }
        }
        AnimatedContent(targetState = viewModel.action) {
            if (it == EditProofSequencePageViewModel.Action.AddStep) {
                val key = viewModel.action.hashCode()
                EditProofStep(
                    viewModel = koinViewModel(key = key.toString()) { parametersOf(null) },
                    onCancel = { viewModel.cancelAction() },
                    onComplete = { viewModel.addStep(it) }
                )
            } else {
                TextButton(
                    onClick = {
                        viewModel.addNewStepAction()
                    }
                ) {
                    Text(text = "Add Step")
                }
            }
        }
    }
}
