package com.tailorflow.app

import android.os.Bundle
import android.os.CountDownTimer
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.tailorflow.app.databinding.ActivityVerifyOtpBinding

class VerifyOtpActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVerifyOtpBinding
    private var countDownTimer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVerifyOtpBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val otpFields = listOf(binding.editOtp1, binding.editOtp2, binding.editOtp3, binding.editOtp4)
        setupOtpAutoAdvance(otpFields)
        startResendCountdown()

        binding.textResend.setOnClickListener {
            if (binding.textResend.isEnabled) {
                Toast.makeText(this, "Verification code resent", Toast.LENGTH_SHORT).show()
                startResendCountdown()
            }
        }

        binding.btnConfirm.setOnClickListener {
            val code = otpFields.joinToString("") { it.text.toString() }
            if (code.length < otpFields.size) {
                Toast.makeText(this, "Please enter the full 4-digit code", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Code $code confirmed", Toast.LENGTH_SHORT).show()
            }
        }

        binding.textBackToLogin.setOnClickListener { finish() }
    }

    private fun setupOtpAutoAdvance(fields: List<EditText>) {
        fields.forEachIndexed { index, field ->
            field.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && index < fields.size - 1) {
                        fields[index + 1].requestFocus()
                    }
                }
            })
            field.setOnKeyListener { _, keyCode, event ->
                if (keyCode == android.view.KeyEvent.KEYCODE_DEL &&
                    event.action == android.view.KeyEvent.ACTION_DOWN &&
                    field.text.isEmpty() && index > 0
                ) {
                    fields[index - 1].requestFocus()
                    fields[index - 1].text = null
                    true
                } else {
                    false
                }
            }
        }
    }

    private fun startResendCountdown() {
        countDownTimer?.cancel()
        binding.textResend.isEnabled = false
        countDownTimer = object : CountDownTimer(60_000, 1_000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = millisUntilFinished / 1000
                binding.textResend.text = getString(R.string.resend, seconds)
                binding.textResend.alpha = 0.6f
            }

            override fun onFinish() {
                binding.textResend.text = getString(R.string.resend, 0).replace(" (0s)", "")
                binding.textResend.isEnabled = true
                binding.textResend.alpha = 1f
            }
        }.start()
    }

    override fun onDestroy() {
        countDownTimer?.cancel()
        super.onDestroy()
    }
}
