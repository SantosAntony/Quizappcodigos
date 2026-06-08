package com.example.quizapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class QuizArte extends RecyclerView.Adapter<QuizArte.QuizViewHolder> {

    private List<Quiz> quizList;
    private OnQuizClickListener listener;
    private boolean isManagementMode;

    public interface OnQuizClickListener {
        void onQuizClick(Quiz quiz);
        default void onEditClick(Quiz quiz, int position) {}
        default void onDeleteClick(Quiz quiz, int position) {}
    }

    public QuizArte(List<Quiz> quizList, OnQuizClickListener listener) {
        this(quizList, false, listener);
    }

    public QuizArte(List<Quiz> quizList, boolean isManagementMode, OnQuizClickListener listener) {
        this.quizList = quizList;
        this.isManagementMode = isManagementMode;
        this.listener = listener;
    }

    @NonNull
    @Override
    public QuizViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quiz, parent, false);
        return new QuizViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuizViewHolder holder, int position) {
        Quiz quiz = quizList.get(position);
        holder.tvTitle.setText(quiz.getTitle());
        holder.tvCount.setText("Perguntas: " + quiz.getQuestions().size());
        
        if (isManagementMode) {
            holder.btnEdit.setVisibility(View.VISIBLE);
            holder.btnDelete.setVisibility(View.VISIBLE);
            holder.btnEdit.setOnClickListener(v -> listener.onEditClick(quiz, position));
            holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(quiz, position));
            holder.itemView.setOnClickListener(null);
        } else {
            holder.btnEdit.setVisibility(View.GONE);
            holder.btnDelete.setVisibility(View.GONE);
            holder.itemView.setOnClickListener(v -> listener.onQuizClick(quiz));
        }
    }

    @Override
    public int getItemCount() {
        return quizList.size();
    }

    static class QuizViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvCount;
        View btnEdit, btnDelete;

        public QuizViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvQuizTitleItem);
            tvCount = itemView.findViewById(R.id.tvQuestionCountItem);
            btnEdit = itemView.findViewById(R.id.btnEditQuiz);
            btnDelete = itemView.findViewById(R.id.btnDeleteQuiz);
        }
    }
}
