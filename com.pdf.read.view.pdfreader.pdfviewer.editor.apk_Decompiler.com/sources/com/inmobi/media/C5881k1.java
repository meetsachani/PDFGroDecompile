package com.inmobi.media;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.k1  reason: case insensitive filesystem */
public final class C5881k1 extends R1 {
    public C5881k1() {
        super("asset", "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, pending_attempts INTEGER NOT NULL, url TEXT NOT NULL, disk_uri TEXT, ts TEXT NOT NULL, created_ts TEXT NOT NULL, ttl TEXT NOT NULL, soft_ttl TEXT NOT NULL)");
    }

    public final Object a(ContentValues contentValues) {
        ContentValues contentValues2 = contentValues;
        C8255OooO0o0.OooOOO0(contentValues2, "contentValues");
        Integer asInteger = contentValues2.getAsInteger("id");
        Integer asInteger2 = contentValues2.getAsInteger("pending_attempts");
        String asString = contentValues2.getAsString("url");
        String asString2 = contentValues2.getAsString("disk_uri");
        Long asLong = contentValues2.getAsLong("ts");
        Long asLong2 = contentValues2.getAsLong("created_ts");
        Long asLong3 = contentValues2.getAsLong("ttl");
        Long asLong4 = contentValues2.getAsLong("soft_ttl");
        C8255OooO0o0.OooOO0(asInteger);
        int intValue = asInteger.intValue();
        C8255OooO0o0.OooOO0(asString);
        C8255OooO0o0.OooOO0(asInteger2);
        int intValue2 = asInteger2.intValue();
        C8255OooO0o0.OooOO0(asLong);
        long longValue = asLong.longValue();
        C8255OooO0o0.OooOO0(asLong2);
        long longValue2 = asLong2.longValue();
        C8255OooO0o0.OooOO0(asLong3);
        long longValue3 = asLong3.longValue();
        C8255OooO0o0.OooOO0(asLong4);
        return new C5864j(intValue, asString, asString2, intValue2, longValue, longValue2, longValue3, asLong4.longValue());
    }

    public final ContentValues b(Object obj) {
        C5864j jVar = (C5864j) obj;
        C8255OooO0o0.OooOOO0(jVar, "adAsset");
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(jVar.a));
        contentValues.put("url", jVar.f4515b);
        contentValues.put("disk_uri", jVar.c);
        contentValues.put("pending_attempts", Integer.valueOf(jVar.d));
        contentValues.put("ts", String.valueOf(jVar.e));
        contentValues.put("created_ts", String.valueOf(jVar.f));
        contentValues.put("ttl", String.valueOf(jVar.g));
        contentValues.put("soft_ttl", String.valueOf(jVar.h));
        return contentValues;
    }

    public final ArrayList a() {
        ArrayList a = R1.a(this, (String) null, (String[]) null, (String) null, (String) null, "created_ts DESC ", (Integer) null, 47);
        ArrayList arrayList = new ArrayList();
        for (Object next : a) {
            C5864j jVar = (C5864j) next;
            if (jVar != null && jVar.a()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C5864j jVar2 = (C5864j) it2.next();
            if (jVar2 != null) {
                arrayList2.add(jVar2);
            }
        }
        return arrayList2;
    }

    public final ArrayList b() {
        ArrayList a = R1.a(this, (String) null, (String[]) null, (String) null, (String) null, "ts ASC ", (Integer) null, 47);
        ArrayList arrayList = new ArrayList();
        for (Object next : a) {
            C5864j jVar = (C5864j) next;
            if (jVar != null && !jVar.a()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C5864j jVar2 = (C5864j) it2.next();
            if (jVar2 != null) {
                arrayList2.add(jVar2);
            }
        }
        return arrayList2;
    }

    public final C5864j a(String str) {
        C8255OooO0o0.OooOOO0(str, "remoteUrl");
        ArrayList a = R1.a(this, "url=? ", new String[]{str}, (String) null, (String) null, "created_ts DESC ", 1, 12);
        if (a.isEmpty()) {
            return null;
        }
        return (C5864j) a.get(0);
    }

    public final C5864j b(String str) {
        C8255OooO0o0.OooOOO0(str, "remoteUrl");
        ArrayList a = R1.a(this, "url=? ", new String[]{str}, (String) null, (String) null, "created_ts DESC ", 1, 12);
        if (a.isEmpty()) {
            return null;
        }
        return (C5864j) a.get(0);
    }

    public final void a(C5864j jVar) {
        C8255OooO0o0.OooOOO0(jVar, "asset");
        b(jVar, "url = ?", new String[]{jVar.f4515b.toString()});
    }
}
