package com.example.oinetinho.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.oinetinho.MainActivity
import com.example.oinetinho.R

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvScore = findViewById<TextView>(R.id.tvScore)
        val tvMessage = findViewById<TextView>(R.id.tvMenssagem)
        val btnContinue = findViewById<Button>(R.id.btnContinue)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 10)
        val level = intent.getStringExtra("LEVEL") ?: "EASY"

        tvScore.text = "Você acertou $score de $total"

        val msg = when (score) {
            in 0..3 -> "Continue praticando!"
            in 4..7 -> "Você está indo bem!"
            in 8..10 -> "Parabéns, você acertou tudo!"
            else -> ""
        }
        tvMessage.text = msg

        btnContinue.setOnClickListener {
            when (level) {
                "EASY" -> {
                    val it = Intent(this, QuizActivity::class.java)
                    it.putExtra("LEVEL", "MEDIUM")
                    startActivity(it)
                }
                "MEDIUM" -> {
                    val it = Intent(this, QuizActivity::class.java)
                    it.putExtra("LEVEL", "HARD")
                    startActivity(it)
                }
                else -> {
                    // HARD: volta ao menu principal
                    startActivity(Intent(this, MainActivity::class.java))
                }
            }
            finish()
        }

        btnBack.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
