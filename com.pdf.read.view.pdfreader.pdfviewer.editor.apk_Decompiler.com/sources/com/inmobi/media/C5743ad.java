package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.ad  reason: case insensitive filesystem */
public final class C5743ad {
    public static final List h = OooOO0O.o00Ooo("image/jpeg", "image/png", "image/jpg");
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4460b;
    public String c = null;
    public final String d;
    public final ArrayList e;
    public final ArrayList f;
    public boolean g;

    public C5743ad(int i, int i2, String str) {
        this.a = i;
        this.f4460b = i2;
        this.d = str;
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    public final ArrayList a(int i) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            Zc zc = (Zc) it2.next();
            if (zc.a == i) {
                arrayList.add(zc);
            }
        }
        return arrayList;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.d;
            if (str != null) {
                jSONObject.put("id", str);
            }
            jSONObject.put("width", this.a);
            jSONObject.put("height", this.f4460b);
            jSONObject.put("clickThroughUrl", this.c);
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = this.e.iterator();
            while (it2.hasNext()) {
                jSONArray.put(((Zc) it2.next()).toString());
            }
            jSONObject.put("resources", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator it3 = this.f.iterator();
            while (it3.hasNext()) {
                jSONArray2.put(((C6033u8) it3.next()).toString());
            }
            jSONObject.put("trackers", jSONArray2);
            String jSONObject2 = jSONObject.toString();
            C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
            return jSONObject2;
        } catch (JSONException e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
            return "";
        }
    }

    public final ArrayList a(String str) {
        C8255OooO0o0.OooOOO0(str, "trackerEventType");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.f.iterator();
        while (it2.hasNext()) {
            C6033u8 u8Var = (C6033u8) it2.next();
            if (C8255OooO0o0.OooO0o(u8Var.f4576b, str)) {
                arrayList.add(u8Var);
            }
        }
        return arrayList;
    }
}
