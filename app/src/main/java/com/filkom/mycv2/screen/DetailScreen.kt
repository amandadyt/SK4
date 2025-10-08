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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun DetailScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("DETAIL")
        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "NIM: 235150401111046", fontSize = 14.sp)
        Text(text = "Nama: Amanda Diyanti Putri", fontSize = 14.sp)
        Text(text = "Email: amandadiyanti@student.ub.ac.id", fontSize = 14.sp)
        Text(text = "Alamat: Kota Malang", fontSize = 14.sp)

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("daftar") }) {
            Text("Daftar")
        }
    }
}