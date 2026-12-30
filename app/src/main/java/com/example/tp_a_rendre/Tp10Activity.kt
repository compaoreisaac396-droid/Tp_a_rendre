package com.example.tp_a_rendre

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Tp10Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp10)

        val groupes = listOf(Groupe("CI 1", 28), Groupe("CI 2", 26), Groupe("CI 3", 24))
        val liste = findViewById<ListView>(R.id.groupesView)
        val adapter = GroupeAdapter(this, groupes)
        liste.adapter = adapter

        liste.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Groupe ${adapter.getItem(position).code}", Toast.LENGTH_SHORT).show()
        }
    }
}