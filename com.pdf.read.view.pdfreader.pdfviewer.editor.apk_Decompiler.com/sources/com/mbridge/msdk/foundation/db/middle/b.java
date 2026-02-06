package com.mbridge.msdk.foundation.db.middle;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.k;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

public class b {
    /* access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.buffer.a a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public k f5540b;

    public class a implements Runnable {
        final /* synthetic */ boolean a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.same.buffer.a f5541b;

        public a(boolean z, com.mbridge.msdk.foundation.same.buffer.a aVar) {
            this.a = z;
            this.f5541b = aVar;
        }

        public void run() {
            if (this.a && b.this.f5540b != null) {
                for (String next : this.f5541b.a()) {
                    b.this.f5540b.a(next, b.this.a.a(next));
                }
            }
        }
    }

    /* renamed from: com.mbridge.msdk.foundation.db.middle.b$b  reason: collision with other inner class name */
    public static class C0171b {
        /* access modifiers changed from: private */
        public static b a = new b((a) null);
    }

    public /* synthetic */ b(a aVar) {
        this();
    }

    private b() {
        this.a = new com.mbridge.msdk.foundation.same.buffer.a(1000);
        try {
            k a2 = k.a((f) g.a(c.m().d()));
            this.f5540b = a2;
            a(a2.a(), false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void a(JSONObject jSONObject, boolean z) {
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            com.mbridge.msdk.foundation.same.buffer.a aVar = new com.mbridge.msdk.foundation.same.buffer.a(100);
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                this.a.a(next, optJSONObject);
                aVar.a(next, optJSONObject);
            }
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(z, aVar));
        }
    }

    public JSONArray b() {
        return new JSONArray(this.a.a());
    }

    public static b a() {
        return C0171b.a;
    }

    public JSONObject a(String str) {
        k kVar;
        JSONObject a2 = this.a.a(str);
        if (a2 != null || (kVar = this.f5540b) == null) {
            return a2;
        }
        JSONObject b2 = kVar.b(str);
        if (b2 != null) {
            this.a.a(str, b2);
        }
        return b2;
    }
}
