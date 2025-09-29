package com.example.jetpacktutorial.ui.theme.owner

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jetpacktutorial.R

@Preview(showBackground = true)
@Composable
fun machineScreen(){

    Column (
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(10.dp)
    ){
        Image(
            painter = painterResource(R.drawable.backicon),
            contentDescription = "back",
            modifier = Modifier
                .size(55.dp)
                .align(Alignment.Start)
        )


            Image(
                painter = painterResource(R.drawable.mchineimg),
                contentDescription = "machine",
                modifier = Modifier
                    .fillMaxSize()

            )

    }
}