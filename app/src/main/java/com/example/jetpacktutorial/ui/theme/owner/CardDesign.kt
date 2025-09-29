package com.example.jetpacktutorial.ui.theme.owner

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview
@Composable
fun NotchedCard(
//    title: String,
//    subtitle: String,
//    details: String,
//    onViewClicked: () -> Unit = {}
){
  Box(
      modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 12.dp)
  ){
      // The main card
      Card(
          modifier = Modifier
              .fillMaxWidth()
              .height(140.dp)
              .shadow(elevation = 12.dp, shape = RoundedCornerShape(16.dp)),
          shape = RoundedCornerShape(16.dp),
          // Material3 Card uses containerColor attribute in Material3 theme, using default background
      ){
          Column(modifier = Modifier
              .fillMaxSize()
              .padding(16.dp),
              verticalArrangement = Arrangement.SpaceBetween
          ){
              Column {
                  Text(text = "Hello", fontSize = 16.sp, color = Color.Black)
                  Spacer(modifier = Modifier.height(6.dp))
                  Text(text = "Subtext", fontSize = 13.sp, color = Color.Gray)
              }

              Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.Start,
                  verticalAlignment = Alignment.CenterVertically
              ){
                  Text(text = "Details", fontSize = 12.sp, color = Color.DarkGray)
              }
          }
      }
      Surface (
          modifier = Modifier
              .align(Alignment.TopEnd)
              // small negative offset to make it overlap the card border (adjust to taste)
              .offset(x = (-12).dp, y = 12.dp)
              .shadow(elevation = 6.dp, shape = RoundedCornerShape(20.dp))
              .clickable { },
          shape = RoundedCornerShape(20.dp),
          color = Color(0xFF6B46FF) // purple; change if you want another purple
      ){
          Text(
              text = "View",
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
              color = Color.White,
              fontSize = 13.sp
          )
      }
  }
}