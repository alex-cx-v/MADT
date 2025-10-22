package com.example.lab5volkov;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Головний контейнер
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setBackgroundColor(Color.parseColor("#9BA8B1"));
        layout.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
        ));

        // Відсотки висоти через weight
        float topBottomSpace = 0.1f;
        float buttonHeight = 0.18f;
        float spaceBetween = 0.02f;

        // ВЕРХНІЙ ВІДСТУП
        layout.addView(createSpace(topBottomSpace));

        // ВЕРХНЄ ЗОБРАЖЕННЯ
        ImageView imageView = new ImageView(this);
        imageView.setImageResource(R.drawable.blackcatjpg);
        LinearLayout.LayoutParams imgParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                0, 0.25f); // займає ~25% висоти
        imgParams.gravity = Gravity.CENTER_HORIZONTAL;
        imageView.setLayoutParams(imgParams);
        layout.addView(imageView);

        layout.addView(createSpace(spaceBetween));

        // КНОПКА-ЗОБРАЖЕННЯ
        ImageButton imageButton = new ImageButton(this);
        imageButton.setImageResource(R.drawable.blackcatpng);
        imageButton.setBackgroundColor(Color.TRANSPARENT);
        LinearLayout.LayoutParams imgBtnParams = new LinearLayout.LayoutParams(
                (int) (getResources().getDisplayMetrics().widthPixels * 0.5),
                0, buttonHeight);
        imgBtnParams.gravity = Gravity.CENTER_HORIZONTAL;
        imageButton.setLayoutParams(imgBtnParams);
        imageButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SecondActivity.class)));
        layout.addView(imageButton);

        layout.addView(createSpace(spaceBetween));

        // Звичайні кнопки
        layout.addView(createButton("Відкрити ThirdActivity", ThirdActivity.class, buttonHeight));
        layout.addView(createSpace(spaceBetween));
        layout.addView(createButton("Відкрити FourthActivity", FourthActivity.class, buttonHeight));
        layout.addView(createSpace(spaceBetween));
        layout.addView(createButton("Відкрити FifthActivity", FifthActivity.class, buttonHeight));

        // НИЖНІЙ ВІДСТУП
        layout.addView(createSpace(topBottomSpace));

        setContentView(layout);
    }

    private Button createButton(String text, Class<?> activityClass, float weight) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setBackgroundColor(Color.parseColor("#F24A4D4A"));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                (int) (getResources().getDisplayMetrics().widthPixels * 0.75),
                0, weight);
        params.gravity = Gravity.CENTER_HORIZONTAL;
        button.setLayoutParams(params);
        button.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, activityClass)));
        return button;
    }

    private Space createSpace(float weight) {
        Space space = new Space(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, weight);
        space.setLayoutParams(params);
        return space;
    }
}