package com.example.xo

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.xo.databinding.ActivityPayOutBinding

class PayOutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPayOutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPayOutBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.placemyorder.setOnClickListener {
            val bottomSheetDialog = CongratsBottomSheet()

            bottomSheetDialog.show(supportFragmentManager, "CongratsBottomSheet")
        }

        binding.backArrow.setOnClickListener {
            finish()
        }
    }
}
