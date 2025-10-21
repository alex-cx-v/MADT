package com.example.lab5volkov;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // --- Створюємо головний вертикальний макет ---
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setPadding(0,0,0,0);

        // --- Вимірюємо екран ---
        int screenHeight = getResources().getDisplayMetrics().heightPixels;
        int screenWidth = getResources().getDisplayMetrics().widthPixels;

        int buttonHeight = (int) (screenHeight * 0.20); // 20% висоти
        int buttonMargin = (int) (screenHeight * 0.02); // 2% відстань
        int buttonWidth = (int) (screenWidth * 0.75); // 75% ширини

        // --- Масив кнопок і назви ---
        String[] labels = {
                "Перехід на 1 сторінку",
                "Перехід на 2 сторінку",
                "Перехід на 3 сторінку",
                "Перехід на 4 сторінку"
        };

        Class<?>[] activities = {
                SecondActivity.class,
                ThirdActivity.class,
                FourthActivity.class,
                FifthActivity.class
        };

        // --- Відстань зверху (щоб перша кнопка була на 2% від верхнього краю) ---
        layout.setPadding(0, buttonMargin, 0, buttonMargin);

        // --- Додаємо кнопки циклом ---
        for (int i = 0; i < labels.length; i++) {
            Button button = new Button(this);
            button.setText(labels[i]);
            button.setTextSize(20);
            button.setGravity(Gravity.CENTER);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    buttonWidth, buttonHeight);

            // Відстань зверху/знизу
            if (i == 0) {
                params.topMargin = 0; // перша кнопка вже має padding у макеті
                params.bottomMargin = buttonMargin / 2;
            } else if (i == labels.length - 1) {
                params.topMargin = buttonMargin / 2;
                params.bottomMargin = 0; // остання кнопка до краю
            } else {
                params.topMargin = buttonMargin / 2;
                params.bottomMargin = buttonMargin / 2;
            }

            button.setLayoutParams(params);

            // Перехід на відповідну сторінку
            final Class<?> nextActivity = activities[i];
            button.setOnClickListener(v -> startActivity(new Intent(this, nextActivity)));

            layout.addView(button);
        }

        setContentView(layout);

        // --- EdgeToEdge padding для навігаційних барів ---
        ViewCompat.setOnApplyWindowInsetsListener(layout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}