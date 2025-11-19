package com.example.oinetinho

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.ScrollView

class SegurancaActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seguranca)

        val scrollView = findViewById<ScrollView?>(R.id.scrollView)
            ?: throw IllegalStateException("scrollView não encontrado no layout activity_seguranca.xml")

        val btnVoltar = findViewById<Button>(R.id.btnVoltarInicio)
        btnVoltar.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        fun toggleTopico(titulo: TextView, conteudo: TextView) {
            titulo.setOnClickListener {
                if (conteudo.visibility == View.GONE) {
                    conteudo.visibility = View.VISIBLE
                } else {
                    conteudo.visibility = View.GONE
                }
                scrollView.post { scrollView.requestLayout() }
            }
        }

        toggleTopico(findViewById(R.id.tituloTopico1), findViewById(R.id.conteudoTopico1))
        toggleTopico(findViewById(R.id.tituloTopico2), findViewById(R.id.conteudoTopico2))
        toggleTopico(findViewById(R.id.tituloTopico3), findViewById(R.id.conteudoTopico3))
        toggleTopico(findViewById(R.id.tituloTopico4), findViewById(R.id.conteudoTopico4))
        toggleTopico(findViewById(R.id.tituloTopico5), findViewById(R.id.conteudoTopico5))
        toggleTopico(findViewById(R.id.tituloTopico6), findViewById(R.id.conteudoTopico6))
        toggleTopico(findViewById(R.id.tituloTopico7), findViewById(R.id.conteudoTopico7))

    }
}
