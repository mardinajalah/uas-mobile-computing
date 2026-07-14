package com.mobilecomputing.aplikasipenitipanhewanpetcare

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class PetActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_pet)
        findViewById<MaterialToolbar>(R.id.toolbar).setNavigationOnClickListener { finish() }
        val name=findViewById<EditText>(R.id.petEditName); val type=findViewById<EditText>(R.id.petEditType); val breed=findViewById<EditText>(R.id.petEditBreed); val age=findViewById<EditText>(R.id.petEditAge)
        findViewById<MaterialButton>(R.id.buttonUpdatePet).setOnClickListener {
            if(name.text.isBlank() || type.text.isBlank()){ Toast.makeText(this,"Nama dan jenis hewan wajib diisi",Toast.LENGTH_SHORT).show(); return@setOnClickListener }
            findViewById<TextView>(R.id.petSummary).text="${name.text} • ${type.text}\n${breed.text.ifBlank { "Ras tidak dicantumkan" }} • ${age.text.ifBlank { "-" }} tahun"
            Toast.makeText(this,"Profil sementara diperbarui",Toast.LENGTH_SHORT).show()
        }
    }
}
