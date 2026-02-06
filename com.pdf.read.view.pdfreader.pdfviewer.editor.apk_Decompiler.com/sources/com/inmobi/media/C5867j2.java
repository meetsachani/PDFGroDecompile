package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.j2  reason: case insensitive filesystem */
public final class C5867j2 extends R1 {
    public C5867j2() {
        super("click", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, ping_in_webview TEXT NOT NULL, follow_redirect TEXT NOT NULL, ts TEXT NOT NULL, track_extras TEXT, created_ts TEXT NOT NULL )");
    }

    public final Object a(ContentValues contentValues) {
        C8255OooO0o0.OooOOO0(contentValues, "contentValues");
        Integer asInteger = contentValues.getAsInteger("id");
        Integer asInteger2 = contentValues.getAsInteger("pending_attempts");
        String asString = contentValues.getAsString("url");
        Long asLong = contentValues.getAsLong("ts");
        Long asLong2 = contentValues.getAsLong("created_ts");
        Boolean asBoolean = contentValues.getAsBoolean("follow_redirect");
        Boolean asBoolean2 = contentValues.getAsBoolean("ping_in_webview");
        String asString2 = contentValues.getAsString("track_extras");
        HashMap hashMap = new HashMap();
        if (asString2 != null) {
            try {
                hashMap.putAll(a(new JSONObject(asString2)));
            } catch (Exception | JSONException unused) {
            }
        }
        C8255OooO0o0.OooOO0(asInteger);
        int intValue = asInteger.intValue();
        C8255OooO0o0.OooOO0(asString);
        C8255OooO0o0.OooOO0(asBoolean);
        boolean booleanValue = asBoolean.booleanValue();
        C8255OooO0o0.OooOO0(asBoolean2);
        boolean booleanValue2 = asBoolean2.booleanValue();
        C8255OooO0o0.OooOO0(asInteger2);
        int intValue2 = asInteger2.intValue();
        C8255OooO0o0.OooOO0(asLong);
        long longValue = asLong.longValue();
        C8255OooO0o0.OooOO0(asLong2);
        return new C5852i2(intValue, asString, hashMap, booleanValue, booleanValue2, intValue2, longValue, asLong2.longValue());
    }

    public final ContentValues b(Object obj) {
        C5852i2 i2Var = (C5852i2) obj;
        C8255OooO0o0.OooOOO0(i2Var, "click");
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(i2Var.a));
        contentValues.put("url", i2Var.f4511b);
        contentValues.put("pending_attempts", Integer.valueOf(i2Var.f));
        contentValues.put("ts", Long.valueOf(i2Var.g));
        contentValues.put("created_ts", Long.valueOf(i2Var.h));
        contentValues.put("follow_redirect", Boolean.valueOf(i2Var.d));
        contentValues.put("ping_in_webview", Boolean.valueOf(i2Var.e));
        Map map = i2Var.c;
        if (map != null && !map.isEmpty()) {
            Map map2 = i2Var.c;
            C8255OooO0o0.OooOO0O(map2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            contentValues.put("track_extras", new JSONObject(map2).toString());
        }
        return contentValues;
    }

    public final ArrayList a(int i, int i2) {
        Integer valueOf;
        if (R1.a((R1) this) == 0) {
            return new ArrayList();
        }
        if (-1 == i) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(i);
        }
        Integer num = valueOf;
        ArrayList<C5852i2> a = R1.a(this, (String) null, (String[]) null, "ts", "ts < " + (System.currentTimeMillis() - ((long) i2)), "ts ASC ", num, 3);
        ArrayList arrayList = new ArrayList();
        for (C5852i2 i2Var : a) {
            if (i2Var != null) {
                arrayList.add(i2Var);
            }
        }
        return arrayList;
    }

    public static HashMap a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            C8255OooO0o0.OooOO0(next);
            Object obj = jSONObject.get(next);
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.String");
            hashMap.put(next, (String) obj);
        }
        return hashMap;
    }
}
