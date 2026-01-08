package com.example.xo.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.denzcoskun.imageslider.constants.ScaleTypes
import com.denzcoskun.imageslider.interfaces.ItemClickListener
import com.denzcoskun.imageslider.models.SlideModel
import com.example.xo.MenuBottomSheetFragment
import com.example.xo.R
import com.example.xo.adaptar.PopularAdaptar
import com.example.xo.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)

        binding.viewAllMenu.setOnClickListener {
            val bottomSheetDialog = MenuBottomSheetFragment()
            bottomSheetDialog.show(parentFragmentManager, "Test")
        }



        val foodName = listOf("Burger", "Maggie", "Sandwich", "Momo", "Masala Dosa")
        val price = listOf("Rs.99", "Rs.35", "Rs.50", "Rs.40", "Rs.50")
        val popularFoodImage = listOf(
            R.drawable.burgerimage,
            R.drawable.maggieimage,
            R.drawable.sandwich,
            R.drawable.momos,
            R.drawable.dosaimage
        )

        val adapter = PopularAdaptar(foodName, price, popularFoodImage)
        binding.popularrecyclerview.adapter = adapter


        binding.popularrecyclerview.layoutManager = LinearLayoutManager(requireContext())


        binding.popularrecyclerview.isNestedScrollingEnabled = false

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val imageList = ArrayList<SlideModel>()
        imageList.add(SlideModel(R.drawable.pasta))
        imageList.add(SlideModel(R.drawable.tea))
        imageList.add(SlideModel(R.drawable.maggiex))
        imageList.add(SlideModel(R.drawable.idli))

        binding.imageSlider.setImageList(imageList, ScaleTypes.FIT)

        binding.imageSlider.setItemClickListener(object : ItemClickListener {
            override fun doubleClick(position: Int) {
                // TODO: Implement double click
            }

            override fun onItemSelected(position: Int) {
                val item = imageList[position]
                val itemMessage = "Selected: ${item.title}"
                Toast.makeText(requireContext(), itemMessage, Toast.LENGTH_SHORT).show()
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
