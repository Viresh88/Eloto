package com.example.jetpacktutorial.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.jetpacktutorial.ui.theme.Screen
import com.example.jetpacktutorial.ui.theme.FakeWorkOrderRepository
import com.example.jetpacktutorial.ui.theme.HomeScreen
import com.example.jetpacktutorial.ui.theme.login.LoginScreen
import com.example.jetpacktutorial.ui.theme.PreferenceSelectionScreen
import com.example.jetpacktutorial.ui.theme.owner.MainScreen
import com.example.jetpacktutorial.ui.theme.owner.PendingScreen
import com.example.jetpacktutorial.ui.theme.owner.PermissionScreen
import com.example.jetpacktutorial.ui.theme.owner.ProfileScreen
import com.example.jetpacktutorial.ui.theme.owner.WorkOrderScreen
import com.example.jetpacktutorial.ui.theme.PendingViewModel
import com.example.jetpacktutorial.ui.theme.WorkOrderDetailsViewModel
import com.example.jetpacktutorial.ui.theme.WorkOrderDetailsViewModelFactory
import com.example.jetpacktutorial.ui.theme.owner.QrScanScreen
import com.example.jetpacktutorial.ui.theme.owner.ResultScreen
import java.net.URLDecoder

@Composable
fun AppNavGraph(navController: NavHostController) {
    val repo = FakeWorkOrderRepository

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.HomeOwner.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.SelectZone.route) {
            PreferenceSelectionScreen(
                onSelectionComplete = { navController.navigate(Screen.Home.route) }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen()
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.HomeOwner.route) {
            MainScreen(navController)
        }

        composable(Screen.QrScreen.route) {
            QrScanScreen(navController, onBackClick = {navController.popBackStack()})
        }

        composable(Screen.Permissionscren.route) {
            PermissionScreen { scannedLink ->
                navController.navigate(Screen.ResultScreen.createRoute(Uri.encode(scannedLink)))
            }
        }

        composable(
            route = Screen.ResultScreen.route,
            arguments = listOf(navArgument("jsonData") { type = NavType.StringType })
        ) { backStackEntry ->
            val scannedLink = backStackEntry.arguments?.getString("jsonData")?.let {
                URLDecoder.decode(it, "UTF-8")
            } ?: ""

            ResultScreen(scannedLink = scannedLink)   // ✅ pass scannedLink here
        }


        composable(Screen.Pending.route) {
            val viewModel: PendingViewModel = viewModel()
            PendingScreen(
                workOrders = viewModel.workOrders,
                onBackClick = { navController.popBackStack() }
            )
        }

//        composable(Screen.WorkOrderDetails.route) {
//            WorkOrderScreen(
//                onBackClick = { navController.popBackStack() }
//            )
//        }

        composable(
            route = Screen.WorkOrderDetails.route,
            arguments = listOf(navArgument("lotoNo") { type = NavType.StringType })
        ) { backStackEntry ->
            val orderId = backStackEntry.arguments?.getString("lotoNo") ?: ""
            val vm: WorkOrderDetailsViewModel = viewModel(
                factory = WorkOrderDetailsViewModelFactory(orderId, repo)
            )
            WorkOrderScreen(
                orderId = orderId,
                viewModel = vm,
                onBackClick = { navController.popBackStack() }
            )
        }



    }

}