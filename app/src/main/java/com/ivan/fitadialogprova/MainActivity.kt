package com.ivan.fitadialogprova

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnDialog = findViewById<Button>(R.id.btnDialog)
        val tvResultat = findViewById<TextView>(R.id.tvResultat)

        btnDialog.setOnClickListener {
            val etText = EditText(this)          // campo para escribir dentro del diálogo
            etText.hint = "Escriu un text..."

            AlertDialog.Builder(this)
                .setTitle("Introdueix un text")
                .setView(etText)
                .setPositiveButton("Acceptar") { _, _ ->
                    // ACEPTAR: el texto va al TextView
                    tvResultat.text = etText.text.toString()
                }
                .setNegativeButton("Cancel·lar") { _, _ ->
                    // CANCELAR: el TextView queda vacío
                    tvResultat.text = ""
                }
                .show()
        }
    }
}