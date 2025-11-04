package com.example.ekranustawien;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView textViewGreeting;
    Button buttonSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewGreeting = findViewById(R.id.textViewGreeting);
        buttonSettings = findViewById(R.id.buttonSettings);

        SharedPreferences prefs = getSharedPreferences("ustawienia", MODE_PRIVATE);
        String name = prefs.getString("imie", null);

        if (name == null || name.isEmpty()) {
            textViewGreeting.setText("Witaj, gościu!");
        } else {
            textViewGreeting.setText("Witaj, " + name + "!");
        }

        buttonSettings.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }
}
