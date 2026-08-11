package com.calmsprout.app.ui.screens.onboarding

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.calmsprout.app.R
import com.calmsprout.app.ui.components.NumericKeypad
import com.calmsprout.app.ui.components.PinDotsIndicator
import com.calmsprout.app.ui.theme.CalmSproutTheme

private const val PIN_LENGTH = 4

@Composable
fun CreateParentPinScreen(
    onPinCreated: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var pin by remember { mutableStateOf("") }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
                .padding(top = 64.dp, bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(id = R.string.create_pin_title),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(id = R.string.create_pin_subtitle),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

            PinDotsIndicator(filledCount = pin.length)

            Spacer(modifier = Modifier.weight(1f))

            NumericKeypad(
                onDigitClick = { digit ->
                    if (pin.length < PIN_LENGTH) {
                        pin += digit
                    }
                },
                onBackspaceClick = {
                    if (pin.isNotEmpty()) {
                        pin = pin.dropLast(1)
                    }
                },
                onConfirmClick = {
                    if (pin.length == PIN_LENGTH) {
                        onPinCreated(pin)
                    }
                },
                confirmEnabled = pin.length == PIN_LENGTH
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CreateParentPinScreenPreview() {
    CalmSproutTheme {
        CreateParentPinScreen(onPinCreated = {})
    }
}
