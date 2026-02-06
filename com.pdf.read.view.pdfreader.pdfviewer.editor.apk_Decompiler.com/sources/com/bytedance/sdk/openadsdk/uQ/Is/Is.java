package com.bytedance.sdk.openadsdk.uQ.Is;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.bytedance.sdk.component.utils.ySz;
import java.util.ArrayList;
import java.util.Iterator;

public class Is extends SQLiteOpenHelper {
    private static volatile Is vDE;
    final Context Is;

    private Is(Context context) {
        super(context, "pag_monitor.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.Is = context;
    }

    private static Is Eq() {
        if (vDE == null) {
            synchronized (Is.class) {
                try {
                    if (vDE == null) {
                        vDE = new Is(com.bytedance.sdk.openadsdk.uQ.Is.Is());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public static SQLiteDatabase Is() {
        try {
            Is Eq = Eq();
            if (Eq == null) {
                return null;
            }
            SQLiteDatabase writableDatabase = Eq.getWritableDatabase();
            if (writableDatabase.isOpen()) {
                return writableDatabase;
            }
            return null;
        } catch (Throwable th) {
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    public static SQLiteDatabase vDE() {
        try {
            Is Eq = Eq();
            if (Eq == null) {
                return null;
            }
            SQLiteDatabase readableDatabase = Eq.getReadableDatabase();
            if (readableDatabase.isOpen()) {
                return readableDatabase;
            }
            return null;
        } catch (Throwable th) {
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS monitor_table (_id INTEGER PRIMARY KEY AUTOINCREMENT,sdk_version TEXT ,scene TEXT ,start_count INTEGER default 0 , success_count INTEGER default 0  , fail_count INTEGER default 0  , rit TEXT  , tag TEXT  , label TEXT  , timestamp INTEGER default 0 ,mediation TEXT  , is_init INTEGER , extra TEXT )");
        } catch (Throwable th) {
            Log.e("MonitorSQLiteOpenHelper", th.getMessage());
        }
    }

    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            try {
                Is(sQLiteDatabase);
                onCreate(sQLiteDatabase);
            } catch (Throwable unused) {
            }
        } else {
            onCreate(sQLiteDatabase);
        }
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    private void Is(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> vDE2 = vDE(sQLiteDatabase);
        if (vDE2 != null && vDE2.size() > 0) {
            Iterator<String> it2 = vDE2.iterator();
            while (it2.hasNext()) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it2.next() + " ;");
            }
        }
    }

    private ArrayList<String> vDE(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", (String[]) null);
            if (rawQuery != null) {
                while (rawQuery.moveToNext()) {
                    String string = rawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                rawQuery.close();
            }
        } catch (Exception e) {
            ySz.Eq("MonitorSQLiteOpenHelper", e.getMessage());
        }
        return arrayList;
    }
}
