package com.example.xo

import android.R
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.xo.databinding.ActivityChooseLocationBinding

class ChooseLocationActivity : AppCompatActivity() {
    private val binding: ActivityChooseLocationBinding by lazy {
        ActivityChooseLocationBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        val locationList = arrayOf("Jasper Hostel" , "Amber Hostel" , "Aquamarine Hostel" , "Topaz Hostel"
        , "Sapphire Hostel" , "Opal Hostel" , "Diamond Hostel" , "Emerald Hostel" , "Ruby Hostel" , "Rosaline Hostel"
        ,"International Hostel")
        val adapter = ArrayAdapter(this, R.layout.simple_list_item_1, locationList)
        val autoCompleteTextView: AutoCompleteTextView = binding.listoflocation
        autoCompleteTextView.setAdapter(adapter)


    }
}