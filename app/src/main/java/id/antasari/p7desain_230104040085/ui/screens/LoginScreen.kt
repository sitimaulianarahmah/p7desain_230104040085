package id.antasari.p7desain_230104040085.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.antasari.p7desain_230104040085.components.AppTextField
import id.antasari.p7desain_230104040085.components.PrimaryButton

@Composable
fun LoginScreen(onLogin: () -> Unit) {
    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Welcome", style = MaterialTheme.typography.displayLarge)
            Spacer(modifier = Modifier.height(24.dp))

            AppTextField(value = user, onValueChange = { user = it }, label = "Username")
            Spacer(modifier = Modifier.height(12.dp))
            AppTextField(value = pass, onValueChange = { pass = it }, label = "Password")
            Spacer(modifier = Modifier.height(16.dp))
            PrimaryButton(text = "Login", onClick = onLogin)
        }
    }
}
