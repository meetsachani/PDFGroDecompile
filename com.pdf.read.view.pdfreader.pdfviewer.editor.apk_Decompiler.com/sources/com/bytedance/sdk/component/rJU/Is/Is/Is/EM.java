package com.bytedance.sdk.component.rJU.Is.Is.Is;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.sdk.component.rJU.Is.Da;
import com.bytedance.sdk.component.rJU.Is.Is.Is.Is.Is;
import com.bytedance.sdk.component.rJU.Is.Is.Is.Is.bTR;
import com.bytedance.sdk.component.rJU.Is.Is.Is.Is.rJU;
import java.util.ArrayList;
import java.util.Iterator;

public class EM extends SQLiteOpenHelper {
    final Context Is;

    public EM(Context context) {
        super(context, "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.Is = context;
    }

    private ArrayList<String> Eq(SQLiteDatabase sQLiteDatabase) {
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
        } catch (Exception unused) {
        }
        return arrayList;
    }

    private void Is(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(Is.vDE(Da.bTR().EM().vDE()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.rJU.Is.Is.Is.Is.EM.Eq(Da.bTR().EM().Is()));
        sQLiteDatabase.execSQL(bTR.Eq(Da.bTR().EM().EM()));
        sQLiteDatabase.execSQL(rJU.Is(Da.bTR().EM().eV()));
        sQLiteDatabase.execSQL(com.bytedance.sdk.component.rJU.Is.rJU.rJU.vDE());
    }

    private void vDE(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> Eq = Eq(sQLiteDatabase);
        if (Eq != null && Eq.size() > 0) {
            Iterator<String> it2 = Eq.iterator();
            while (it2.hasNext()) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it2.next() + " ;");
            }
        }
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            Is(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            try {
                vDE(sQLiteDatabase);
                Is(sQLiteDatabase);
            } catch (Throwable unused) {
            }
        } else {
            Is(sQLiteDatabase);
        }
    }
}
