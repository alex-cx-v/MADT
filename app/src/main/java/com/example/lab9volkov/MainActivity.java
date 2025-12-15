package com.example.lab9volkov;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.IOException;

public class MainActivity extends AppCompatActivity {

    private EditText etUserName, etGroupNumber;
    private Button btnSave, btnLoad;
    private static final String FILE_NAME = "user_data.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        etUserName = findViewById(R.id.et_user_name);
        etGroupNumber = findViewById(R.id.et_group_number);
        btnSave = findViewById(R.id.btn_save_data);
        btnLoad = findViewById(R.id.btn_load_data);

        btnSave.setOnClickListener(view -> saveData());
        btnLoad.setOnClickListener(view -> getData());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            return insets;
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.bottom_navigation), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), systemBars.bottom);
            return insets;
        });
    }

    public void goWeb(View view) {
        Intent intent = new Intent(this, SiteActivity.class);
        startActivity(intent);
    }

    public void saveData() {
        String userName = etUserName.getText().toString().trim();
        String userNumber = etGroupNumber.getText().toString().trim();

        if (userName.isEmpty() || userNumber.isEmpty()) {
            Toast.makeText(this, "Заповніть всі поля", Toast.LENGTH_SHORT).show();
            return;
        }

        try (FileOutputStream fileOutput = openFileOutput(FILE_NAME, MODE_PRIVATE)) {
            String dataToWrite = userName + ". " + userNumber;
            fileOutput.write(dataToWrite.getBytes());

            etUserName.setText("");
            etGroupNumber.setText("");
            Toast.makeText(this, "Текст збережений", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Помилка збереження даних", Toast.LENGTH_SHORT).show();
        }
    }

    public void getData() {
        try (FileInputStream fileInput = openFileInput(FILE_NAME);
             InputStreamReader reader = new InputStreamReader(fileInput);
             BufferedReader bR = new BufferedReader(reader)) {

            StringBuilder stringBuffer = new StringBuilder();
            String lines;
            while ((lines = bR.readLine()) != null) {
                stringBuffer.append(lines).append("\n");
            }

            if (stringBuffer.length() > 0) {
                Toast.makeText(this, "Завантажено: " + stringBuffer.toString().trim(), Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Файл порожній", Toast.LENGTH_SHORT).show();
            }

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Файл не знайдено (спершу збережіть дані)", Toast.LENGTH_SHORT).show();
        }
    }

    public void goContacts(View view) {
        Intent intent = new Intent(this, ContactsActivity.class);
        startActivity(intent);
    }
}