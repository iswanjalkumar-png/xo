package com.example.xo.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.xo.R
import com.example.xo.adaptar.BuyAgainAdapter
import com.example.xo.databinding.FragmentHistoryBinding

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private lateinit var buyAgainAdapter: BuyAgainAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {

        val buyAgainFoodName = listOf("Burger", "Sandwich", "Pizza", "Momo")
        val buyAgainItemPrice = listOf("Rs.99", "Rs. 50", "Rs. 150", "Rs. 35")
        val buyAgainFoodImage = listOf(R.drawable.burgerimage, R.drawable.sandwich, R.drawable.pizzax, R.drawable.momos)


        buyAgainAdapter = BuyAgainAdapter(buyAgainFoodName, buyAgainItemPrice, buyAgainFoodImage)


        binding.previouslyBuyRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.previouslyBuyRecyclerView.adapter = buyAgainAdapter
    }

    override fun onDestroyView() {
        super.onDestroyView()

        _binding = null
    }
}
