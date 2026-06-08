package com.example.quizapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CriarQuizActivity extends AppCompatActivity {

    private EditText etQuizTitle, etQuestionText, etOption1, etOption2, etOption3, etOption4;
    private RadioGroup rgCorrectOption;
    private TextView tvQuestionCount;
    private List<Question> tempQuestions = new ArrayList<>();
    private int editingQuizIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_quiz);

        etQuizTitle = findViewById(R.id.etQuizTitle);
        etQuestionText = findViewById(R.id.etQuestionText);
        etOption1 = findViewById(R.id.etOption1);
        etOption2 = findViewById(R.id.etOption2);
        etOption3 = findViewById(R.id.etOption3);
        etOption4 = findViewById(R.id.etOption4);
        rgCorrectOption = findViewById(R.id.rgCorrectOption);
        tvQuestionCount = findViewById(R.id.tvQuestionCount);

        Button btnAddQuestion = findViewById(R.id.btnAddQuestion);
        Button btnSaveQuiz = findViewById(R.id.btnSaveQuiz);

        editingQuizIndex = getIntent().getIntExtra("QUIZ_INDEX", -1);
        if (editingQuizIndex != -1) {
            Quiz quizToEdit = QuizCerebro.getInstance().getQuizzes().get(editingQuizIndex);
            etQuizTitle.setText(quizToEdit.getTitle());
            tempQuestions = new ArrayList<>(quizToEdit.getQuestions());
            tvQuestionCount.setText("Perguntas adicionadas: " + tempQuestions.size());
            btnSaveQuiz.setText("Atualizar Quiz");
        }

        btnAddQuestion.setOnClickListener(v -> addQuestionToList());
        btnSaveQuiz.setOnClickListener(v -> saveFullQuiz());
    }

    private void addQuestionToList() {
        String question = etQuestionText.getText().toString();
        String o1 = etOption1.getText().toString();
        String o2 = etOption2.getText().toString();
        String o3 = etOption3.getText().toString();
        String o4 = etOption4.getText().toString();

        int checkedId = rgCorrectOption.getCheckedRadioButtonId();
        if (question.isEmpty() || o1.isEmpty() || o2.isEmpty() || o3.isEmpty() || o4.isEmpty() || checkedId == -1) {
            Toast.makeText(this, "Preencha todos os campos da pergunta", Toast.LENGTH_SHORT).show();
            return;
        }

        int correctIndex = 0;
        if (checkedId == R.id.rbOption1) correctIndex = 0;
        else if (checkedId == R.id.rbOption2) correctIndex = 1;
        else if (checkedId == R.id.rbOption3) correctIndex = 2;
        else if (checkedId == R.id.rbOption4) correctIndex = 3;

        Question q = new Question(question, Arrays.asList(o1, o2, o3, o4), correctIndex);
        tempQuestions.add(q);

        // Limpar campos para a próxima pergunta
        etQuestionText.setText("");
        etOption1.setText("");
        etOption2.setText("");
        etOption3.setText("");
        etOption4.setText("");
        rgCorrectOption.clearCheck();

        tvQuestionCount.setText("Perguntas adicionadas: " + tempQuestions.size());
        Toast.makeText(this, "Pergunta adicionada!", Toast.LENGTH_SHORT).show();
    }

    private void saveFullQuiz() {
        String title = etQuizTitle.getText().toString();
        if (title.isEmpty()) {
            Toast.makeText(this, "Digite um título para o Quiz", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tempQuestions.isEmpty()) {
            Toast.makeText(this, "Adicione pelo menos uma pergunta", Toast.LENGTH_SHORT).show();
            return;
        }

        Quiz newQuiz = new Quiz(title, new ArrayList<>(tempQuestions));
        
        if (editingQuizIndex != -1) {
            QuizCerebro.getInstance().updateQuiz(editingQuizIndex, newQuiz);
            Toast.makeText(this, "Quiz atualizado com sucesso!", Toast.LENGTH_LONG).show();
        } else {
            QuizCerebro.getInstance().addQuiz(newQuiz);
            Toast.makeText(this, "Quiz salvo com sucesso!", Toast.LENGTH_LONG).show();
        }
        
        finish(); // Volta para a tela anterior
    }
}
