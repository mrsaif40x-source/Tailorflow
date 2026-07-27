package com.tailorflow.app

import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.MotionEvent
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.tailorflow.app.databinding.ActivitySignupBinding

class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupPasswordToggle(binding.editPassword)
        setupPasswordToggle(binding.editConfirmPassword)

        binding.btnSignUp.setOnClickListener {
            val name = binding.editFullName.text.toString().trim()
            val username = binding.editUsername.text.toString().trim()
            val email = binding.editEmail.text.toString().trim()
            val phone = binding.editPhone.text.toString().trim()
            val password = binding.editPassword.text.toString()
            val confirmPassword = binding.editConfirmPassword.text.toString()

            when {
                name.isEmpty() -> binding.editFullName.error = "Full name is required"
                username.isEmpty() -> binding.editUsername.error = "Username is required"
                email.isEmpty() -> binding.editEmail.error = "Email is required"
                phone.isEmpty() -> binding.editPhone.error = "Phone number is required"
                password.isEmpty() -> binding.editPassword.error = "Password is required"
                password != confirmPassword -> binding.editConfirmPassword.error = "Passwords do not match"
                !binding.checkTerms.isChecked -> Toast.makeText(
                    this, "Please agree to the Terms of Service", Toast.LENGTH_SHORT
                ).show()
                else -> {
                    Toast.makeText(this, "Account created for $username", Toast.LENGTH_SHORT).show()
                    clearForm()
                }
            }
        }

        binding.textLogin.setOnClickListener { finish() }
    }

    /** Clears every input field and resets checkboxes/focus after a successful sign-up. */
    private fun clearForm() {
        binding.editFullName.text = null
        binding.editUsername.text = null
        binding.editEmail.text = null
        binding.editPhone.text = null
        binding.editPassword.text = null
        binding.editConfirmPassword.text = null
        binding.checkTerms.isChecked = false
        binding.editFullName.clearFocus()
    }

    /** Toggles password visibility when the trailing eye icon of an EditText is tapped. */
    private fun setupPasswordToggle(editText: EditText) {
        editText.setOnTouchListener { view, event ->
            val et = view as EditText
            if (event.action == MotionEvent.ACTION_UP) {
                val drawableEnd = et.compoundDrawables[2]
                if (drawableEnd != null) {
                    val touchAreaStart = et.width - et.paddingEnd - drawableEnd.bounds.width()
                    if (event.rawX >= touchAreaStart + et.left) {
                        val isVisible = et.transformationMethod is HideReturnsTransformationMethod
                        et.transformationMethod = if (isVisible) {
                            PasswordTransformationMethod.getInstance()
                        } else {
                            HideReturnsTransformationMethod.getInstance()
                        }
                        et.setSelection(et.text.length)
                        return@setOnTouchListener true
                    }
                }
            }
            false
        }
    }
}
