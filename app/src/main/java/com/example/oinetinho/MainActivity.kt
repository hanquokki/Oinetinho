package com.example.oinetinho

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.oinetinho.quiz.QuizActivity

class MainActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnUsoBasico = findViewById<ImageView>(R.id.usoBasico)
        val btnRedesSociais = findViewById<ImageView>(R.id.redesSociais)
        val btnComprasOnline = findViewById<ImageView>(R.id.comprasBancos)
        val btnSeguranca = findViewById<ImageView>(R.id.segurancaDigital)
        val btnQuiz = findViewById<ImageView>(R.id.quiz)
        val btnGlossario = findViewById<ImageView>(R.id.glossario)

        btnUsoBasico.setOnClickListener {
            startActivity(Intent(this, UsoBasicoActivity::class.java))
        }

        btnRedesSociais.setOnClickListener {
            startActivity(Intent(this, RedesSociaisActivity::class.java))
        }

        btnComprasOnline.setOnClickListener {
            startActivity(Intent(this, ComprasOnlineActivity::class.java))
        }

        btnSeguranca.setOnClickListener {
            startActivity(Intent(this, SegurancaActivity::class.java))
        }

        btnQuiz.setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
        }

        btnGlossario.setOnClickListener {
            startActivity(Intent(this, GlossarioActivity::class.java))
        }
    }
}
