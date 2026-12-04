package com.example.radiotest;

import java.util.ArrayList;

public class Question {
    String questionText;
    ArrayList<String> answers = new ArrayList<>();
    int correctAnswer;

    public Question(String questionText, String a1, String a2, String a3, String a4, int correctAnswer) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
        answers.add(a1);
        answers.add(a2);
        answers.add(a3);
        answers.add(a4);
    }
}
