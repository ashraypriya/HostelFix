
package com.ashray.hostelfix

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RoleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_role)

        val residentCard = findViewById<LinearLayout>(R.id.cardResident)
        val caretakerCard = findViewById<LinearLayout>(R.id.cardCaretaker)
        val backButton = findViewById<TextView>(R.id.btnBack)

        residentCard.setOnClickListener {
            Toast.makeText(this, "Resident selected", Toast.LENGTH_SHORT).show()
        }

        caretakerCard.setOnClickListener {
            Toast.makeText(this, "Caretaker selected", Toast.LENGTH_SHORT).show()
        }

        backButton.setOnClickListener {
            finish()
        }
    }
}
