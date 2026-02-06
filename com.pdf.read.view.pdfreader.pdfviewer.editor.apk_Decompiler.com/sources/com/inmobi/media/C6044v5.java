package com.inmobi.media;

import android.content.ContentValues;
import com.google.android.gms.measurement.AppMeasurement;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.v5  reason: case insensitive filesystem */
public final class C6044v5 extends C5794e4 {
    public C6044v5() {
        super(AppMeasurement.CRASH_ORIGIN, "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, componentType TEXT NOT NULL, eventId TEXT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, ts TEXT NOT NULL)");
    }

    public final Object a(ContentValues contentValues) {
        C8255OooO0o0.OooOOO0(contentValues, "contentValues");
        String asString = contentValues.getAsString("eventId");
        String asString2 = contentValues.getAsString("eventType");
        String asString3 = contentValues.getAsString("componentType");
        String asString4 = contentValues.getAsString("payload");
        String asString5 = contentValues.getAsString("ts");
        C8255OooO0o0.OooOO0o(asString5, "getAsString(...)");
        long parseLong = Long.parseLong(asString5);
        C8255OooO0o0.OooOO0(asString);
        C8255OooO0o0.OooOO0(asString3);
        C8255OooO0o0.OooOO0(asString2);
        C6072x5 x5Var = new C6072x5(asString, asString3, asString2, asString4);
        x5Var.f4420b = parseLong;
        Integer asInteger = contentValues.getAsInteger("id");
        C8255OooO0o0.OooOO0o(asInteger, "getAsInteger(...)");
        x5Var.c = asInteger.intValue();
        return x5Var;
    }

    public final ContentValues b(Object obj) {
        C6072x5 x5Var = (C6072x5) obj;
        C8255OooO0o0.OooOOO0(x5Var, "item");
        ContentValues contentValues = new ContentValues();
        contentValues.put("eventId", x5Var.e);
        contentValues.put("componentType", x5Var.f);
        contentValues.put("eventType", x5Var.a);
        contentValues.put("payload", x5Var.a());
        contentValues.put("ts", String.valueOf(x5Var.f4420b));
        return contentValues;
    }
}
