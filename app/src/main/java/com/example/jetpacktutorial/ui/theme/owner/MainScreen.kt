package com.example.jetpacktutorial.ui.theme.owner

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf("Home") }
    Scaffold(
        bottomBar = {
            if (selectedTab != "create") {
                CustomBottomNavigation(selectedTab = selectedTab,
                    onTabSelected = { tab -> selectedTab = tab }
                )
            }
        },
        modifier = Modifier.padding(WindowInsets.navigationBars.asPaddingValues())
    )
    {
        Box (
            modifier = Modifier.fillMaxSize()
        ){
            AnimatedContent(
                targetState = selectedTab,
                transitionSpec = {
                   slideInHorizontally(
                       animationSpec = tween(300),
                       initialOffsetX = { fullWidth -> if (targetState == "Home") -fullWidth else fullWidth }
                   ) togetherWith
                    slideOutHorizontally(
                        animationSpec = tween(300),
                        targetOffsetX = { fullWidth -> if (targetState == "Home") fullWidth else -fullWidth }
                    )
                },
                modifier = Modifier.fillMaxSize()
            ) { targetTab ->
                when (targetTab) {
                    "Home" -> OwnerHomeScreen(navController)
                    "Profile" -> ProfileScreen(
                        onBackClick = { selectedTab = "Home"}
                    )
                    "create" ->  QrScanScreen(navController,onBackClick = {selectedTab = "Home"})
                }
            }

        }
    }
}