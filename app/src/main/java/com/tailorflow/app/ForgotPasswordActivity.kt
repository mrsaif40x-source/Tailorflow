package com.tailorflow.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.tailorflow.app.databinding.ActivityForgotPasswordBinding

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var binding: ActivityForgotPasswordBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForgotPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSendViaEmail.setOnClickListener {
            val contact = binding.editEmailOrPhone.text.toString().trim()
            if (contact.isEmpty()) {
                binding.editEmailOrPhone.error = "Email or phone number is required"
            } else {
                startActivity(Intent(this, VerifyOtpActivity::class.java))
            }
        }

        binding.textBackToLogin.setOnClickListener { finish() }
    }
}
