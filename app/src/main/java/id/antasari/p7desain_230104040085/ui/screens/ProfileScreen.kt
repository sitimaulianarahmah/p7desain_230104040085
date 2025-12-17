package id.antasari.p7desain_230104040085.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack  // ⬅ IMPORT BARU

@ExperimentalMaterial3Api
@Composable
fun ProfileScreen(onBack: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize()) {

        Column {

            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,   // ⬅ IKON BARU
                            contentDescription = "Back"
                        )
                    }
                }
            )

            Spacer(Modifier.height(16.dp))

            Column(modifier = Modifier.padding(16.dp)) {
                Text("Nama: Siti Mauliana Rahmah")
                Spacer(Modifier.height(8.dp))
                Text("Email: 230104040085@mhs.uin-antasari.ac.id")
            }
        }
    }
}
