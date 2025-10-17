package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.filkom.mycv2.viewmodel.AuthFlow
import com.filkom.mycv2.viewmodel.AuthViewModel

@Composable
fun DetailScreen(navController: NavController, authViewModel: AuthViewModel = viewModel()) {
    val userData by authViewModel.userData.collectAsState()
    val authFlow by authViewModel.authFlow.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("DETAIL")
        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "NIM: ${userData.nim}", fontSize = 14.sp)
        Text(text = "Nama: ${userData.nama}", fontSize = 14.sp)

        if (authFlow == AuthFlow.DAFTAR) {
            Text(text = "Email: ${userData.email}", fontSize = 14.sp)
            Text(text = "Alamat: ${userData.alamat}", fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.popBackStack("login", inclusive = false) }) {
            Text("Kembali ke Login")
        }
    }
}