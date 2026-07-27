package com.tailorflow.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.tailorflow.app.databinding.ActivityDashboardBinding

/**
 * Home / Dashboard screen.
 * Static content only — all numbers (orders, customers, amounts) are placeholder
 * values baked directly into the layout XML, no data loading or business logic.
 * The single exception is the bottom-nav "Customers" tab, which just navigates
 * to CustomersActivity (plain screen change, not business logic).
 */
class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.navCustomers.setOnClickListener {
            startActivity(Intent(this, CustomersActivity::class.java))
        }
    }
}
