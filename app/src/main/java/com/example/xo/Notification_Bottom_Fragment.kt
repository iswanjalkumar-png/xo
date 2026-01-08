package com.example.xo

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.xo.adaptar.NotificationAdaptar
import com.example.xo.databinding.FragmentNotificationBottomBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment


class Notification_Bottom_Fragment : BottomSheetDialogFragment() {
    private lateinit var binding: FragmentNotificationBottomBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentNotificationBottomBinding.inflate(inflater, container, false)
        val notification = listOf("Your order has been Cancelled Successfully" , "Your order has been Placed Successfully" , "Your order has been taken by the Driver")
        val notificationImage = listOf(R.drawable.disappointed_face_svgrepo_com, R.drawable.emoji_svgrepo_com, R.drawable.delivery_scooter_svgrepo_com)
        val adaptar = NotificationAdaptar(
            ArrayList(notification),
            ArrayList(notificationImage)
        )
        binding.notificationrecyclerview.layoutManager = LinearLayoutManager(requireContext())
        binding.notificationrecyclerview.adapter = adaptar
        return binding.root


    }

    companion object {

    }
}