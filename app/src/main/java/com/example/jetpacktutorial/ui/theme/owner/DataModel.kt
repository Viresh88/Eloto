package com.example.jetpacktutorial.ui.theme.owner

data class ApiResponse(
    val status: Int,
    val message: String,
    val result: ResultData
)

data class ResultData(
    val imageURL: String,
    val testList: List<TestItem>
)

data class TestItem(
    val id: String,
    val energy_source: String?,
    val location: String?
)
