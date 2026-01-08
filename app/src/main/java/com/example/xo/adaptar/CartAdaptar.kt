package com.example.xo.adaptar

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.xo.databinding.CartItemBinding

class CartAdaptar(
    private val cartItems: MutableList<String>,
    private val cartItemPrices: MutableList<String>,
    private val cartImages: MutableList<Int>,
    private var cartQuantities: MutableList<Int>
) : RecyclerView.Adapter<CartAdaptar.CartViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = CartItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(position)
    }

    override fun getItemCount(): Int = cartItems.size

    inner class CartViewHolder(private val binding: CartItemBinding) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.deleteButton.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    cartItems.removeAt(position)
                    cartItemPrices.removeAt(position)
                    cartImages.removeAt(position)
                    cartQuantities.removeAt(position)
                    notifyItemRemoved(position)
                    notifyItemRangeChanged(position, cartItems.size)
                }
            }
        }

        fun bind(position: Int) {
            binding.apply {
                cartFoodName.text = cartItems[position]
                cartItemPrice.text = cartItemPrices[position]
                cartImage.setImageResource(cartImages[position])
                cartItemQuantity.text = cartQuantities[position].toString()

                plusButton.setOnClickListener {
                    if (cartQuantities[position] < 10) {
                        cartQuantities[position]++
                        cartItemQuantity.text = cartQuantities[position].toString()
                    }
                }

                minusButton.setOnClickListener {
                    if (cartQuantities[position] > 1) {
                        cartQuantities[position]--
                        cartItemQuantity.text = cartQuantities[position].toString()
                    }
                }
            }
        }
    }
}
