package com.tailorflow.app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.tailorflow.app.databinding.ActivityCustomersBinding

/**
 * Customers menu screen. Everything here is click-navigable, but nothing does
 * real work yet — no data, no API calls, no persistence.
 */
class CustomersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCustomersBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCustomersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rowCustomerList.setOnClickListener {
            Toast.makeText(this, "Customer List coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.rowAddCustomer.setOnClickListener {
            startActivity(Intent(this, AddCustomerActivity::class.java))
        }

        binding.navDashboard.setOnClickListener {
            startActivity(Intent(this, DashboardActivity::class.java))
        }

        binding.navOrders.setOnClickListener {
            Toast.makeText(this, "Orders coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.navReports.setOnClickListener {
            Toast.makeText(this, "Reports coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.navMore.setOnClickListener {
            Toast.makeText(this, "More coming soon", Toast.LENGTH_SHORT).show()
        }
    }
}
