package com.example.dbwithimg;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {

    TextView record, filmCount;
    ArrayList<Movies> movies = new ArrayList<Movies>();
    ListView filmTable;
    DatabaseHelper databaseHelper;
    SQLiteDatabase db;
    Cursor userCursor;
    CursorAdapter userAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        Toolbar toolbar =findViewById(R.id.toolbar);
        toolbar.setTitle("");
        setSupportActionBar(toolbar);

        record = findViewById(R.id.record);
        filmTable = findViewById(R.id.filmTable);

        Bundle arguments = getIntent().getExtras();
        String user_name = arguments.getString("user_name");

        databaseHelper = new DatabaseHelper(getApplicationContext());

        MoviesAdapter moviesAdapter = new MoviesAdapter(this, R.layout.list_item, movies);
        filmTable.setAdapter(moviesAdapter);

        AdapterView.OnItemClickListener itemListener = new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Movies selectedMovie = (Movies) parent.getItemAtPosition(position);
//                Toast.makeText(getApplicationContext(), "Вы записаны на фильм '" + selectedMovie.getName() + "'!", Toast.LENGTH_SHORT).show();
                record.setText("Здравствуйте " + user_name + "! Вы записаны на фильм '" + selectedMovie.getName() + "'");
            }
        };

        filmTable.setOnItemClickListener(itemListener);
    }

    @Override
    public void onResume() {
        super.onResume();
        db = databaseHelper.getReadableDatabase();
        filmCount = findViewById(R.id.filmCount);

        Bundle arguments = getIntent().getExtras();
        int user_age = arguments.getInt("user_age");

        userCursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE, null);

        movies.clear();

        while (userCursor.moveToNext()) {
            int nameIndex = userCursor.getColumnIndex(DatabaseHelper.COLUMN_NAME);
            int imgIndex = userCursor.getColumnIndex(DatabaseHelper.COLUMN_IMG);
            int ratingIndex = userCursor.getColumnIndex(DatabaseHelper.COLUMN_RATING);
            int censorIndex = userCursor.getColumnIndex(DatabaseHelper.COLUMN_CENSOR);
            int descriptionIndex = userCursor.getColumnIndex(DatabaseHelper.COLUMN_DESCRIPTION);

            if (user_age >= userCursor.getInt(censorIndex)) {
                Movies movie = new Movies(
                        userCursor.getString(nameIndex),
                        userCursor.getDouble(ratingIndex),
                        userCursor.getInt(censorIndex),
                        userCursor.getInt(imgIndex),
                        userCursor.getString(descriptionIndex)
                );
                movies.add(movie);
            }
        }

        int count = filmTable.getAdapter().getCount();
        filmCount.setText("Фильмов показано: " + count + " / " + userCursor.getCount());
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.add_settings) {
            Intent intent1 = new Intent(this, MainActivity3.class);
            startActivity(intent1);
            return true;
        } else if (id == R.id.exit_settings) {
            Intent intent2 = new Intent(this, MainActivity.class);
            startActivity(intent2);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
