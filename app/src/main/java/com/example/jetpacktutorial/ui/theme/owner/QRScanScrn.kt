package com.example.jetpacktutorial.ui.theme.owner

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.jetpacktutorial.R
import com.example.jetpacktutorial.ui.theme.Lexend

@Composable
fun QrScanScreen(
    navController: NavController,
    onBackClick: () -> Unit
) {
    val bottomBarHeight = 80.dp
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .padding(10.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(R.drawable.backicon),
                    contentDescription = "back",
                    modifier = Modifier
                        .size(55.dp)
                        .align(Alignment.CenterStart)
                        .clickable {
                            onBackClick()
                        }
                )
                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "QR Scan",
                    fontFamily = Lexend,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color(0xFF5F5BD5),
                    modifier = Modifier.align(Alignment.Center)
                )

            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.qrimg),
                contentDescription = "QR Scan",
                modifier = Modifier.size(150.dp)
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Please scan QR code on machine to proceed with generating the work order.",
                fontSize = 14.sp,
                fontFamily = Lexend,
                color = Color(0x87878787),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier.widthIn(max = 280.dp)
            )
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 28.dp, start = 23.dp, end = 23.dp)
    ) {
        Button(
            onClick = { navController.navigate("permission") },
            modifier = Modifier
                .fillMaxWidth()
                .height(46.dp)
                .align(Alignment.BottomCenter),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5C3DFF)),
            shape = RoundedCornerShape(50.dp)
        ) {
            Text(
                text = "Scan",
                fontSize = 16.sp,
                color = Color.White,
                fontFamily = Lexend
            )
        }
        Spacer(modifier = Modifier.height(bottomBarHeight))
    }

}

