package com.example.jetpacktutorial.ui.theme

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class OwnerViewModel : ViewModel() {
    private val _workOrders = MutableStateFlow(
        listOf(
            WorkOrder("LOTO-001","John Doe","EQ-100","2025-09-01", ""),
            WorkOrder("LOTO-002","Jane Smith","EQ-101","2025-09-05", ""),
            WorkOrder("LOTO-003","Alice","EQ-102","2025-09-10", "")
        )
    )
    val workOrders : StateFlow<List<WorkOrder>> = _workOrders

    private val _selectedTab = MutableStateFlow("Pending")
    val selectedTab : StateFlow<String> = _selectedTab

    fun setSelectedTab(tab: String) {
        _selectedTab.value = tab
    }

}