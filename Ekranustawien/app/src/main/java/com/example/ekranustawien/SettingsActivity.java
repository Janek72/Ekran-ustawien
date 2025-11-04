package com.example.ekranustawien;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

public class SettingsActivity extends AppCompatActivity {

    EditText editTextName;
    Switch switchNotifications;
    Button buttonSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        editTextName = findViewById(R.id.editTextName);
        switchNotifications = findViewById(R.id.switchNotifications);
        buttonSave = findViewById(R.id.buttonSave);

        SharedPreferences prefs = getSharedPreferences("ustawienia", MODE_PRIVATE);
        editTextName.setText(prefs.getString("imie", ""));
        switchNotifications.setChecked(prefs.getBoolean("powiadomienia", false));

        buttonSave.setOnClickListener(v -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("imie", editTextName.getText().toString());
            editor.putBoolean("powiadomienia", switchNotifications.isChecked());
            editor.apply();
            Toast.makeText(this, "Zapisano ustawienia", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
