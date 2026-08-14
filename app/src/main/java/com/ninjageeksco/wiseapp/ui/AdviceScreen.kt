package com.ninjageeksco.wiseapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ninjageeksco.wiseapp.ui.theme.WiseAppTheme

@Composable
fun AdviceScreen(
    modifier: Modifier = Modifier,
    viewModel: AdviceViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    AdviceContent(
        state = state,
        onRefresh = { viewModel.fetchAdvice() },
        modifier = modifier
    )
}

@Composable
fun AdviceContent(
    state: AdviceState,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        when (state) {
            is AdviceState.Loading -> {
                CircularProgressIndicator()
            }
            is AdviceState.Success -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "\"${state.advice}\"",
                        style = MaterialTheme.typography.headlineMedium,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    Button(onClick = onRefresh) {
                        Text("Get New Advice")
                    }
                }
            }
            is AdviceState.Error -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = state.message,
                        color = Color.Red,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = onRefresh) {
                        Text("Retry")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AdviceScreenLoadingPreview() {
    WiseAppTheme {
        AdviceContent(state = AdviceState.Loading, onRefresh = {})
    }
}

@Preview(showBackground = true)
@Composable
fun AdviceScreenSuccessPreview() {
    WiseAppTheme {
        AdviceContent(
            state = AdviceState.Success("Always trust your instincts."),
            onRefresh = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AdviceScreenErrorPreview() {
    WiseAppTheme {
        AdviceContent(
            state = AdviceState.Error("Failed to fetch advice. Please try again."),
            onRefresh = {}
        )
    }
}
