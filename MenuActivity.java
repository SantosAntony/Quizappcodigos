package com.example.quizapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JogoQuizActivity extends AppCompatActivity {

    private TextView tvQuestionNumber, tvQuestionText;
    private RadioGroup rgOptions;
    private RadioButton rb1, rb2, rb3, rb4;
    private Button btnNext;

    private List<Question> shuffledQuestions;
    private int currentQuestionIndex = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_game);

        tvQuestionNumber = findViewById(R.id.tvQuestionNumber);
        tvQuestionText = findViewById(R.id.tvQuestionTextGame);
        rgOptions = findViewById(R.id.rgOptionsGame);
        rb1 = findViewById(R.id.rbGameOption1);
        rb2 = findViewById(R.id.rbGameOption2);
        rb3 = findViewById(R.id.rbGameOption3);
        rb4 = findViewById(R.id.rbGameOption4);
        btnNext = findViewById(R.id.btnNextQuestion);

        int quizIndex = getIntent().getIntExtra("QUIZ_INDEX", -1);
        if (quizIndex == -1) {
            finish();
            return;
        }

        Quiz originalQuiz = QuizCerebro.getInstance().getQuizzes().get(quizIndex);
        shuffledQuestions = new ArrayList<>(originalQuiz.getQuestions());
        Collections.shuffle(shuffledQuestions);

        showQuestion();

        btnNext.setOnClickListener(v -> checkAnswerAndNext());
    }

    private void showQuestion() {
        Question q = shuffledQuestions.get(currentQuestionIndex);
        tvQuestionNumber.setText("Pergunta " + (currentQuestionIndex + 1) + "/" + shuffledQuestions.size());
        tvQuestionText.setText(q.getText());

        List<String> options = q.getOptions();
        rb1.setText(options.get(0));
        rb2.setText(options.get(1));
        rb3.setText(options.get(2));
        rb4.setText(options.get(3));

        rgOptions.clearCheck();
        
        if (currentQuestionIndex == shuffledQuestions.size() - 1) {
            btnNext.setText("Finalizar");
        } else {
            btnNext.setText("Próxima Pergunta");
        }
    }

    private void checkAnswerAndNext() {
        int checkedId = rgOptions.getCheckedRadioButtonId();
        if (checkedId == -1) {
            Toast.makeText(this, "Selecione uma resposta", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedIndex = -1;
        if (checkedId == R.id.rbGameOption1) selectedIndex = 0;
        else if (checkedId == R.id.rbGameOption2) selectedIndex = 1;
        else if (checkedId == R.id.rbGameOption3) selectedIndex = 2;
        else if (checkedId == R.id.rbGameOption4) selectedIndex = 3;

        if (selectedIndex == shuffledQuestions.get(currentQuestionIndex).getCorrectOptionIndex()) {
            score++;
        }

        if (currentQuestionIndex < shuffledQuestions.size() - 1) {
            currentQuestionIndex++;
            showQuestion();
        } else {
            showResult();
        }
    }

    private void showResult() {
        new AlertDialog.Builder(this)
                .setTitle("Fim do Quiz!")
                .setMessage("Você acertou " + score + " de " + shuffledQuestions.size() + " perguntas.")
                .setPositiveButton("OK", (dialog, which) -> finish())
                .setCancelable(false)
                .show();
    }
}
