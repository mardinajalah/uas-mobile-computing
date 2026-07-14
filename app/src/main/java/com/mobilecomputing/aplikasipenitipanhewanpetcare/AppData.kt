package com.mobilecomputing.aplikasipenitipanhewanpetcare

import android.app.Activity
import android.content.Intent
import java.text.NumberFormat
import java.util.Locale

object AppKeys {
    const val EMAIL = "email"
    const val OWNER_NAME = "owner_name"
    const val PET_NAME = "pet_name"
    const val PET_TYPE = "pet_type"
    const val BREED = "breed"
    const val AGE = "age"
    const val SERVICE = "service"
    const val CHECK_IN_DATE = "check_in_date"
    const val DURATION = "duration"
    const val NOTES = "notes"
}

object Services {
    val names = listOf("Penitipan Harian", "Penitipan Menginap", "Grooming", "Perawatan Khusus")
    private val prices = mapOf(
        "Penitipan Harian" to 75000,
        "Penitipan Menginap" to 125000,
        "Grooming" to 90000,
        "Perawatan Khusus" to 160000
    )

    fun price(name: String) = prices[name] ?: 75000
    fun rupiah(value: Int): String = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"))
        .format(value).replace(",00", "")
}

fun Activity.logout() {
    startActivity(Intent(this, LoginActivity::class.java).apply {
        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
    })
}
