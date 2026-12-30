package com.example.tp_a_rendre

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        val nom = intent.getStringExtra("nom") ?: "Étudiant"
        findViewById<TextView>(R.id.txtBienvenue).text = "Bienvenue, $nom"

        findViewById<Button>(R.id.btnRetour).setOnClickListener {
            finish()
        }
    }
}