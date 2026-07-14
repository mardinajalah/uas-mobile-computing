package com.mobilecomputing.aplikasipenitipanhewanpetcare

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_profile)
        findViewById<MaterialToolbar>(R.id.toolbar).setNavigationOnClickListener { finish() }
        findViewById<MaterialButton>(R.id.buttonProfileLogout).setOnClickListener {
            AlertDialog.Builder(this).setTitle("Logout").setMessage("Yakin ingin keluar dari PetCare?").setNegativeButton("Batal",null).setPositiveButton("Logout"){_,_->logout()}.show()
        }
    }
}
