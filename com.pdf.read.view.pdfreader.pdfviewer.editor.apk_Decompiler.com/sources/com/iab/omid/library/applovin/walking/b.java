package com.iab.omid.library.applovin.walking;

import com.iab.omid.library.applovin.walking.async.b;
import com.iab.omid.library.applovin.walking.async.c;
import com.iab.omid.library.applovin.walking.async.d;
import com.iab.omid.library.applovin.walking.async.e;
import com.iab.omid.library.applovin.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

public class b implements b.C0104b {
    private JSONObject a;

    /* renamed from: b  reason: collision with root package name */
    private final c f4183b;

    public b(c cVar) {
        this.f4183b = cVar;
    }

    public JSONObject a() {
        return this.a;
    }

    public void b() {
        this.f4183b.b(new d(this));
    }

    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f4183b.b(new f(this, hashSet, jSONObject, j));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f4183b.b(new e(this, hashSet, jSONObject, j));
    }
}
