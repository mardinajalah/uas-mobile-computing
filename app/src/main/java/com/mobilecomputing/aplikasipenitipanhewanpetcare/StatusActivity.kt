package com.mobilecomputing.aplikasipenitipanhewanpetcare

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class StatusActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_status)
        findViewById<MaterialToolbar>(R.id.toolbar).setNavigationOnClickListener { finish() }
        val hasBooking=intent.hasExtra(AppKeys.PET_NAME)
        val pet=intent.getStringExtra(AppKeys.PET_NAME) ?: "Milo (data contoh)"
        val owner=intent.getStringExtra(AppKeys.OWNER_NAME) ?: "Pemilik PetCare"
        val type=intent.getStringExtra(AppKeys.PET_TYPE) ?: "Kucing"
        val breed=intent.getStringExtra(AppKeys.BREED) ?: "Domestic"
        val age=intent.getIntExtra(AppKeys.AGE,2); val service=intent.getStringExtra(AppKeys.SERVICE) ?: Services.names[0]
        val date=intent.getStringExtra(AppKeys.CHECK_IN_DATE) ?: "Belum dijadwalkan"; val days=intent.getIntExtra(AppKeys.DURATION,1)
        val notes=intent.getStringExtra(AppKeys.NOTES).orEmpty().ifBlank { "Tidak ada catatan khusus" }
        findViewById<TextView>(R.id.statusBadge).text=if(hasBooking) "BOOKING DIKONFIRMASI" else "CONTOH STATUS PENITIPAN"
        findViewById<TextView>(R.id.bookingNumber).text="PC-${System.currentTimeMillis().toString().takeLast(6)}"
        findViewById<TextView>(R.id.statusDetails).text="Pemilik: $owner\nHewan: $pet ($type)\nRas / umur: $breed / $age tahun\nLayanan: $service\nTanggal masuk: $date\nDurasi: $days hari\nCatatan: $notes"
        findViewById<TextView>(R.id.totalCost).text=Services.rupiah(Services.price(service)*days)
        findViewById<MaterialButton>(R.id.buttonDashboard).setOnClickListener { startActivity(Intent(this,DashboardActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)) }
    }
}
