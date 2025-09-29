package com.example.jetpacktutorial.ui.theme.owner

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage



@Composable
fun ResultScreen(
    scannedLink: String,
    viewModel: QRScanViewModel = viewModel()
) {
    LaunchedEffect(scannedLink) {
        viewModel.fetchDataFromLink(scannedLink)
    }

    val response = viewModel.data
    val isLoading = viewModel.isLoading
    val error = viewModel.errorMessage

    when {
        isLoading -> Text("Loading...")
        error != null -> Text("Error: $error", color = Color.Red)
        response != null -> {
            Column(modifier = Modifier
                .padding(16.dp)) {
                AsyncImage(
                    model = response.result.imageURL,
                    contentDescription = "Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )

                LazyColumn {
                    items(response.result.testList) { item ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                                .background(Color(0xFFF1F1F1), RoundedCornerShape(8.dp))
                                .padding(12.dp)
                        ) {
                            Text("ID: ${item.id}", fontWeight = FontWeight.Bold)
                            Text("Energy: ${item.energy_source ?: "N/A"}")
                            Text("Location: ${item.location ?: "N/A"}")
                        }
                    }
                }
            }
        }
    }
}


