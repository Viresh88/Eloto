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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpacktutorial.R
import com.example.jetpacktutorial.ui.theme.WorkOrder
import com.example.jetpacktutorial.ui.theme.Lexend
import com.example.jetpacktutorial.ui.theme.WorkOrderDetailsViewModel


@Composable
fun WorkOrderScreen(
    orderId: String,
    viewModel: WorkOrderDetailsViewModel,
    onBackClick: () -> Unit
) {
    val orderState = viewModel.order.collectAsState() // Flow -> State
    val order = orderState.value

//    if (order == null) {
//        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
//            Text("Order not found")
//        }
//        return
//    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(10.dp),
        horizontalAlignment = Alignment.Start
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
                        .clickable {
                            onBackClick()
                        }
                )
                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Work Order Details",
                    fontFamily = Lexend,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color(0xFF5F5BD5),
                    modifier = Modifier.align(Alignment.Center)
                )
            }

        }
        Spacer(modifier = Modifier.height(12.dp))


        if (order != null) {
            RoutineMaintenanceCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 5.dp, end = 5.dp, top = 10.dp),
                order = order
            )
        }

        if (order != null) {
            WorkOrderDetailsCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                order = order
            )
        }
    }
}

@Composable
fun RoutineMaintenanceCard(modifier: Modifier = Modifier, order: WorkOrder) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFFF)
        )
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Routine Maintenance",
                fontSize = 12.sp,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                maxLines = 1
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.calendricon),
                    contentDescription = "calendar",
                    modifier = Modifier.size(18.dp),
                    tint = Color(0xFF6B6B6B)
                )

                Text(
                    text = order.createDate,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF6B6B6B)
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.locatnicon),
                    contentDescription = "location",
                    modifier = Modifier.size(18.dp),
                    tint = Color(0xFF6B6B6B)
                )
                Text(
                    text = "D5 Head Line",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF6B6B6B)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.workordericon),
                    contentDescription = "work order",
                    modifier = Modifier.size(18.dp),
                    tint = Color(0xFF5B3AE6)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = order.lotoNo,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                    color = Color(0xFF5B3AE6),
                    modifier = Modifier.clickable {

                    }
                )
            }
        }
    }
}

@Composable
fun WorkOrderDetailsCard(modifier: Modifier = Modifier, order: WorkOrder) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFFF)
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Work Order Details",
                    fontFamily = Lexend,
                    fontSize = 12.sp,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                )
                Spacer(modifier = Modifier.weight(1f))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFEAF0FF))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "Non-Electrical Point",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 12.sp),
                        color = Color(0xFF3B57E6)
                    )
                }
            }

            Divider(
                color = Color.LightGray,
                thickness = 1.dp,
                modifier = Modifier.padding(vertical = 8.dp)
            )

        }
        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            KeyValueRow(label = "Factory", value = order.personInCharge)
            KeyValueRow(label = "Department", value = "Maintenance")
            KeyValueRow(label = "Line", value = "L05")
            KeyValueRow(label = "Equipment No.", value = order.equipmentNo)
            KeyValueRow(label = "Equipment Name", value = order.equipmentNo)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = "Status",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF6B6B6B)
                )
                Spacer(modifier = Modifier.weight(1f))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFFDFF7E3))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ){
                    Text(
                        text = "In Progress",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = Color(0xFF21A131)
                    )
                }
            }
            Text(
                text = "Description :",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF6B6B6B),
                modifier = Modifier.padding(top = 6.dp, start = 16.dp, end = 16.dp)
            )

            Text(
                text = "Perform Routine Cleaning And Lubrication of the HD-206 Conveyor of the HD-206 Belt.",
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 12.sp,
                maxLines = 2,
                fontFamily = Lexend,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp)
            )
        }
    }
}

@Composable
fun KeyValueRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFF6B6B6B)
        )
        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = value,
            fontFamily = Lexend,
            fontSize = 10.sp,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
        )

    }

}





