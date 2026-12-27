package com.vaquisha.tiendaelectronica;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class Database extends SQLiteOpenHelper {
    public Database(Context context) {
        super(context, "accounts.db", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS accounts (id INTEGER PRIMARY KEY, email TEXT NOT NULL UNIQUE COLLATE NOCASE, password TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS accounts");
        onCreate(db);
    }

    public boolean register(String email, String password) {
        ContentValues values = new ContentValues();
        values.put("email", email);
        values.put("password", password);
        return getWritableDatabase().insertWithOnConflict("accounts", null, values, SQLiteDatabase.CONFLICT_IGNORE) != -1;
    }

    public boolean login(String email, String password) {
        try (Cursor c = getReadableDatabase().
                rawQuery("SELECT id FROM accounts WHERE email = ? AND password = ?", new String[]{email, password})) {
            return c.moveToFirst();
        }
    }
}
