package com.example.jetpacktutorial.ui.theme

interface WorkOrderRepository {
    fun getAll(): List<WorkOrder>
    fun getById(id: String): WorkOrder?
}

object FakeWorkOrderRepository : WorkOrderRepository {
    private val list = listOf(
        WorkOrder("LOTO-001","John Doe","EQ-100","2025-09-01", ""),
        WorkOrder("LOTO-002","Jane Smith","EQ-101","2025-09-05", ""),
        WorkOrder("LOTO-003","Alice","EQ-102","2025-09-10", "")
    )
    override fun getAll(): List<WorkOrder> = list
    override fun getById(id: String): WorkOrder? = list.find { it.lotoNo == id }
}