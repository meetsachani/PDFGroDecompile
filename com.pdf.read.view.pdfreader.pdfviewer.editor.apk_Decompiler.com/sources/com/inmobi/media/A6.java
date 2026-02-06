package com.inmobi.media;

import android.content.ContentValues;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class A6 extends R1 {

    /* renamed from: b  reason: collision with root package name */
    public C5855i5 f4330b;

    public A6() {
        super("logs_v2", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, filename TEXT NOT NULL, saveTimestamp INTEGER NOT NULL, retryCount INTEGER NOT NULL, hasLoggerFinished INTEGER NOT NULL, checkpoints INTEGER NOT NULL,lastRetryTimestamp INTEGER NOT NULL )");
    }

    public final Object a(ContentValues contentValues) {
        C8255OooO0o0.OooOOO0(contentValues, "contentValues");
        String asString = contentValues.getAsString("filename");
        Long asLong = contentValues.getAsLong("saveTimestamp");
        Integer asInteger = contentValues.getAsInteger("retryCount");
        Long asLong2 = contentValues.getAsLong("lastRetryTimestamp");
        Integer asInteger2 = contentValues.getAsInteger("checkpoints");
        Integer asInteger3 = contentValues.getAsInteger("hasLoggerFinished");
        boolean z = asInteger3 != null && asInteger3.intValue() == 1;
        C8255OooO0o0.OooOO0(asString);
        C8255OooO0o0.OooOO0(asLong);
        long longValue = asLong.longValue();
        C8255OooO0o0.OooOO0(asInteger);
        int intValue = asInteger.intValue();
        C8255OooO0o0.OooOO0(asLong2);
        long longValue2 = asLong2.longValue();
        C8255OooO0o0.OooOO0(asInteger2);
        return new C6101z6(asString, longValue, intValue, longValue2, z, asInteger2.intValue());
    }

    public final ContentValues b(Object obj) {
        C6101z6 z6Var = (C6101z6) obj;
        C8255OooO0o0.OooOOO0(z6Var, "item");
        ContentValues contentValues = new ContentValues();
        contentValues.put("filename", z6Var.a);
        contentValues.put("saveTimestamp", Long.valueOf(z6Var.f4597b));
        contentValues.put("retryCount", Integer.valueOf(z6Var.c));
        contentValues.put("lastRetryTimestamp", Long.valueOf(z6Var.d));
        contentValues.put("checkpoints", Integer.valueOf(z6Var.f));
        contentValues.put("hasLoggerFinished", Integer.valueOf(z6Var.e ? 1 : 0));
        return contentValues;
    }

    public final void a(C6101z6 z6Var) {
        C8255OooO0o0.OooOOO0(z6Var, "data");
        a("filename=\"" + z6Var.a + '\"', (String[]) null);
    }

    public final void b(C6101z6 z6Var) {
        C8255OooO0o0.OooOOO0(z6Var, "data");
        b(z6Var, OooOOO0.OooO0OO(new StringBuilder("filename=\""), z6Var.a, '\"'), (String[]) null);
        if (this.f4330b != null) {
            C5855i5.a();
        }
    }
}
