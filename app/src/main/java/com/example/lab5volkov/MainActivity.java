package com.example.lab5volkov;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Space;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Створюємо головний LinearLayout
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setBackgroundColor(Color.parseColor("#9BA8B1")); // app_background
        layout.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
        ));

        // Відсотки висоти через weight
        float topBottomSpace = 0.06f; // 6%
        float buttonHeight = 0.2f;    // 20%
        float spaceBetween = 0.02f;   // 2%

        // Верхній відступ
        Space topSpace = new Space(this);
        LinearLayout.LayoutParams spaceParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, topBottomSpace);
        layout.addView(topSpace, spaceParams);

        // Створюємо кнопки
        layout.addView(createButton("Відкрити SecondActivity", SecondActivity.class, buttonHeight, layout));
        layout.addView(createSpace(spaceBetween, layout));
        layout.addView(createButton("Відкрити ThirdActivity", ThirdActivity.class, buttonHeight, layout));
        layout.addView(createSpace(spaceBetween, layout));
        layout.addView(createButton("Відкрити FourthActivity", FourthActivity.class, buttonHeight, layout));
        layout.addView(createSpace(spaceBetween, layout));
        layout.addView(createButton("Відкрити FifthActivity", FifthActivity.class, buttonHeight, layout));

        // Нижній відступ
        Space bottomSpace = new Space(this);
        layout.addView(bottomSpace, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, topBottomSpace));

        // Встановлюємо layout як контент
        setContentView(layout);
    }

    // Метод для створення кнопки
    private Button createButton(String text, Class<?> activityClass, float weight, LinearLayout parent) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setBackgroundColor(Color.parseColor("#F24A4D4A")); // button_color

        // Розміри кнопки через weight
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, weight);
        params.width = (int) (getResources().getDisplayMetrics().widthPixels * 0.75); // 75% ширини
        params.gravity = Gravity.CENTER_HORIZONTAL;
        button.setLayoutParams(params);

        button.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, activityClass)));

        return button;
    }

    private Space createSpace(float weight, LinearLayout parent) {
        Space space = new Space(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, weight);
        space.setLayoutParams(params);
        return space;
    }
}