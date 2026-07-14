package com.mobilecomputing.aplikasipenitipanhewanpetcare

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import java.util.Calendar

class BookingActivity : AppCompatActivity() {
    private lateinit var owner: EditText; private lateinit var pet: EditText; private lateinit var breed: EditText
    private lateinit var age: EditText; private lateinit var date: EditText; private lateinit var duration: EditText; private lateinit var notes: EditText
    private lateinit var type: Spinner; private lateinit var service: Spinner
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_booking)
        findViewById<MaterialToolbar>(R.id.toolbar).setNavigationOnClickListener { finish() }
        owner=findViewById(R.id.inputOwner); pet=findViewById(R.id.inputPet); breed=findViewById(R.id.inputBreed); age=findViewById(R.id.inputAge)
        date=findViewById(R.id.inputDate); duration=findViewById(R.id.inputDuration); notes=findViewById(R.id.inputNotes)
        type=findViewById(R.id.spinnerPetType); service=findViewById(R.id.spinnerService)
        type.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listOf("Kucing", "Anjing", "Kelinci", "Lainnya"))
        service.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, Services.names)
        val selected = intent.getStringExtra(AppKeys.SERVICE); val index = Services.names.indexOf(selected)
        if (index >= 0) service.setSelection(index)
        date.setOnClickListener { showDatePicker() }
        findViewById<MaterialButton>(R.id.buttonConfirmBooking).setOnClickListener { submit() }
    }
    private fun showDatePicker() {
        val c=Calendar.getInstance(); DatePickerDialog(this, { _, y, m, d -> date.setText("%02d/%02d/%04d".format(d,m+1,y)) }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
    }
    private fun submit() {
        val required = listOf(owner, pet, breed, age, date, duration); required.forEach { it.error=null }
        var valid=true; required.forEach { if(it.text.isNullOrBlank()){it.error="Wajib diisi";valid=false} }
        val days=duration.text.toString().toIntOrNull(); if(days==null || days<1){duration.error="Minimal 1 hari";valid=false}
        val petAge=age.text.toString().toIntOrNull(); if(petAge==null || petAge<0){age.error="Umur tidak valid";valid=false}
        if(!valid) return
        startActivity(Intent(this, StatusActivity::class.java).apply {
            putExtra(AppKeys.OWNER_NAME,owner.text.toString()); putExtra(AppKeys.PET_NAME,pet.text.toString())
            putExtra(AppKeys.PET_TYPE,this@BookingActivity.type.selectedItem.toString()); putExtra(AppKeys.BREED,breed.text.toString()); putExtra(AppKeys.AGE,petAge)
            putExtra(AppKeys.SERVICE,this@BookingActivity.service.selectedItem.toString()); putExtra(AppKeys.CHECK_IN_DATE,date.text.toString()); putExtra(AppKeys.DURATION,days); putExtra(AppKeys.NOTES,notes.text.toString())
        })
    }
}
