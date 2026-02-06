package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mh;
import com.ironsource.pg;
import com.ironsource.q9;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.controller.l;
import com.ironsource.v9;
import com.ironsource.va;
import com.ironsource.w9;
import com.ironsource.x9;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public class n implements l {
    private final pg a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f5165b;

    public class a implements Runnable {
        final /* synthetic */ l.a a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f.c f5166b;

        public a(l.a aVar, f.c cVar) {
            this.a = aVar;
            this.f5166b = cVar;
        }

        public void run() {
            try {
                if (this.a != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("success", false);
                    jSONObject.put("reason", n.this.f5165b);
                    this.a.a(new f.a(this.f5166b.f(), jSONObject));
                }
            } catch (JSONException e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ x9 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ va f5167b;

        public b(x9 x9Var, va vaVar) {
            this.a = x9Var;
            this.f5167b = vaVar;
        }

        public void run() {
            this.a.a(mh.e.RewardedVideo, this.f5167b.h(), n.this.f5165b);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ x9 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f5168b;

        public c(x9 x9Var, JSONObject jSONObject) {
            this.a = x9Var;
            this.f5168b = jSONObject;
        }

        public void run() {
            this.a.d(this.f5168b.optString("demandSourceName"), n.this.f5165b);
        }
    }

    public class d implements Runnable {
        final /* synthetic */ w9 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ va f5169b;

        public d(w9 w9Var, va vaVar) {
            this.a = w9Var;
            this.f5169b = vaVar;
        }

        public void run() {
            this.a.a(mh.e.Interstitial, this.f5169b.h(), n.this.f5165b);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ w9 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5170b;

        public e(w9 w9Var, String str) {
            this.a = w9Var;
            this.f5170b = str;
        }

        public void run() {
            this.a.c(this.f5170b, n.this.f5165b);
        }
    }

    public class f implements Runnable {
        final /* synthetic */ w9 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ va f5171b;

        public f(w9 w9Var, va vaVar) {
            this.a = w9Var;
            this.f5171b = vaVar;
        }

        public void run() {
            this.a.c(this.f5171b.h(), n.this.f5165b);
        }
    }

    public class g implements Runnable {
        final /* synthetic */ w9 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f5172b;

        public g(w9 w9Var, JSONObject jSONObject) {
            this.a = w9Var;
            this.f5172b = jSONObject;
        }

        public void run() {
            this.a.b(this.f5172b.optString("demandSourceName"), n.this.f5165b);
        }
    }

    public class h implements Runnable {
        final /* synthetic */ w9 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ va f5173b;

        public h(w9 w9Var, va vaVar) {
            this.a = w9Var;
            this.f5173b = vaVar;
        }

        public void run() {
            this.a.b(this.f5173b.h(), n.this.f5165b);
        }
    }

    public class i implements Runnable {
        final /* synthetic */ v9 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f5174b;

        public i(v9 v9Var, Map map) {
            this.a = v9Var;
            this.f5174b = map;
        }

        public void run() {
            this.a.a((String) this.f5174b.get("demandSourceName"), n.this.f5165b);
        }
    }

    public class j implements Runnable {
        final /* synthetic */ v9 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f5175b;

        public j(v9 v9Var, JSONObject jSONObject) {
            this.a = v9Var;
            this.f5175b = jSONObject;
        }

        public void run() {
            this.a.a(this.f5175b.optString("demandSourceName"), n.this.f5165b);
        }
    }

    public n(String str, pg pgVar) {
        this.a = pgVar;
        this.f5165b = str;
    }

    public void b(Context context) {
    }

    public void d() {
    }

    public void destroy() {
    }

    public void e() {
    }

    public void f() {
    }

    public mh.c g() {
        return mh.c.f4997b;
    }

    public void a() {
    }

    public void b(va vaVar) {
    }

    public void a(Activity activity) {
    }

    public void b(va vaVar, Map<String, String> map, w9 w9Var) {
        if (w9Var != null) {
            a((Runnable) new f(w9Var, vaVar));
        }
    }

    public void a(Context context) {
    }

    public void b(JSONObject jSONObject) {
    }

    public void a(f.c cVar, @Nullable l.a aVar) {
        a((Runnable) new a(aVar, cVar));
    }

    public void a(va vaVar) {
    }

    public void a(va vaVar, Map<String, String> map, v9 v9Var) {
        if (v9Var != null) {
            a((Runnable) new i(v9Var, map));
        }
    }

    public void a(va vaVar, Map<String, String> map, w9 w9Var) {
        if (w9Var != null) {
            a((Runnable) new h(w9Var, vaVar));
        }
    }

    public void a(Runnable runnable) {
        pg pgVar = this.a;
        if (pgVar != null) {
            pgVar.c(runnable);
        }
    }

    public void a(String str, w9 w9Var) {
        if (w9Var != null) {
            a((Runnable) new e(w9Var, str));
        }
    }

    public void a(String str, String str2, va vaVar, v9 v9Var) {
        if (v9Var != null) {
            v9Var.a(mh.e.Banner, vaVar.h(), this.f5165b);
        }
    }

    public void a(String str, String str2, va vaVar, w9 w9Var) {
        if (w9Var != null) {
            a((Runnable) new d(w9Var, vaVar));
        }
    }

    public void a(String str, String str2, va vaVar, x9 x9Var) {
        if (x9Var != null) {
            a((Runnable) new b(x9Var, vaVar));
        }
    }

    public void a(JSONObject jSONObject) {
    }

    public void a(JSONObject jSONObject, v9 v9Var) {
        if (v9Var != null) {
            a((Runnable) new j(v9Var, jSONObject));
        }
    }

    public void a(JSONObject jSONObject, w9 w9Var) {
        if (w9Var != null) {
            a((Runnable) new g(w9Var, jSONObject));
        }
    }

    public void a(JSONObject jSONObject, x9 x9Var) {
        if (x9Var != null) {
            a((Runnable) new c(x9Var, jSONObject));
        }
    }

    public boolean a(String str) {
        return false;
    }
}
