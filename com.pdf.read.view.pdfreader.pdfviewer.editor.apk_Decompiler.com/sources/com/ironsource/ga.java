package com.ironsource;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ga {
    @NotNull
    public static final a a = new a((C8263OyIbF7L6XB) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final Object f4792b = new Object();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    @Nullable
    public final SQLiteDatabase a(@NotNull SQLiteOpenHelper sQLiteOpenHelper) {
        C8255OooO0o0.OooOOO0(sQLiteOpenHelper, "sqliteOpenHelper");
        return a(this, false, sQLiteOpenHelper, 1, (Object) null);
    }

    public static /* synthetic */ SQLiteDatabase a(ga gaVar, boolean z, SQLiteOpenHelper sQLiteOpenHelper, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return gaVar.a(z, sQLiteOpenHelper);
    }

    @Nullable
    public final SQLiteDatabase a(boolean z, @NotNull SQLiteOpenHelper sQLiteOpenHelper) {
        SQLiteDatabase sQLiteDatabase;
        C8255OooO0o0.OooOOO0(sQLiteOpenHelper, "sqliteOpenHelper");
        synchronized (f4792b) {
            if (z) {
                try {
                    sQLiteDatabase = sQLiteOpenHelper.getWritableDatabase();
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                sQLiteDatabase = sQLiteOpenHelper.getReadableDatabase();
            }
        }
        return sQLiteDatabase;
    }
}
