package com.example.jetpacktutorial.ui.theme.owner

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpacktutorial.R
import com.example.jetpacktutorial.ui.theme.WorkOrder
import com.example.jetpacktutorial.ui.theme.Lexend


@Composable
fun PendingScreen(
    workOrders: List<WorkOrder>,
    onBackClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {

                Image(
                    painter = painterResource(id = R.drawable.backicon),
                    contentDescription = "Back",
                    modifier = Modifier
                        .size(55.dp)
                        .align(Alignment.CenterStart)
                        .clickable { onBackClick() }
                )

                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Pending",
                    fontFamily = Lexend,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color(0xFF5F5BD5),
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        CompactSearchBar(
            value = "",
            onValueChange = {}
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row (
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(
                text = "Pending ",
                fontFamily = Lexend,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.width(6.dp))

            Box(
                modifier = Modifier
                    .size(20.dp) // circle size
                    .background(Color(0xFFE7B212), shape = CircleShape),
                contentAlignment = Alignment.Center
            ){
                Text(
                    text = workOrders.size.toString(),
                    fontFamily = Lexend,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn (
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ){
            items(workOrders) { order ->
                WorkOrderCard(
                    order = order,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

    }
}

@Composable
fun CompactSearchBar(
    value: String,
    onValueChange: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(45.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Color.White) // Background of search bar
            .border(1.dp, Color.Gray.copy(alpha = 0.3f), RoundedCornerShape(24.dp)),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.searchicon),
                contentDescription = "Search",
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(
                    fontSize = 14.sp,
                    color = Color.Black,
                    fontFamily = Lexend
                ),
                modifier = Modifier.weight(1f),
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text(
                            text = "Search",
                            color = Color.Gray,
                            fontSize = 14.sp,
                            fontFamily = Lexend
                        )
                    }
                    innerTextField()
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPendingScreen() {
    val sampleOrders = listOf(
        WorkOrder("COMPANY/IND/LOTO/PW-1144", "Umesh Sarpate", "12356", "15-08-2025", "--"),
        WorkOrder("COMPANY/IND/LOTO/PW-2498", "Sandesh Patil", "234789", "15-08-2025", "--"),
        WorkOrder("COMPANY/IND/LOTO/PW-3142", "Rahul More", "654321", "15-08-2025", "--"),
        WorkOrder("COMPANY/IND/LOTO/PW-4512", "Akshay Jadhav", "987654", "16-08-2025", "--")
    )
    PendingScreen(workOrders = sampleOrders)
}
