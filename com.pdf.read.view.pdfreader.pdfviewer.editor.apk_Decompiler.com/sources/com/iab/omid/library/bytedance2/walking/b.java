package com.iab.omid.library.bytedance2.walking;

import com.iab.omid.library.bytedance2.walking.async.b;
import com.iab.omid.library.bytedance2.walking.async.c;
import com.iab.omid.library.bytedance2.walking.async.d;
import com.iab.omid.library.bytedance2.walking.async.e;
import com.iab.omid.library.bytedance2.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

public class b implements b.C0108b {
    private JSONObject a;

    /* renamed from: b  reason: collision with root package name */
    private final c f4208b;

    public b(c cVar) {
        this.f4208b = cVar;
    }

    public JSONObject a() {
        return this.a;
    }

    public void b() {
        this.f4208b.b(new d(this));
    }

    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f4208b.b(new f(this, hashSet, jSONObject, j));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f4208b.b(new e(this, hashSet, jSONObject, j));
    }
}
