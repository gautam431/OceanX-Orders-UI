package com.example.myorders.model

data class OrderModel(

    val vehicleType: String,
    val date: String,
    val orderId: String,
    val pickup: String,
    val drop: String,
    val amount: String,
    val status: String

)