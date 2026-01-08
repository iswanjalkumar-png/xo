package com.example.xo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.xo.adaptar.MenuAdapter
import com.example.xo.databinding.FragmentMenuBottomSheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class MenuBottomSheetFragment : BottomSheetDialogFragment() {
    private lateinit var binding: FragmentMenuBottomSheetBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMenuBottomSheetBinding.inflate(inflater, container, false)

        binding.buttonback.setOnClickListener {
            dismiss()
        }

        val menuFoodName = listOf("Burger", "Maggie", "Sandwich", "Momo", "Masala Dosa", "Burger", "Maggie", "Sandwich", "Momo", "Masala Dosa")
        val menuItemPrices = listOf("Rs.99", "Rs.35", "Rs.50", "Rs.40", "Rs.80", "Rs.99", "Rs.35", "Rs.50", "Rs.40", "Rs.80")
        val menuImages = listOf(
            R.drawable.burgerimage,
            R.drawable.maggieimage,
            R.drawable.sandwich,
            R.drawable.momos,
            R.drawable.dosaimage,
            R.drawable.burgerimage,
            R.drawable.maggieimage,
            R.drawable.sandwich,
            R.drawable.momos,
            R.drawable.dosaimage
        )
        val adapter = MenuAdapter(
            menuFoodName,
            menuItemPrices,
            menuImages
        )
        binding.menuRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.menuRecyclerView.adapter = adapter
        return binding.root
    }
}