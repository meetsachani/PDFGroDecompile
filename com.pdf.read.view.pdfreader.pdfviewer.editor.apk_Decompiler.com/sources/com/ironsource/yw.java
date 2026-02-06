package com.ironsource;

import java.util.HashMap;
import org.json.JSONObject;

public class yw {
    private HashMap<String, Boolean> a = new a();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f5369b = 4;
    /* access modifiers changed from: private */
    public int c = 4;

    public class a extends HashMap<String, Boolean> {
        public a() {
            boolean z = false;
            put(ch.k, Boolean.valueOf(yw.this.f5369b == 0));
            put(ch.l, Boolean.valueOf(yw.this.c == 0 ? true : z));
            Boolean bool = Boolean.FALSE;
            put(ch.m, bool);
            put(ch.n, bool);
        }
    }

    public JSONObject a() {
        return new JSONObject(this.a);
    }

    public void a(String str, int i, boolean z) {
        boolean z2 = false;
        if (this.a.containsKey(str)) {
            this.a.put(str, Boolean.valueOf(i == 0));
        }
        this.a.put(ch.m, Boolean.valueOf(z));
        if ((this.a.get(ch.l).booleanValue() || this.a.get(ch.k).booleanValue()) && this.a.get(ch.m).booleanValue()) {
            z2 = true;
        }
        this.a.put(ch.n, Boolean.valueOf(z2));
    }
}
