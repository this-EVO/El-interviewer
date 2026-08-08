package com.evo.elinterviewer

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.toColorInt
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isGone
import com.google.android.material.button.MaterialButton
import com.google.android.material.imageview.ShapeableImageView

class MainActivity : AppCompatActivity() {
    private lateinit var challengeBtn: MaterialButton

    private lateinit var easyInterviewerImg: ShapeableImageView
    private lateinit var easyInterviewerTxt: TextView

    private lateinit var mediumInterviewerImg: ShapeableImageView
    private lateinit var mediumInterviewerTxt: TextView

    private lateinit var hardInterviewerImg: ShapeableImageView
    private lateinit var hardInterviewerTxt: TextView

    private lateinit var questionImg: ShapeableImageView
    private lateinit var questionTxt: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initViews()
        generateRandomQuestion()
        challengeBtn.setOnClickListener {
            generateRandomQuestion()
        }
    }

    private fun initViews() {

        easyInterviewerImg = findViewById(R.id.easyInterviewerImg)
        easyInterviewerTxt = findViewById(R.id.easyInterviewerTxt)

        mediumInterviewerImg = findViewById(R.id.mediumInterviewerImg)
        mediumInterviewerTxt = findViewById(R.id.mediumInterviewerTxt)

        hardInterviewerImg = findViewById(R.id.hardInterviewerImg)
        hardInterviewerTxt = findViewById(R.id.hardInterviewerTxt)

        questionImg = findViewById(R.id.questionImg)
        questionTxt = findViewById(R.id.questionTxt)
        challengeBtn = findViewById(R.id.challengeBtn)
    }

    private fun generateRandomQuestion() {
        val randomQuestion = allQuestions.random()
        questionTxt.text = randomQuestion.text
        if (randomQuestion.imageId == null) {
            questionImg.isGone = true
        } else {
            questionImg.isGone = false
            questionImg.setImageResource(randomQuestion.imageId)
        }
        highlightActiveInterviewer(randomQuestion)
    }

    private fun highlightActiveInterviewer(question: Question) {
        resetAllInterviewersColors()

        when (question.level) {
            QuestionLevel.EASY ->
                applyActiveInterviewerColors(
                    interviewerText = easyInterviewerTxt,
                    interviewerImg = easyInterviewerImg,
                    textColor = "#60F99E",
                    shadowColor = "#29FF00"
                )

            QuestionLevel.MED ->
                applyActiveInterviewerColors(
                    interviewerText = mediumInterviewerTxt,
                    interviewerImg = mediumInterviewerImg,
                    textColor = "#FF9800",
                    shadowColor = "#FF9800"
                )

            QuestionLevel.HARD ->
                applyActiveInterviewerColors(
                    interviewerText = hardInterviewerTxt,
                    interviewerImg = hardInterviewerImg,
                    textColor = "#FF5959",
                    shadowColor = "#F00000"
                )
        }
    }

    private fun applyActiveInterviewerColors(
        interviewerText: TextView,
        interviewerImg: ShapeableImageView,
        textColor: String,
        shadowColor: String
    ) {
        interviewerText.setTextColor(textColor.toColorInt())
        interviewerImg.elevation = 400f
        interviewerImg.outlineSpotShadowColor = shadowColor.toColorInt()
    }

    private fun resetAllInterviewersColors() {
        val disabledTextColor = "#FF555857".toColorInt()
        easyInterviewerTxt.setTextColor(disabledTextColor)
        mediumInterviewerTxt.setTextColor(disabledTextColor)
        hardInterviewerTxt.setTextColor(disabledTextColor)
        easyInterviewerImg.elevation = 0f
        mediumInterviewerImg.elevation = 0f
        hardInterviewerImg.elevation = 0f

    }
}

