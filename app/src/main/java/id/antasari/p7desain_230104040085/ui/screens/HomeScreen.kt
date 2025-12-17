package id.antasari.p7desain_230104040085.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Person

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onGoProfile: () -> Unit,
    onGoSettings: () -> Unit,
    onLogout: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize()) {

        Column {

            TopAppBar(
                title = { Text("Home") },
                actions = {
                    IconButton(onClick = onGoProfile) {
                        Icon(Icons.Default.Person, contentDescription = "Profile")
                    }
                    IconButton(onClick = onGoSettings) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            )

            Spacer(Modifier.height(16.dp))

            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "Selamat Datang",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(Modifier.height(12.dp))

                Button(onClick = onLogout) {
                    Text("Logout")
                }
            }
        }
    }
}
