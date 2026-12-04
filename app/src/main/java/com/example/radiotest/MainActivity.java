package com.example.radiotest;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Question> questions = new ArrayList<>();
    TextView text;
    Button nextButton;

    RadioGroup radio;
    RadioButton r1, r2, r3, r4;
    int currentQuestion = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        text = findViewById(R.id.textView);
        nextButton = findViewById(R.id.button);
        radio = findViewById(R.id.radioGroup);
        r1 = findViewById(R.id.radioButton);
        r2 = findViewById(R.id.radioButton2);
        r3 = findViewById(R.id.radioButton3);
        r4 = findViewById(R.id.radioButton4);
        RadioButton[] radioButtons = new RadioButton[]{
                r1, r2, r3, r4
        };
        createQuestions();
        displayQuestions();
        nextButton.setOnClickListener(view -> {
            currentQuestion++;
            displayQuestions();
        });

    }

    private void createQuestions(){
        questions.add(new Question("How much wood", "Jszla sasza", "Po szose", "Could a woodchuck chuck", "If could chuck", 2));
        questions.add(new Question("Czyje 12 przykazań", "Kozacki", "Trela", "Kubuś", "Wysocki", 1));
        questions.add(new Question("Best distro", "Arch(btw)", "Debian", "Bubuntu", "Fedora", 0));
        questions.add(new Question("DriveHard CEO", "Jan Wieprz", "Chad Jee Pity", "George G. Gool", "John Linux", 3));
    }
    private void displayQuestions(){
        text.setText(questions.get(currentQuestion).getQuestionText());
        r1.setText(questions.get(currentQuestion).getAnswers().get(0));
        r2.setText(questions.get(currentQuestion).getAnswers().get(1));
        r3.setText(questions.get(currentQuestion).getAnswers().get(2));
        r4.setText(questions.get(currentQuestion).getAnswers().get(3));
    }
}