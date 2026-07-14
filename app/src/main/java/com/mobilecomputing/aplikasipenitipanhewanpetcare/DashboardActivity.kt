package com.mobilecomputing.aplikasipenitipanhewanpetcare

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)
        val email = intent.getStringExtra(AppKeys.EMAIL).orEmpty()
        findViewById<TextView>(R.id.textGreeting).text = "Halo, ${email.substringBefore('@').ifBlank { "Pet Lover" }}!"
        bind(R.id.menuServices, LayananActivity::class.java)
        bind(R.id.menuBooking, BookingActivity::class.java)
        bind(R.id.menuPets, PetActivity::class.java)
        bind(R.id.menuStatus, StatusActivity::class.java)
        bind(R.id.menuProfile, ProfileActivity::class.java)
        findViewById<MaterialCardView>(R.id.menuLogout).setOnClickListener { confirmLogout() }
    }
    private fun bind(id: Int, destination: Class<*>) = findViewById<MaterialCardView>(id).setOnClickListener {
        startActivity(Intent(this, destination))
    }
    private fun confirmLogout() = AlertDialog.Builder(this).setTitle("Logout")
        .setMessage("Yakin ingin keluar dari PetCare?").setNegativeButton("Batal", null)
        .setPositiveButton("Logout") { _, _ -> logout() }.show()
}
