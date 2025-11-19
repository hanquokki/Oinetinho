package com.example.oinetinho

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.ScrollView

class UsoBasicoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_uso_basico)

        val scrollView = findViewById<ScrollView>(R.id.scrollView)


        val btnVoltar = findViewById<Button>(R.id.btnVoltarInicio)
        btnVoltar.setOnClickListener {

            val intent = Intent(this, MainActivity::class.java)

            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }

        fun toggleTopico(tituloId: Int, conteudoId: Int) {
            val titulo = findViewById<TextView>(tituloId)
            val conteudo = findViewById<TextView>(conteudoId)

            titulo.setOnClickListener {
                val isVisible = conteudo.visibility == View.VISIBLE
                conteudo.visibility = if (isVisible) View.GONE else View.VISIBLE

                if (!isVisible) {
                    scrollView.post {
                        scrollView.smoothScrollTo(0, titulo.top)
                    }
                }
            }
        }

        toggleTopico(R.id.tituloTopico1, R.id.conteudoTopico1)
        toggleTopico(R.id.tituloTopico2, R.id.conteudoTopico2)
        toggleTopico(R.id.tituloTopico3, R.id.conteudoTopico3)
        toggleTopico(R.id.tituloTopico4, R.id.conteudoTopico4)
        toggleTopico(R.id.tituloTopico5, R.id.conteudoTopico5)
        toggleTopico(R.id.tituloTopico6, R.id.conteudoTopico6)
        toggleTopico(R.id.tituloTopico7, R.id.conteudoTopico7)
        toggleTopico(R.id.tituloTopico8, R.id.conteudoTopico8)
    }
}
