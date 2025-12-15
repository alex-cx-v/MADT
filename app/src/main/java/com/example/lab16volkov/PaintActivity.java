package com.example.lab16volkov;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;

public class PaintActivity extends AppCompatActivity {

    static final int MENU_COLOR_WHITE = Menu.FIRST + 1;
    static final int MENU_COLOR_BLACK = Menu.FIRST + 4;
    static final int MENU_NEW_IMAGE = Menu.FIRST + 2;
    static final int MENU_SAVE = Menu.FIRST + 3;

    PaintView paintView;
    private int previousColor = Color.BLACK;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        paintView = new PaintView(this);
        paintView.set_line_color(previousColor);
        setContentView(paintView);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        menu.add(Menu.NONE, MENU_COLOR_WHITE, Menu.NONE, "Гумка");
        menu.add(Menu.NONE, MENU_COLOR_BLACK, Menu.NONE, "Повернути колір");
        menu.add(Menu.NONE, MENU_NEW_IMAGE, Menu.NONE, "Очистити");
        menu.add(Menu.NONE, MENU_SAVE, Menu.NONE, "Зберегти рисунок");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case MENU_COLOR_WHITE:
                previousColor = paintView.get_line_color();
                paintView.set_line_color(Color.WHITE);
                return true;

            case MENU_COLOR_BLACK:
                paintView.set_line_color(Color.BLACK);
                previousColor = Color.BLACK;
                return true;

            case MENU_NEW_IMAGE:
                paintView.clear();
                return true;

            case MENU_SAVE:
                paintView.save_image();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}