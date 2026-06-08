package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class EditarQuizActivity extends AppCompatActivity {

    private QuizArte adapter;
    private List<Quiz> quizzes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_quizzes);

        RecyclerView rv = findViewById(R.id.rvManageQuizzes);
        rv.setLayoutManager(new LinearLayoutManager(this));

        quizzes = QuizCerebro.getInstance().getQuizzes();
        adapter = new QuizArte(quizzes, true, new QuizArte.OnQuizClickListener() {
            @Override
            public void onQuizClick(Quiz quiz) {
                // Não usado no modo gerenciamento
            }

            @Override
            public void onEditClick(Quiz quiz, int position) {
                Intent intent = new Intent(EditarQuizActivity.this, CriarQuizActivity.class);
                intent.putExtra("QUIZ_INDEX", position);
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(Quiz quiz, int position) {
                new AlertDialog.Builder(EditarQuizActivity.this)
                        .setTitle("Excluir Quiz")
                        .setMessage("Tem certeza que deseja excluir o quiz '" + quiz.getTitle() + "'?")
                        .setPositiveButton("Sim", (dialog, which) -> {
                            QuizCerebro.getInstance().deleteQuiz(position);
                            adapter.notifyItemRemoved(position);
                            adapter.notifyItemRangeChanged(position, quizzes.size());
                        })
                        .setNegativeButton("Não", null)
                        .show();
            }
        });
        rv.setAdapter(adapter);

        FloatingActionButton fab = findViewById(R.id.fabAddQuiz);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(this, CriarQuizActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Atualiza a lista caso algum quiz tenha sido editado ou adicionado
        adapter.notifyDataSetChanged();
    }
}
