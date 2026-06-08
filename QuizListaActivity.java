package com.example.quizapp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuizCerebro {
    private static QuizCerebro instance;
    private List<Quiz> quizzes;

    private QuizCerebro() {
        quizzes = new ArrayList<>();
        // Adicionando um quiz de exemplo
        addSampleQuiz();
    }

    public static synchronized QuizCerebro getInstance() {
        if (instance == null) {
            instance = new QuizCerebro();
        }
        return instance;
    }

    public List<Quiz> getQuizzes() {
        return quizzes;
    }

    public void addQuiz(Quiz quiz) {
        quizzes.add(quiz);
    }

    public void updateQuiz(int index, Quiz updatedQuiz) {
        if (index >= 0 && index < quizzes.size()) {
            quizzes.set(index, updatedQuiz);
        }
    }

    public void deleteQuiz(int index) {
        if (index >= 0 && index < quizzes.size()) {
            quizzes.remove(index);
        }
    }

    private void addSampleQuiz() {
        List<Question> questions = new ArrayList<>();
        questions.add(new Question(
                "Qual dessas linguagens foi usada para criar o app?",
                Arrays.asList("python", "javascript", "java", "C++"),
                2
        ));
        questions.add(new Question(
                "qual a cor favorita de Antony?",
                Arrays.asList("vermelho", "azul", "rosa", "preto"),
                1
        ));
        questions.add(new Question(
                "qual e a primeira opcao",
                Arrays.asList("sei la", "primeira", "1", "deve ser essa"),
                0
        ));
        questions.add(new Question(
                "esse app e sobre oq?",
                Arrays.asList("jogos de tiro", "gerenciador de tarefas", "agenta", "quiz"),
                3
        ));
        quizzes.add(new Quiz("Conhecimentos que todo mundo devia saber", questions));
    }
}
