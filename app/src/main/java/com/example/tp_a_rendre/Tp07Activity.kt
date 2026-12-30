package com.example.tp_a_rendre

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Tp07Activity : AppCompatActivity() {
    private var compteur = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp07)

        val txt = findViewById<TextView>(R.id.txtCompteur)
        val plus = findViewById<Button>(R.id.btnPlus)

        compteur = savedInstanceState?.getInt("score") ?: 0
        txt.text = compteur.toString()

        plus.setOnClickListener {
            compteur++
            txt.text = compteur.toString()
        }
        plus.setOnLongClickListener {
            compteur += 10
            txt.text = compteur.toString()
            true
        }
        findViewById<Button>(R.id.btnMoins).setOnClickListener {
            if (compteur > 0) compteur--
            txt.text = compteur.toString()
        }
        findViewById<Button>(R.id.btnReset).setOnClickListener {
            compteur = 0
            txt.text = compteur.toString()
            Toast.makeText(this, "Compteur réinitialisé", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("score", compteur)
        super.onSaveInstanceState(outState)
    }
}