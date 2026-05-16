package com.example.dbwithimg;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "movies.db";
    private static final int SCHEMA = 2;
    static final String TABLE = "films";

    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_IMG = "image";
    public static final String COLUMN_RATING = "rating";
    public static final String COLUMN_CENSOR = "censor";
    public static final String COLUMN_DESCRIPTION = "description";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, SCHEMA);
    }

    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS " + TABLE + " (" + "_id INTEGER PRIMARY KEY AUTOINCREMENT, " + COLUMN_NAME + " TEXT, " +
                COLUMN_IMG + " INTEGER, " + COLUMN_RATING + " DOUBLE, " + COLUMN_CENSOR + " INTEGER, " + COLUMN_DESCRIPTION + " TEXT);");

//        db.execSQL("DELETE FROM " + TABLE);

        db.execSQL("INSERT OR IGNORE INTO " + TABLE +
                " (" + COLUMN_NAME + ", "
                + COLUMN_IMG + ", "
                + COLUMN_RATING + ", "
                + COLUMN_CENSOR + ", "
                + COLUMN_DESCRIPTION + ") "
                + "VALUES " +
                "('Посланник', " + R.drawable.envoy + ", 6.9, 16, " +
                "'Мальчик случайно встречает представителя внеземной цивилизации — " +
                "гигантского боевого робота, за которым охотятся спецподразделения военных.'), " +
                "('Запретная зона', " + R.drawable.zapret_zone + ", 5.0, 18, " +
                "'Компания друзей делает вынужденную остановку в жутком и пустынном городе. " +
                "Как только солнце прячется за горизонт, радиоактивный город оживает. " +
                "Бесчеловечные крики сотрясают ночной воздух. " +
                "Ужас и паника охватывает путешественников. " +
                "Они здесь не одни и, похоже, им не выбраться отсюда живыми.'), " +
                "('Чебурашка 2', " + R.drawable.chebyrashka + ", 8.1, 6, " +
                "'Совместную жизнь Гены и Чебурашки нельзя назвать скучной... ');");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public SQLiteDatabase open()throws SQLException {
        return SQLiteDatabase.openDatabase(DATABASE_NAME, null, SQLiteDatabase.OPEN_READWRITE);
    }
}

