package com.example.tp_a_rendre

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtNom = findViewById<TextView>(R.id.txtNom)
        txtNom.text = nomComplet("Salma", "Alami")
        Log.d("TP04", "Carte affichée")
    }

    fun nomComplet(prenom: String, nom: String): String {
        return "$prenom $nom"
    }
}