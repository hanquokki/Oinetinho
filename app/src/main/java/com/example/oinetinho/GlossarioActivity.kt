package com.example.oinetinho

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.ScrollView

class GlossarioActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_glossario)

        val scrollView = findViewById<ScrollView?>(R.id.scrollView)
            ?: throw IllegalStateException("scrollView não encontrado no layout activity_quiz.xml")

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
        toggleTopico(findViewById(R.id.tituloTopico8), findViewById(R.id.conteudoTopico8))
        toggleTopico(findViewById(R.id.tituloTopico9), findViewById(R.id.conteudoTopico9))
        toggleTopico(findViewById(R.id.tituloTopico10), findViewById(R.id.conteudoTopico10))
        toggleTopico(findViewById(R.id.tituloTopico11), findViewById(R.id.conteudoTopico11))
        toggleTopico(findViewById(R.id.tituloTopico12), findViewById(R.id.conteudoTopico12))
        toggleTopico(findViewById(R.id.tituloTopico13), findViewById(R.id.conteudoTopico13))
        toggleTopico(findViewById(R.id.tituloTopico14), findViewById(R.id.conteudoTopico14))
        toggleTopico(findViewById(R.id.tituloTopico15), findViewById(R.id.conteudoTopico15))
        toggleTopico(findViewById(R.id.tituloTopico16), findViewById(R.id.conteudoTopico16))
        toggleTopico(findViewById(R.id.tituloTopico17), findViewById(R.id.conteudoTopico17))
        toggleTopico(findViewById(R.id.tituloTopico18), findViewById(R.id.conteudoTopico18))
        toggleTopico(findViewById(R.id.tituloTopico19), findViewById(R.id.conteudoTopico19))
        toggleTopico(findViewById(R.id.tituloTopico20), findViewById(R.id.conteudoTopico20))
        toggleTopico(findViewById(R.id.tituloTopico21), findViewById(R.id.conteudoTopico21))
        toggleTopico(findViewById(R.id.tituloTopico22), findViewById(R.id.conteudoTopico22))
        toggleTopico(findViewById(R.id.tituloTopico23), findViewById(R.id.conteudoTopico23))
    }
}
