package com.apm.insight.e.a;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.c;
import com.apm.insight.runtime.j;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.HashMap;

public abstract class a<T> {
    protected final String a;

    /* renamed from: b  reason: collision with root package name */
    private String f3177b = "_id";

    public a(String str) {
        this.a = str;
    }

    public abstract ContentValues a(T t);

    public abstract HashMap<String, String> a();

    public final void a(SQLiteDatabase sQLiteDatabase) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE TABLE ");
            sb.append(this.a);
            sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
            HashMap<String, String> a2 = a();
            for (String next : a2.keySet()) {
                sb.append(next);
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb.append(a2.get(next));
                sb.append(",");
            }
            sb.delete(sb.length() - 1, sb.length());
            sb.append(")");
            sQLiteDatabase.execSQL(sb.toString());
        } catch (Throwable th) {
            c.a();
            j.a(th, "NPTH_CATCH");
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase, T t) {
        if (sQLiteDatabase != null && t != null) {
            try {
                sQLiteDatabase.insert(this.a, (String) null, a(t));
            } catch (Throwable th) {
                com.apm.insight.a.b(th);
            }
        }
    }
}
