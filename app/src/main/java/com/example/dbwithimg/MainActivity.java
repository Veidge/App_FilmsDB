package com.example.dbwithimg;

import android.os.Bundle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText name, age;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.name);
        age = findViewById(R.id.age);
    }

    public void nextActivity(View view) {
        String user_name = name.getText().toString();
        int user_age = Integer.parseInt(age.getText().toString());

        Intent intent = new Intent(this, MainActivity2.class);
        intent.putExtra("user_name", user_name);
        intent.putExtra("user_age", user_age);
        startActivity(intent);
    }
}
