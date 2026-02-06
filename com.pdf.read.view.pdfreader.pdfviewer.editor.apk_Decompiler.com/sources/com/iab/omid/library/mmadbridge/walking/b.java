package com.iab.omid.library.mmadbridge.walking;

import com.iab.omid.library.mmadbridge.walking.async.b;
import com.iab.omid.library.mmadbridge.walking.async.c;
import com.iab.omid.library.mmadbridge.walking.async.d;
import com.iab.omid.library.mmadbridge.walking.async.e;
import com.iab.omid.library.mmadbridge.walking.async.f;
import java.util.HashSet;
import org.json.JSONObject;

public class b implements b.C0120b {
    private JSONObject a;

    /* renamed from: b  reason: collision with root package name */
    private final c f4286b;

    public b(c cVar) {
        this.f4286b = cVar;
    }

    public JSONObject a() {
        return this.a;
    }

    public void b() {
        this.f4286b.b(new d(this));
    }

    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public void b(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f4286b.b(new f(this, hashSet, jSONObject, j));
    }

    public void a(JSONObject jSONObject, HashSet<String> hashSet, long j) {
        this.f4286b.b(new e(this, hashSet, jSONObject, j));
    }
}
