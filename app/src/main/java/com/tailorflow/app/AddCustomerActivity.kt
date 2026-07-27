package com.tailorflow.app

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.tailorflow.app.databinding.ActivityAddCustomerBinding

/**
 * Add Customer form. The Save button is clickable and gives feedback,
 * but does not persist anything anywhere — no database, no API call.
 */
class AddCustomerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddCustomerBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddCustomerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnBack.setOnClickListener { finish() }

        binding.btnSaveCustomer.setOnClickListener {
            Toast.makeText(this, "Customer saved (demo only)", Toast.LENGTH_SHORT).show()
        }
    }
}
