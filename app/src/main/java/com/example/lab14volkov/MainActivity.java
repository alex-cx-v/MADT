package com.example.lab14volkov;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onBtnClick(View view) {
        Spinner spinner = findViewById(R.id.spinner);
        TextView textView = findViewById(R.id.textView);

        String selectedGroup = spinner.getSelectedItem().toString();
        String students = "";

        switch (selectedGroup) {
            case "301-ТК":
                students = "Група 301-ТК:\n1. Студент 1\n2. Студент 2\n3. Студент 3";
                break;
            case "302-ТК":
                students = "Група 302-ТК:\n1. Студент 4\n2. Студент 5\n3. Студент 6";
                break;
            case "401-ТН":
                students = "Група 401-ТН:\n1. Студент 7\n2. Студент 8\n3. Студент 9";
                break;
            case "301-пТК":
                students = "Група 301-пТК:\n1. Студент 10\n2. Студент 11\n3. Студент 12";
                break;
            default:
                students = "Оберіть іншу групу";
                break;
        }

        textView.setText(students);
    }
}