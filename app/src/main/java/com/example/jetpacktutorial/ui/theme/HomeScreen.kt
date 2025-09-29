package com.example.jetpacktutorial.ui.theme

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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackapplication.ui.theme.LocalDimens
import com.example.jetpacktutorial.Permit
import com.example.jetpacktutorial.R

@Preview
@Composable
fun HomeScreen() {
    val dimens = LocalDimens.current
    val selectedTab = remember { mutableStateOf("Pending") }
    val pendingList = listOf(
        Permit("COMPANY/IND/LOTO/PW-1144", "Umesh Sarpate", "Sandesh Jadhav"),
        Permit("COMPANY/IND/LOTO/PW-1145", "Umesh Sarpate", "Sandesh Jadhav"),
        Permit("COMPANY/IND/LOTO/PW-1146", "Umesh Sarpate", "Sandesh Jadhav"),
        Permit("COMPANY/IND/LOTO/PW-1147", "Umesh Sarpate", "Sandesh Jadhav")
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)

        ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ellipse),
                contentDescription = "Header Background",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillWidth
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "LOTO",
                    color = Color(0xFFFFFFFF),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Image(
                    painter = painterResource(id = R.drawable.notificanicon),
                    contentDescription = "Notification Icon",
                    modifier = Modifier
                        .size(18.dp)

                )
            }
        }

        Card(
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFFFFF)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .offset(y = (-50).dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                TextRow(R.drawable.ic_plant, "Plant : ", "PLANT 1")
                TextRow(R.drawable.ic_factory, "Factory : ", "Factory 1")
                TextRow(R.drawable.ic_department, "Department : ", "Department 1")
                TextRow(R.drawable.ic_line, "Line : ", "Line 1")
            }
        }

        Text(
            text = "Work Orders",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(start = 16.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            TabButton("Pending", selectedTab.value == "Pending") { selectedTab.value = "Pending" }
            TabButton("Completed", selectedTab.value == "Completed") { selectedTab.value = "Completed" }
            TabButton("Rejected", selectedTab.value == "Rejected") { selectedTab.value = "Rejected" }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically

        ) {
          Text("Pending (${pendingList.size})", fontWeight = FontWeight.Bold, fontSize = 16.sp )
          Text("See all", color = Color.Gray, fontSize = 14.sp)
        }

        LazyColumn (
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(8.dp)
        ){

            items(pendingList){ permit ->
                PermitCard(
                    permitNo = permit.permitNo,
                    isolater = permit.isolator,
                    holder = permit.holder
                )
            }
        }
    }

}


@Composable
fun TabButton(text: String, isSelected: Boolean, onClick: () -> Unit) {
    val background = if (isSelected) Color(0xFFFFF2CC) else Color.LightGray.copy(alpha = 0.2f)
    val textColor = if (isSelected) Color(0xFFFFA500) else Color.Black
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(background)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(text, color = textColor, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun TextRow(icon: Int, title: String, value: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Image(
            painter = painterResource(id = icon),
            contentDescription = title,
            modifier = Modifier
                .size(20.dp)
                .padding(end = 6.dp)
                .background(Color(0xFF5D5FEF))
        )

        Row {
            Text(title, color = Color(0xFF5D5FEF), fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.width(4.dp))
            Text(value, color = Color(0x30303030))
        }
    }
}

@Composable
fun PermitCard(permitNo : String, isolater: String, holder : String){
    Card (
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFFF)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ){
        Column(modifier = Modifier.padding(12.dp)) {
          Text("Permit No. \n $permitNo", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
          Spacer(modifier = Modifier.height(8.dp))
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
          ) {
              Column {
                  Text("Assigned Isolator", fontSize = 12.sp, color = Color.Gray)
                  Text(isolater, fontWeight = FontWeight.Bold)
              }
              Column {
                  Text("Permit Holder", fontSize = 12.sp, color = Color.Gray)
                  Text(holder, fontWeight = FontWeight.Bold)
              }
          }
         Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5D5FEF)),
                modifier = Modifier.align(Alignment.End),
                shape = RoundedCornerShape(8.dp)
            ) {
               Text("view", color = Color.White)
            }
        }
    }
}
