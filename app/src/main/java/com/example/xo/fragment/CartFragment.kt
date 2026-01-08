package com.example.xo.fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.xo.CongratsBottomSheet
import com.example.xo.PayOutActivity
import com.example.xo.R
import com.example.xo.adaptar.CartAdaptar
import com.example.xo.databinding.FragmentCartBinding

class CartFragment : Fragment() {
    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)

        val cartFoodNames = mutableListOf("Burger", "Sandwich", "Pizza", "Momo")
        val cartItemPrices = mutableListOf("Rs.99", "Rs. 50", "Rs. 150", "Rs. 35")
        val cartImages = mutableListOf(R.drawable.burgerimage, R.drawable.sandwich, R.drawable.pizzax, R.drawable.momos)
        val cartQuantities = mutableListOf(1, 1, 1, 1)

        val adapter = CartAdaptar(cartFoodNames, cartItemPrices, cartImages, cartQuantities)

        binding.cartRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.cartRecyclerView.adapter = adapter

        binding.proceedButton.setOnClickListener {
            val intent = Intent(requireContext(), PayOutActivity::class.java)
            startActivity(intent)
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
