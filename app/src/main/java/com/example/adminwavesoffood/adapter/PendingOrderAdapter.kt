package com.example.adminwavesoffood.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.adminwavesoffood.databinding.PendingOrdersItemBinding

class PendingOrderAdapter(private val customerName : ArrayList<String>, private val quantity : ArrayList<String>, private val foodImages : ArrayList<Int>,private val context : Context) : RecyclerView.Adapter<PendingOrderAdapter.PendingOrderViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PendingOrderViewHolder {
        val binding = PendingOrdersItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return PendingOrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PendingOrderViewHolder, positon: Int) {
        holder.bind(positon)
    }

    override fun getItemCount(): Int = customerName.size

    inner class PendingOrderViewHolder(private val binding : PendingOrdersItemBinding) : RecyclerView.ViewHolder(binding.root) {
        private var isAccepted = false
        fun bind(positon: Int) {
            binding.apply {
                customerNames.text=customerName[positon]
                pendingOrderQuantity.text=quantity[positon]
                orderFoodImage.setImageResource(foodImages[positon])

                orderAcceptButton.apply {
                    if(!isAccepted){
                        text = "Accept"
                    } else {
                        text = "Dispatch"
                    }
                    setOnClickListener {
                        if (!isAccepted){
                            text = "Dispatch"
                            isAccepted = true
                            showToast("Ordered is Accepted")
                        } else{
                            customerName.removeAt(adapterPosition)
                            notifyItemRemoved(adapterPosition)
                            showToast("Order is Dispatched")
                        }
                    }
                }
            }
        }

        private fun showToast(message : String){
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }
}