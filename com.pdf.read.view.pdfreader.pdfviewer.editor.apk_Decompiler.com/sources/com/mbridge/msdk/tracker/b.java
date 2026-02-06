package com.mbridge.msdk.tracker;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

class b extends SQLiteOpenHelper {
    private final String a;

    public b(Context context, String str, String str2) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 2);
        this.a = str2;
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!y.b((Object) sQLiteDatabase)) {
            try {
                sQLiteDatabase.execSQL(String.format(i.i, new Object[]{this.a}));
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "create table error", e);
                }
            }
        }
    }

    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (!y.b((Object) sQLiteDatabase)) {
            try {
                sQLiteDatabase.execSQL(String.format(i.j, new Object[]{this.a}));
                sQLiteDatabase.execSQL(String.format(i.i, new Object[]{this.a}));
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "downgrade table error", e);
                }
            }
        }
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (!y.b((Object) sQLiteDatabase)) {
            try {
                sQLiteDatabase.execSQL(String.format(i.j, new Object[]{this.a}));
                sQLiteDatabase.execSQL(String.format(i.i, new Object[]{this.a}));
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "upgrade table error", e);
                }
            }
        }
    }
}
