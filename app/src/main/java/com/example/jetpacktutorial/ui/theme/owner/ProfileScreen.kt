package com.example.jetpacktutorial.ui.theme.owner

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpacktutorial.R
import com.example.jetpacktutorial.ui.theme.Lexend


private val Purple = Color(0xFF5F5BD5)
private val LightGray = Color(0xFFF3F3F6)
private val ItemIconBg = Color(0xFFF1ECFF)
val DividerColor = Color(0xFFE6E6E6)
private val SubtitleColor = Color(0xFF9E9E9E)

data class ProfileRow(
    val icon: Int,
    val title: String,
    val subtitle: String
)


@Composable
fun ProfileScreen(onBackClick: () -> Unit = {}) {
    val rows = remember {
        listOf(
            ProfileRow(R.drawable.emailicon, "Email", "akshaykhandekar14@gmail.com"),
            ProfileRow(R.drawable.orgicon, "Organisation Name", "TATA MOTORS PUNE"),
            ProfileRow(R.drawable.planticon2, "Plant", "plant1"),
            ProfileRow(R.drawable.factoryicon, "Factory", "Factory 1"),
            ProfileRow(R.drawable.roleicon, "Role", "Isolator, Issuer, Technician, Custodian"),
            ProfileRow(R.drawable.logouticon, "Log out", "Logging out")
        )
    }

    Scaffold(
        containerColor = Color.White,
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 18.dp)
            ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.backicon),
                                contentDescription = "backicon",
                                modifier = Modifier
                                    .size(55.dp)
                                    .clickable {
                                        onBackClick()
                                    }
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Profile",
                                fontFamily = Lexend,
                                color = Purple,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    }


                Spacer(modifier = Modifier.height(20.dp))

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier.size(120.dp),
                        contentAlignment = Alignment.BottomEnd
                    ) {
                        Box(
                            modifier = Modifier
                                .size(100.dp)
                                .align(Alignment.TopCenter)
                                .clip(CircleShape)
                                .background(LightGray)
                        )

                        Image(
                            painter = painterResource(id = R.drawable.editicon),
                            contentDescription = "edit",
                            modifier = Modifier
                                .offset(x = (-6).dp, y = (-6).dp)
                                .size(32.dp)
                                .clip(CircleShape)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Akshay Khandekar",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(0.dp),
                    content = {
                        items(rows) { row ->
                            ProfileListItem(row)
                        }
                        item{
                            Spacer(modifier = Modifier.height(96.dp))
                        }
                    }
                )

            }

        }
    }
}

@Composable
fun ProfileListItem(row: ProfileRow) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(ItemIconBg),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = row.icon),
                    contentDescription = row.title,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = row.title,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = Color.Black,
                   modifier = Modifier.padding(top = 10.dp)
                )
                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = row.subtitle,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    maxLines = 2,
                    color = SubtitleColor,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Divider(color = DividerColor, thickness = 1.dp)

    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    ProfileScreen(onBackClick = {})
}

