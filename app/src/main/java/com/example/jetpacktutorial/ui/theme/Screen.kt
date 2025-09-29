package com.example.jetpacktutorial.ui.theme

import com.example.jetpacktutorial.ui.theme.owner.ApiResponse

sealed class Screen(val route:String) {
    object Login : Screen("login")
    object SelectZone : Screen("selectZoneAndSite")
    object Home : Screen("home")
    object HomeOwner : Screen("homeOwner")
    object Pending : Screen("pending")
    object Profile : Screen("profile")
//    object WorkOrderDetails : Screen("workOrderDetails")
    object QrScreen : Screen("qrscreen")
    object Permissionscren : Screen("permission")

    object WorkOrderDetails : Screen("workOrderDetails/{lotoNo}"){
        fun createRoute(lotoNo: String) = "workOrderDetails/$lotoNo"
    }

    object ResultScreen : Screen("resultScreen/{jsonData}") {
        fun createRoute(jsonData: String) = "resultScreen/$jsonData"
    }

}

fun String.encodeToUrl(): String = java.net.URLEncoder.encode(this, "UTF-8")