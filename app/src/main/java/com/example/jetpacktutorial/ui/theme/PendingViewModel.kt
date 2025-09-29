package com.example.jetpacktutorial.ui.theme

import androidx.lifecycle.ViewModel


class PendingViewModel : ViewModel() {
    val workOrders = listOf(
        WorkOrder("COMPANY/IND/LOTO/PW-1144", "Umesh Sarpate", "12356", "15-08-2025", "--"),
        WorkOrder("COMPANY/IND/LOTO/PW-2498", "Sandesh Patil", "234789", "15-08-2025", "--"),
        WorkOrder("COMPANY/IND/LOTO/PW-3142", "Rahul More", "654321", "15-08-2025", "--"),
        WorkOrder("COMPANY/IND/LOTO/PW-4512", "Akshay Jadhav", "987654", "16-08-2025", "--")
    )
}