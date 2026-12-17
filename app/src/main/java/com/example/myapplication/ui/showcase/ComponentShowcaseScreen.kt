package com.example.myapplication.ui.showcase

import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.components.KitButton
import com.example.myapplication.ui.components.KitButtonStyle
import com.example.myapplication.ui.components.KitCard
import com.example.myapplication.ui.components.KitSearchBar
import com.example.myapplication.ui.components.KitTextField
import com.example.myapplication.ui.components.Status
import com.example.myapplication.ui.components.StatusChip

@Composable
fun ComponentShowcaseScreen(
    useDynamic: Boolean,
    onDynamicChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    // This screen is the ONLY place that holds state.
    var name by rememberSaveable { mutableStateOf("") }
    var query by rememberSaveable { mutableStateOf("") }
    var expanded by rememberSaveable { mutableStateOf(false) }
    var status by rememberSaveable { mutableStateOf(Status.Pending) }
    val dynamicSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    Scaffold(modifier = modifier) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "Component Kit",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Dynamic color", Modifier.weight(1f))
                Switch(
                    checked = useDynamic && dynamicSupported,
                    onCheckedChange = onDynamicChange,
                    enabled = dynamicSupported
                )
            }

            KitTextField(
                value = name,
                onValueChange = { name = it },
                label = "Your name",
                errorMessage = if (name.length > 20) "Maximum 20 characters" else null
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KitButton("Next status", onClick = {
                    val all = Status.values()
                    status = all[(status.ordinal + 1) % all.size]
                })
                KitButton(
                    "Reset",
                    onClick = { status = Status.Pending },
                    style = KitButtonStyle.Outlined
                )
            }

            KitSearchBar(value = query, onValueChange = { query = it })

            KitCard(
                title = "Lab 2-D",
                subtitle = "Tap to see details",
                expanded = expanded,
                onExpandedChange = { expanded = it },
                trailing = { StatusChip(status) }
            ) {
                Text("Hello, ${name.ifBlank { "student" }}! This card reads only from MaterialTheme.")
            }
        }
    }
}
