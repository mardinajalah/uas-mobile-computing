package com.mobilecomputing.aplikasipenitipanhewanpetcare

import android.content.Intent
import android.os.Bundle
import com.google.android.material.textfield.TextInputEditText
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        val email = findViewById<TextInputEditText>(R.id.inputEmail)
        val password = findViewById<TextInputEditText>(R.id.inputPassword)
        findViewById<MaterialButton>(R.id.buttonLogin).setOnClickListener {
            email.error = null; password.error = null
            var valid = true
            if (email.text.isNullOrBlank()) { email.error = "Email wajib diisi"; valid = false }
            if (password.text.isNullOrBlank()) { password.error = "Password wajib diisi"; valid = false }
            if (valid) startActivity(Intent(this, DashboardActivity::class.java).putExtra(AppKeys.EMAIL, email.text.toString()))
        }
    }
}
