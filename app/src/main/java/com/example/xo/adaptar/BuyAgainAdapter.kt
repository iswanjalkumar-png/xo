package com.example.xo.adaptar

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.xo.databinding.BuyAgainItemBinding


class BuyAgainAdapter(
    private val buyAgainFoodName: List<String>,
    private val buyAgainItemPrice: List<String>,
    private val buyAgainFoodImage: List<Int>
) : RecyclerView.Adapter<BuyAgainAdapter.BuyAgainViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BuyAgainViewHolder {
        val binding = BuyAgainItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BuyAgainViewHolder(binding)
    }


    override fun onBindViewHolder(holder: BuyAgainViewHolder, position: Int) {
        holder.bind(
            buyAgainFoodName[position],
            buyAgainItemPrice[position],
            buyAgainFoodImage[position]
        )
    }

    override fun getItemCount(): Int = buyAgainFoodName.size


    inner class BuyAgainViewHolder(private val binding: BuyAgainItemBinding) : RecyclerView.ViewHolder(binding.root) {


        fun bind(foodName: String, foodPrice: String, foodImage: Int) {
            binding.apply {
                buyagainfoodname.text = foodName
                buyagainfoodprice.text = foodPrice
                buyagainfoodimage.setImageResource(foodImage)
            }
        }
    }
}
