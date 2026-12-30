package com.example.tp_a_rendre

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Tp13Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp13)

        val progress = findViewById<ProgressView>(R.id.progressView)
        progress.progression = savedInstanceState?.getInt("progression") ?: 0

        findViewById<Button>(R.id.btnAugmenter).setOnClickListener {
            progress.progression += 10
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("progression", findViewById<ProgressView>(R.id.progressView).progression)
        super.onSaveInstanceState(outState)
    }
}