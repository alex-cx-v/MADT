package com.example.lab5volkov;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class FourthActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fourth);

        Button back = findViewById(R.id.btnBack);
        back.setOnClickListener(v -> startActivity(new Intent(this, com.example.lab5volkov.MainActivity.class)));
    }
}