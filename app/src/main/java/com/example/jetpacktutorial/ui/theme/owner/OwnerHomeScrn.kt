package com.example.jetpacktutorial.ui.theme.owner

import android.annotation.SuppressLint
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.jetpacktutorial.R
import com.example.jetpacktutorial.ui.theme.WorkOrder
import com.example.jetpacktutorial.ui.theme.Lexend
import com.example.jetpacktutorial.ui.theme.Screen
import com.example.jetpacktutorial.ui.theme.OwnerViewModel


private val Purple500 = Color(0xFF6E57D8)
private val LightPurple = Color(0xFF9B7DE6)
private val CardBorder = Color(0xFFE0E0E0)
private val CardBackground = Color.White


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun OwnerHomeScreen(
    navController: NavController,
    viewModel: OwnerViewModel = viewModel()
) {
    val workOrders by viewModel.workOrders.collectAsState()
    val selectedTab by viewModel.selectedTab.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.navigationBars.asPaddingValues())
            .background(Color.White)
//                .padding(innerPadding),
//            verticalArrangement = Arrangement.Top
    ) {
        // Header
        OwnerHomeHeader()

        // Work Orders

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 10.dp)
        ) {
            Text(
                text = "Work Orders",
                fontFamily = Lexend,
                fontSize = 16.sp,
                color = Color.Black,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 0.dp)
            )

            // Chips
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    TabChip(
                        label = "Pending",
                        isSelected = selectedTab == "Pending",
                        icon = R.drawable.pendngicon,
                        selectedColor = Color(0xFFFFEEC3),
                        onClick = { viewModel.setSelectedTab("Pending" ) }
                    )
                }

                item {
                    TabChip(
                        label = "Completed",
                        isSelected = selectedTab == "Completed",
                        icon = R.drawable.compltedicon,
                        selectedColor = Color(0xFFCCFFCC),
                        onClick = { viewModel.setSelectedTab("Completed") }
                    )
                }
                item {
                    TabChip(
                        label = "Rejected",
                        isSelected = selectedTab == "Rejected",
                        icon = R.drawable.rejetedicon,
                        selectedColor = Color(0xFFFFCCCC),
                        onClick = { viewModel.setSelectedTab("Rejected" ) }
                    )
                }
            }

            // Section title
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "Pending",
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
                    ) {
                        Text(
                            text = workOrders.size.toString(),
                            fontFamily = Lexend,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = Color.White
                        )
                    }
                }
                Text(
                    "See all",
                    fontFamily = Lexend,
                    fontSize = 12.sp,
                    color = Color(0xFF8E8C96),
                    modifier = Modifier.clickable {
                            navController.navigate("pending")
                    }
                )
            }

            // Cards
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(bottom = 25.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(workOrders) { order ->
                    WorkOrderCard(
                        order,
                        modifier = Modifier.padding(horizontal = 16.dp),
                        onViewClick = {
                            navController.navigate(Screen.WorkOrderDetails.createRoute((order.lotoNo)))
                        }
                    )
                }
            }

        }
    }

}

@Composable
fun CustomBottomNavigation(
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.bottomnavimg),
            contentDescription = "bottom nav",
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 60.dp, bottom = 8.dp)
                .clickable {
                    onTabSelected("Home")
                }
        ) {
            val homeColor by animateColorAsState(
                targetValue = if (selectedTab == "Home") Color(0xFF5F5BD5) else Color.Gray
            )
            val homeScale by animateFloatAsState(
                targetValue = if (selectedTab == "Home") 1.2f else 1f,
                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow)
            )

            Icon(
                painter = painterResource(id = R.drawable.homeicon2),
                contentDescription = "Home",
                tint = homeColor,
                modifier = Modifier
                    .size(24.dp)
                    .graphicsLayer(scaleX = homeScale, scaleY = homeScale)
            )
            Text(
                "Home",
                color = homeColor,
                fontSize = 12.sp
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .align(Alignment.BottomEnd) // ✅ explicit BoxScope
                .padding(end = 60.dp, bottom = 8.dp)
                .clickable {
                    onTabSelected("Profile")
                }
        ) {
            val profileColor by animateColorAsState(
                targetValue = if (selectedTab == "Profile") Color(0xFF5F5BD5) else Color.Gray
            )
            val profileScale by animateFloatAsState(
                targetValue = if (selectedTab == "Profile") 1.2f else 1f,
                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow)
            )

            Icon(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = "Profile",
                tint = if (selectedTab == "Profile") Color(0xFF5F5BD5) else Color.Gray,
                modifier = Modifier.size(24.dp)
            )
            Text(
                "Profile",
                color = profileColor,
                fontSize = 12.sp
            )
        }


        Icon(
            painter = painterResource(id = R.drawable.addicon),
            contentDescription = "Add",
            tint = Color.White,
            modifier = Modifier
                .size(28.dp)
                .align(Alignment.Center)
                .offset(y = (-12).dp)
                .clickable { onTabSelected("create") }
        )
    }
}


@Composable
fun WorkOrderCard(
    order: WorkOrder,
    modifier: Modifier = Modifier,
    onViewClick: (WorkOrder) -> Unit = {}
) {
    // overall container so we can overlay mask + pill
    Box(modifier = modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(elevation = 8.dp, shape = RoundedCornerShape(16.dp), clip = false)
                .background(CardBackground, shape = RoundedCornerShape(16.dp))
                .border(width = 1.dp, color = CardBorder, shape = RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(text = "LOTO No. :", color = Color.Gray, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = order.lotoNo, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(12.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp)
                    ) {
                        Text(text = "Person In-charge:", color = Color.Gray, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = order.personInCharge, fontSize = 14.sp)
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 8.dp)
                    ) {
                        Text(text = "Equipment No. :", color = Color.Gray, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = order.equipmentNo, fontSize = 14.sp)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp)
                    ) {
                        Text(text = "Create Date :", color = Color.Gray, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = order.createDate)
                    }

                    Column (
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 8.dp)
                    ){
                        Text(text = "Status :", color = Color.Gray, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = order.status.ifBlank { "--" },
                            fontSize = 14.sp,
                            color = Color(0xFF5E6DF0)
                        )
                    }
                }
            }
        }
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                // move mask slightly inside card (tweak values if you want deeper/shallower notch)
                .offset(x = (-12).dp, y = 12.dp)
                .size(width = 72.dp, height = 44.dp)
                .zIndex(1f)

        )
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = (-12).dp, y = 12.dp)
        ) {
            Button(
                onClick = {onViewClick(order)},
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF5F5BD5),
                ),
                contentPadding =  PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                modifier = Modifier
                    .height(32.dp)
                    .defaultMinSize(minWidth = 0.dp)
            ) {
                Text(
                    text = "View",
                    fontSize = 12.sp,
                    fontFamily = Lexend,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                   imageVector = Icons.Default.ArrowForward,
                    contentDescription = "null",
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}


@Composable
fun TabChip(
    label: String,
    isSelected: Boolean,
    icon: Int,
    selectedColor: Color,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50.dp))
            .background(if (isSelected) selectedColor else Color.White)
            .border(
                width = 1.dp,
                color = if (isSelected) selectedColor else Color.Gray.copy(alpha = 0.4f),
                shape = RoundedCornerShape(50.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 10.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(if (isSelected) selectedColor else Color.Transparent)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = icon),
                contentDescription = null,
//            tint = if (isSelected) Color.Black else Color.Gray,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                fontFamily = Lexend,
                fontSize = 14.sp,
                color = if (isSelected) Color.Black else Color.Gray,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            )
        }
    }

}

@Composable
fun OwnerHomeHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(270.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.ownerbg),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Welcome",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontFamily = Lexend,
                    fontWeight = FontWeight.Bold
                )

                Icon(
                    painter = painterResource(id = R.drawable.notificanicon),
                    contentDescription = "Notifications",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }


            Text(
                text = "Owner Name",
                color = Color.White,
                modifier = Modifier.padding(),
                fontSize = 12.sp,
                fontFamily = Lexend
            )
            Spacer(modifier = Modifier.height(18.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                SelectionRow(
                    icon = R.drawable.depicon,
                    labelLeft = "Department :",
                    labelRight = "DEPARTMENT 1"
                )
                SelectionRow(
                    icon = R.drawable.lineicon,
                    labelLeft = "Line : ",
                    labelRight = "LINE 1"
                )
            }
        }
    }
}

@Composable
fun SelectionRow(icon: Int, labelLeft: String, labelRight: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFFFFFFF).copy(alpha = 0.25f))
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Left section → box + labels
        Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = icon),
                    contentDescription = null,
                    modifier = Modifier
                        .size(18.dp)
                        .clip(RoundedCornerShape(4.dp))

                )
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = labelLeft, fontFamily = Lexend, color = Color.White.copy(alpha = 0.9f))
            Spacer(Modifier.width(6.dp))
            Text(text = labelRight, color = Color.White)
        }

        // Right section → dropdown arrow
        Icon(
            painter = painterResource(id = R.drawable.dropicon),
            contentDescription = null,
            modifier = Modifier.size(15.dp),
            tint = Color.White
        )
    }
}


