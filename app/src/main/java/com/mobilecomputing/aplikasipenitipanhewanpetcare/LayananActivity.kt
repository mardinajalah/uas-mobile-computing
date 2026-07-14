package com.mobilecomputing.aplikasipenitipanhewanpetcare

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

class LayananActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_layanan)
        findViewById<MaterialToolbar>(R.id.toolbar).setNavigationOnClickListener { finish() }
        mapOf(R.id.chooseDaily to Services.names[0], R.id.chooseStay to Services.names[1], R.id.chooseGrooming to Services.names[2], R.id.chooseSpecial to Services.names[3]).forEach { (id, service) ->
            findViewById<android.view.View>(id).setOnClickListener {
                startActivity(Intent(this, BookingActivity::class.java).putExtra(AppKeys.SERVICE, service))
            }
        }
    }
}
