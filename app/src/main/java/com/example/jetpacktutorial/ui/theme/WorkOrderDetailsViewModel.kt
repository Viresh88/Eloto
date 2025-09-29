package com.example.jetpacktutorial.ui.theme

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class WorkOrderDetailsViewModel(
    orderId: String,
    private val repo: WorkOrderRepository
) : ViewModel() {
    private val _order = MutableStateFlow<WorkOrder?>(null)
    val order: StateFlow<WorkOrder?> = _order

    init {
        _order.value = repo.getById(orderId)
    }
}

class WorkOrderDetailsViewModelFactory(
    private val orderId: String,
    private val repo: WorkOrderRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WorkOrderDetailsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return WorkOrderDetailsViewModel(orderId, repo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}