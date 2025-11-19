package com.example.oinetinho.quiz

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.util.TypedValue
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.oinetinho.MainActivity
import com.example.oinetinho.R

class QuizActivity : AppCompatActivity() {

    private lateinit var questions: List<Question>
    private var currentIndex = 0
    private val selectedMap = mutableMapOf<Int, Int>() // questionIndex -> optionIndex
    private lateinit var containerOptions: LinearLayout
    private lateinit var tvQuestion: TextView
    private lateinit var tvQuestionNumber: TextView
    private lateinit var btnNext: Button
    private lateinit var btnBack: Button
    private lateinit var btnFinish: Button
    private lateinit var scrollRoot: ScrollView
    private val optionButtons = mutableListOf<Button>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        containerOptions = findViewById(R.id.containerOptions)
        tvQuestion = findViewById(R.id.tvQuestion)
        tvQuestionNumber = findViewById(R.id.tvQuestionNumber)
        btnNext = findViewById(R.id.btnNext)
        btnBack = findViewById(R.id.btnBack)
        btnFinish = findViewById(R.id.btnFinish)
        scrollRoot = findViewById(R.id.scrollRoot)

        // Qual nível atual
        val level = intent.getStringExtra("LEVEL") ?: "EASY"
        questions = when (level) {
            "EASY" -> DataProvider.easyQuestions()
            "MEDIUM" -> DataProvider.mediumQuestions()
            "HARD" -> DataProvider.hardQuestions()
            else -> DataProvider.easyQuestions()
        }

        showQuestion(currentIndex)

        btnNext.setOnClickListener {
            if (currentIndex < questions.size - 1) {
                currentIndex++
                showQuestion(currentIndex)
            } else {
                openResult(level)
            }
        }

        btnBack.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                showQuestion(currentIndex)
            } else {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        btnFinish.setOnClickListener {
            openResult(level)
        }
    }

    private fun showQuestion(index: Int) {
        val q = questions[index]
        tvQuestionNumber.text = "Pergunta ${index + 1} / ${questions.size}"
        tvQuestion.text = q.text

        containerOptions.removeAllViews()
        optionButtons.clear()

        q.options.forEachIndexed { optIndex, option ->
            val btn = Button(this)
            btn.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 8, 0, 8)
            }
            btn.text = option.text
            btn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18f)
            btn.setPadding(24, 24, 24, 24)
            btn.setAllCaps(false)

            val normalColor = ContextCompat.getColor(this, android.R.color.white)
            val borderColor = ContextCompat.getColor(this, R.color.primary_dark)
            btn.setBackgroundTintList(ColorStateList.valueOf(normalColor))
            btn.setTextColor(borderColor)

            val previouslySelected = selectedMap[index]
            if (previouslySelected != null && previouslySelected == optIndex) {
                btn.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.option_selected_bg)))
            }

            btn.setOnClickListener {
                selectedMap[index] = optIndex
                // atualizar visual: reset todos e pintar o selecionado
                optionButtons.forEach { b ->
                    b.setBackgroundTintList(ColorStateList.valueOf(normalColor))
                    b.setTextColor(borderColor)
                }
                btn.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.option_selected_bg)))
                btn.setTextColor(Color.BLACK)
            }

            optionButtons.add(btn)
            containerOptions.addView(btn)
        }

        scrollRoot.post { scrollRoot.smoothScrollTo(0, 0) }
    }

    private fun openResult(level: String) {
        // calcular pontuação
        var score = 0
        for ((qIndex, q) in questions.withIndex()) {
            val sel = selectedMap[qIndex]
            if (sel != null) {
                if (q.options[sel].isCorrect) score++
            }
        }

        val it = Intent(this, ResultActivity::class.java)
        it.putExtra("SCORE", score)
        it.putExtra("TOTAL", questions.size)
        it.putExtra("LEVEL", level)
        startActivity(it)
        finish()
    }
}
