package com.example.dbwithimg;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    EditText et_1, et_2, et_3, et_4;
    DatabaseHelper sqlHelper;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        et_1 = findViewById(R.id.et_1);
        et_2 = findViewById(R.id.et_2);
        et_3 = findViewById(R.id.et_3);
        et_4 = findViewById(R.id.et_4);
    }

    public void onAdd(View view) {
        String filmName = et_1.getText().toString();
        double filmRating = Double.parseDouble(et_2.getText().toString());
        int filmAge = Integer.parseInt(et_3.getText().toString());
        String filmDesc = et_4.getText().toString();

        sqlHelper = new DatabaseHelper(this);
        try {
            db = sqlHelper.getWritableDatabase();

            db.execSQL("INSERT OR IGNORE INTO " + DatabaseHelper.TABLE +
                    " (" + DatabaseHelper.COLUMN_NAME + ", "
                    + DatabaseHelper.COLUMN_IMG + ", "
                    + DatabaseHelper.COLUMN_RATING + ", "
                    + DatabaseHelper.COLUMN_CENSOR + ", "
                    + DatabaseHelper.COLUMN_DESCRIPTION + ") "
                    + "VALUES " +
                    "('" + filmName + "', " + R.drawable.passphoto + ", '" + filmRating + "', '" + filmAge + "', '" + filmDesc +
                    "');");
            Toast.makeText(getApplicationContext(), "Фильм " + filmName + " успешно добавлен!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, MainActivity2.class);
            startActivity(intent);
        }
        catch (Exception e) {
            Toast.makeText(getApplicationContext(), "Произошла ошибка:" + e, Toast.LENGTH_SHORT).show();
        }
    }

    public void onBack(View view) {
        Intent intent = new Intent(this, MainActivity2.class);
        startActivity(intent);
    }
}
