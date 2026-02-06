package com.inmobi.media;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.inmobi.media.v3  reason: case insensitive filesystem */
public final class C6042v3 {
    public static final C6042v3 a = new C6042v3();

    /* renamed from: b  reason: collision with root package name */
    public static final SQLiteDatabase f4581b;
    public static final Object c = new Object();

    static {
        try {
            f4581b = new C6028u3(Kb.d()).getWritableDatabase();
        } catch (Exception unused) {
        }
    }

    public static final int a(@NotNull String str, @Nullable ContentValues contentValues, @Nullable String str2, @Nullable String[] strArr) {
        C8255OooO0o0.OooOOO0(str, "tableName");
        synchronized (c) {
            long a2 = a(str, contentValues);
            if (a2 == -1) {
                int b2 = b(str, contentValues, str2, strArr);
                return b2;
            }
            int i = (int) a2;
            return i;
        }
    }

    public static final int b(@NotNull String str, @Nullable ContentValues contentValues, @Nullable String str2, @Nullable String[] strArr) {
        int updateWithOnConflict;
        C8255OooO0o0.OooOOO0(str, "tableName");
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = f4581b;
            updateWithOnConflict = sQLiteDatabase != null ? sQLiteDatabase.updateWithOnConflict(str, contentValues, str2, strArr, 4) : -1;
        }
        return updateWithOnConflict;
    }

    @NotNull
    public static final List<ContentValues> b(@NotNull String str, @Nullable String[] strArr, @Nullable String str2, @Nullable String[] strArr2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        Cursor query;
        Throwable th;
        String str7 = str;
        C8255OooO0o0.OooOOO0(str, "tableName");
        synchronized (c) {
            try {
                SQLiteDatabase sQLiteDatabase = f4581b;
                query = sQLiteDatabase != null ? sQLiteDatabase.query(str, strArr, str2, strArr2, str3, str4, str5, str6) : null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (query == null) {
            return EmptyList.INSTANCE;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (query.moveToFirst()) {
                do {
                    ContentValues contentValues = new ContentValues();
                    DatabaseUtils.cursorRowToContentValues(query, contentValues);
                    arrayList.add(contentValues);
                } while (query.moveToNext());
            }
            C8255OooO0o0.OooOOo0(query, (Throwable) null);
            return arrayList;
        } catch (Throwable th3) {
            Throwable th4 = th3;
            C8255OooO0o0.OooOOo0(query, th);
            throw th4;
        }
    }

    public static final long a(@NotNull String str, @Nullable ContentValues contentValues) {
        long insertWithOnConflict;
        C8255OooO0o0.OooOOO0(str, "tableName");
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = f4581b;
            insertWithOnConflict = sQLiteDatabase != null ? sQLiteDatabase.insertWithOnConflict(str, (String) null, contentValues, 4) : -1;
        }
        return insertWithOnConflict;
    }

    public static final int a(@NotNull String str, @Nullable String str2, @Nullable String[] strArr) {
        int delete;
        C8255OooO0o0.OooOOO0(str, "tableName");
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = f4581b;
            delete = sQLiteDatabase != null ? sQLiteDatabase.delete(str, str2, strArr) : 0;
        }
        return delete;
    }

    public static final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "tableName");
        String str2 = "DROP TABLE IF EXISTS \"" + str + '\"';
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = f4581b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str2);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void a(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "tableName");
        C8255OooO0o0.OooOOO0(str2, "tableSchema");
        String str3 = "CREATE TABLE IF NOT EXISTS " + str + str2 + ';';
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = f4581b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str3);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static final int a(@NotNull String str, @Nullable String[] strArr, @Nullable String str2, @Nullable String[] strArr2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        Cursor cursor;
        Throwable th;
        int columnIndex;
        String str7 = str;
        C8255OooO0o0.OooOOO0(str, "tableName");
        synchronized (c) {
            try {
                SQLiteDatabase sQLiteDatabase = f4581b;
                if (sQLiteDatabase != null) {
                    cursor = sQLiteDatabase.query(str, new String[]{"COUNT(*) AS count"}, str2, strArr2, str3, str4, str5, str6);
                } else {
                    cursor = null;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int i = 0;
        if (cursor != null) {
            try {
                if (cursor.moveToFirst() && (columnIndex = cursor.getColumnIndex("count")) >= 0) {
                    i = cursor.getInt(columnIndex);
                }
                try {
                    C8255OooO0o0.OooOOo0(cursor, (Throwable) null);
                } catch (Exception unused) {
                }
            } catch (Throwable th3) {
                Throwable th4 = th3;
                C8255OooO0o0.OooOOo0(cursor, th);
                throw th4;
            }
        }
        return i;
    }
}
