package com.example.oceanxproject

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.oceanxproject.R
import com.example.myorders.model.OrderModel

class OrdersAdapter(
    private val list: ArrayList<OrderModel>
) : RecyclerView.Adapter<OrdersAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        val vehicleType =
            holder.itemView.findViewById<TextView>(R.id.txtVehicleType)

        val dateOrder =
            holder.itemView.findViewById<TextView>(R.id.txtDateOrder)

        val pickup =
            holder.itemView.findViewById<TextView>(R.id.txtPickup)

        val drop =
            holder.itemView.findViewById<TextView>(R.id.txtDrop)

        val amount =
            holder.itemView.findViewById<TextView>(R.id.txtAmount)


        vehicleType.text = item.vehicleType

        dateOrder.text =
            "${item.date} | Order ID: ${item.orderId}"

        pickup.text = item.pickup

        drop.text = item.drop

        amount.text = item.amount
    }

    override fun getItemCount(): Int {
        return list.size
    }
}