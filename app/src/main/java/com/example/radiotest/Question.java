package com.example.radiotest;

import java.util.ArrayList;

public class Question {
    private String questionText;
    private ArrayList<String> answers = new ArrayList<>();
    private int correctAnswer;

    private int givenAnswer;

    public Question(String questionText, String a1, String a2, String a3, String a4, int correctAnswer) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
        answers.add(a1);
        answers.add(a2);
        answers.add(a3);
        answers.add(a4);
        givenAnswer = -1;
    }

    public String getQuestionText() {
        return questionText;
    }

    public ArrayList<String> getAnswers() {
        return answers;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }
    public int getGivenAnswer(){
        return givenAnswer;
    }

    public void setGivenAnswer(int givenAnswer) {
        this.givenAnswer = givenAnswer;
    }
}
