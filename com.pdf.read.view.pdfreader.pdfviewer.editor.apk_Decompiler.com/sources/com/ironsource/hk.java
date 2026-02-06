package com.ironsource;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.WaterfallConfiguration;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class hk {
    re a = new re();

    public class a extends ks {
        final /* synthetic */ us a;

        public a(us usVar) {
            this.a = usVar;
        }

        public void a() {
            hk.this.a.a(ne.f0, new JSONArray().put(this.a.b()));
        }
    }

    public void a(int i) {
        this.a.a(ne.h0, (Object) Integer.valueOf(i));
    }

    public void b(int i) {
        if (i >= 0) {
            this.a.a(ne.R0, (Object) Integer.valueOf(i));
        }
    }

    public void c(int i) {
        this.a.a(ne.e0, (Object) Integer.valueOf(i));
    }

    public void d(String str) {
        this.a.a(ne.K0, (Object) str);
    }

    public void e(String str) {
        this.a.a(com.ironsource.mediationsdk.metadata.a.i, (Object) str);
    }

    public void f(String str) {
        this.a.a(ne.Y0, (Object) str);
    }

    public void g(String str) {
        this.a.a(ne.A, (Object) str);
    }

    public void h(String str) {
        this.a.a(ne.b1, (Object) str);
    }

    public void i(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.a(ne.d0, (Object) str);
        }
    }

    public void a(Context context) {
        this.a.a(context);
    }

    public void b(Context context) {
        vf f = on.U().f();
        ActivityManager.MemoryInfo z = f.z(context);
        this.a.a(ne.w, (Object) f.c(z));
        this.a.a(ne.x, (Object) f.b(z));
    }

    public void c(String str) {
        this.a.a(ne.I0, (Object) str);
    }

    public void a(@NotNull IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        JSONObject jSONObject = new JSONObject();
        if (waterfallConfiguration != null) {
            try {
                jSONObject.put(ne.s1, waterfallConfiguration.getFloor());
                jSONObject.put(ne.t1, waterfallConfiguration.getCeiling());
            } catch (JSONException e) {
                q9.d().a((Throwable) e);
            }
        }
        if (jSONObject.length() == 0) {
            this.a.a(ne.r1, v2.a(ad_unit));
        } else {
            this.a.a(ne.r1, jSONObject, v2.a(ad_unit));
        }
    }

    public void b(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.a(ne.B1, (Object) str);
        }
    }

    public void a(@NotNull og ogVar) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(ne.D, ogVar.a());
            hashMap.put(ne.C, ogVar.b());
            hashMap.put(ne.U, ogVar.c());
            this.a.a((Map<String, Object>) hashMap);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
        }
    }

    public void b(JSONObject jSONObject) {
        this.a.a(ne.d1, (Object) jSONObject);
    }

    public void a(us usVar) {
        new Thread(new a(usVar)).start();
    }

    public void b(boolean z) {
        this.a.a("gpi", (Object) Boolean.valueOf(z));
    }

    public void a(Boolean bool) {
        this.a.a(ne.S0, (Object) bool);
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.a.a(ne.N0, (Object) str);
        }
    }

    public void a(JSONObject jSONObject) {
        this.a.a(ne.u, (Object) jSONObject);
    }

    public void a(boolean z) {
        this.a.a(ne.P0, (Object) Boolean.valueOf(z));
    }
}
