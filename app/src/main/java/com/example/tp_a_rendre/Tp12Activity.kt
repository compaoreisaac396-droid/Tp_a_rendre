package com.example.tp_a_rendre

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Tp12Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp12)

        findViewById<View>(R.id.btnModifier).setOnClickListener {
            Toast.makeText(this, "Modification du profil", Toast.LENGTH_SHORT).show()
        }
    }
}