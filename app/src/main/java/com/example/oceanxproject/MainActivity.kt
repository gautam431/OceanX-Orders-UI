package com.example.oceanxproject

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myorders.model.OrderModel
import android.graphics.Color
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var adapter: OrdersAdapter
    lateinit var list: ArrayList<OrderModel>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tabAllOrders = findViewById<TextView>(R.id.tabAllOrders)
        val tabCompleted = findViewById<TextView>(R.id.tabCompleted)
        val tabCancelled = findViewById<TextView>(R.id.tabCancelled)

        tabAllOrders.setOnClickListener {

            tabAllOrders.setBackgroundResource(R.drawable.bg_yellow)

            tabCompleted.setBackgroundColor(Color.TRANSPARENT)

            tabCancelled.setBackgroundColor(Color.TRANSPARENT)
        }

        tabCompleted.setOnClickListener {

            tabCompleted.setBackgroundResource(R.drawable.bg_yellow)

            tabAllOrders.setBackgroundColor(Color.TRANSPARENT)

            tabCancelled.setBackgroundColor(Color.TRANSPARENT)
        }

        tabCancelled.setOnClickListener {

            tabCancelled.setBackgroundResource(R.drawable.bg_yellow)

            tabAllOrders.setBackgroundColor(Color.TRANSPARENT)

            tabCompleted.setBackgroundColor(Color.TRANSPARENT)
        }

        recyclerView = findViewById(R.id.recyclerView)

        list = ArrayList()

        list.add(
            OrderModel(
                "Four Wheeler",
                "05 Feb",
                "#ORD12345",
                "741, Gumanwara",
                "Jhansi",
                "₹229",
                "Cancelled"
            )
        )

        list.add(
            OrderModel(
                "Four Wheeler",
                "05 Feb",
                "#ORD12346",
                "741, Gumanwara",
                "Jhansi",
                "₹229",
                "Cancelled"
            )
        )

        adapter = OrdersAdapter(list)

        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.adapter = adapter
    }
}