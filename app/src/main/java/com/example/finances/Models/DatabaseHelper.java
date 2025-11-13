package com.example.finances.Models;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "crypto.db";
    public static final int DB_VERSION = 1;

    public static final String TABLE_EXCHANGE = "exchanges";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String CREATE_TABLE = "CREATE TABLE " + TABLE_EXCHANGE + " (" +
                "id INTEGER PRIMARY KEY, " +
                "type TEXT, " +
                "asset_class TEXT, " +
                "locale TEXT, " +
                "name TEXT, " +
                "url TEXT )";

        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EXCHANGE);
        onCreate(db);
    }

    // CREATE
    public long insertExchange(Exchange ex) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues v = new ContentValues();
        v.put("id", ex.getId());
        v.put("type", ex.getType());
        v.put("asset_class", ex.getAsset_class());
        v.put("locale", ex.getLocale());
        v.put("name", ex.getName());
        v.put("url", ex.getUrl());

        long res = db.insertWithOnConflict(TABLE_EXCHANGE, null, v, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
        return res;
    }

    // READ ALL
    public List<Exchange> getAllExchanges() {
        List<Exchange> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_EXCHANGE, null);

        if (cursor.moveToFirst()) {
            do {
                Exchange ex = new Exchange();
                ex.setId(cursor.getInt(0));
                ex.setType(cursor.getString(1));
                ex.setAsset_class(cursor.getString(2));
                ex.setLocale(cursor.getString(3));
                ex.setName(cursor.getString(4));
                ex.setUrl(cursor.getString(5));

                list.add(ex);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // READ BY ID
    public Exchange getExchangeById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_EXCHANGE + " WHERE id = ?", new String[]{String.valueOf(id)});

        if (c.moveToFirst()) {
            Exchange ex = new Exchange();
            ex.setId(c.getInt(0));
            ex.setType(c.getString(1));
            ex.setAsset_class(c.getString(2));
            ex.setLocale(c.getString(3));
            ex.setName(c.getString(4));
            ex.setUrl(c.getString(5));

            c.close();
            db.close();
            return ex;
        }

        c.close();
        db.close();
        return null;
    }

    // UPDATE
    public int updateExchange(Exchange ex) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues v = new ContentValues();
        v.put("type", ex.getType());
        v.put("asset_class", ex.getAsset_class());
        v.put("locale", ex.getLocale());
        v.put("name", ex.getName());
        v.put("url", ex.getUrl());

        int rows = db.update(TABLE_EXCHANGE, v, "id = ?", new String[]{String.valueOf(ex.getId())});
        db.close();
        return rows;
    }

    // DELETE
    public int deleteExchange(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_EXCHANGE, "id = ?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    // DELETE ALL
    public void deleteAll() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_EXCHANGE);
        db.close();
    }
}