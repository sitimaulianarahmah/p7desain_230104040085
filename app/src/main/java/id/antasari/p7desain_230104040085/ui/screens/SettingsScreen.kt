package id.antasari.p7desain_230104040085.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack  // ⬅ WAJIB

@ExperimentalMaterial3Api
@Composable
fun SettingsScreen(
    isDark: Boolean,
    onDarkModeToggle: (Boolean) -> Unit,
    onBack: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize()) {

        Column {

            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack, // ⬅ TIDAK deprecated
                            contentDescription = "Back"
                        )
                    }
                }
            )

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Dark Mode", style = MaterialTheme.typography.bodyLarge)

                Switch(
                    checked = isDark,
                    onCheckedChange = onDarkModeToggle
                )
            }
        }
    }
}
