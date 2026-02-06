package com.inmobi.media;

import android.content.ContentValues;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.oc  reason: case insensitive filesystem */
public final class C5952oc extends C5794e4 {
    public C5952oc() {
        super("telemetry", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, eventType TEXT NOT NULL, payload TEXT NOT NULL, eventSource TEXT NOT NULL, ts TEXT NOT NULL)");
    }

    public final Object a(ContentValues contentValues) {
        C8255OooO0o0.OooOOO0(contentValues, "contentValues");
        String asString = contentValues.getAsString("eventType");
        String asString2 = contentValues.getAsString("payload");
        String asString3 = contentValues.getAsString("eventSource");
        String asString4 = contentValues.getAsString("ts");
        C8255OooO0o0.OooOO0o(asString4, "getAsString(...)");
        long parseLong = Long.parseLong(asString4);
        C8255OooO0o0.OooOO0(asString);
        C8255OooO0o0.OooOO0(asString3);
        C5967pc pcVar = new C5967pc(asString, asString2, asString3);
        pcVar.f4420b = parseLong;
        Integer asInteger = contentValues.getAsInteger("id");
        C8255OooO0o0.OooOO0o(asInteger, "getAsInteger(...)");
        pcVar.c = asInteger.intValue();
        return pcVar;
    }

    public final ContentValues b(Object obj) {
        C5967pc pcVar = (C5967pc) obj;
        C8255OooO0o0.OooOOO0(pcVar, "item");
        ContentValues contentValues = new ContentValues();
        contentValues.put("eventType", pcVar.a);
        contentValues.put("payload", pcVar.a());
        contentValues.put("eventSource", pcVar.e);
        contentValues.put("ts", String.valueOf(pcVar.f4420b));
        return contentValues;
    }
}
