package com.example.lab15volkov;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TabHost;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setTitle("TabHost Example");

        TabHost tabHost = (TabHost) findViewById(R.id.tabHost);
        tabHost.setup();

        TabHost.TabSpec tabSpec = tabHost.newTabSpec("studies");
        tabSpec.setContent(R.id.tab_studies);
        tabSpec.setIndicator("Studies");
        tabHost.addTab(tabSpec);

        tabSpec = tabHost.newTabSpec("hobbies");
        tabSpec.setContent(R.id.tab_hobbies);
        tabSpec.setIndicator("Hobbies");
        tabHost.addTab(tabSpec);

        tabSpec = tabHost.newTabSpec("about me");
        tabSpec.setContent(R.id.tab_about);
        tabSpec.setIndicator("About Me");
        tabHost.addTab(tabSpec);

        tabHost.setCurrentTab(0);

        tabHost.setOnTabChangedListener(new TabHost.OnTabChangeListener() {
            @Override
            public void onTabChanged(String tabId) {
                Toast.makeText(MainActivity.this, "Обрана вкладка: " + tabId, Toast.LENGTH_SHORT).show();
            }
        });
    }
}