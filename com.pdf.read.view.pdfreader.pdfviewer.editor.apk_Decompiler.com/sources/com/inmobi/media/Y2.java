package com.inmobi.media;

import android.content.ContentValues;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Y2 extends R1 {
    public Y2() {
        super("c_data", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, e_data TEXT NOT NULL, timestamp INTEGER NOT NULL )");
    }

    public final Object a(ContentValues contentValues) {
        C8255OooO0o0.OooOOO0(contentValues, "contentValues");
        String asString = contentValues.getAsString("e_data");
        C8255OooO0o0.OooOO0o(asString, "getAsString(...)");
        Long asLong = contentValues.getAsLong("timestamp");
        C8255OooO0o0.OooOO0o(asLong, "getAsLong(...)");
        return new Z3(asString, asLong.longValue());
    }

    public final ContentValues b(Object obj) {
        Z3 z3 = (Z3) obj;
        C8255OooO0o0.OooOOO0(z3, "data");
        ContentValues contentValues = new ContentValues();
        contentValues.put("e_data", z3.a);
        contentValues.put("timestamp", Long.valueOf(z3.f4451b));
        return contentValues;
    }
}
