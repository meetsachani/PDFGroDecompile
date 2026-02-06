package com.mbridge.msdk.foundation.controller;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.w0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class a {
    public static final String q = "c";
    public static HashMap<String, String> r = new HashMap<>();
    private final q a = new q();

    /* renamed from: b  reason: collision with root package name */
    protected String f5525b;
    protected Context c;
    protected String d;
    private WeakReference<Activity> e;
    private String f;
    private int g;
    private JSONObject h = new JSONObject();
    private boolean i = false;
    /* access modifiers changed from: private */
    public String j;
    private String k;
    private int l;
    private ConcurrentHashMap<String, String> m = new ConcurrentHashMap<>();
    private WeakReference<Context> n;
    private JSONObject o;
    private int p = 0;

    /* renamed from: com.mbridge.msdk.foundation.controller.a$a  reason: collision with other inner class name */
    public class C0167a implements Runnable {
        public C0167a() {
        }

        public void run() {
            com.mbridge.msdk.foundation.same.report.crashreport.e.a(a.this.c).a();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            com.mbridge.msdk.foundation.same.report.crashreport.d.c();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        public void run() {
            try {
                a aVar = a.this;
                aVar.f5525b = (String) w0.a(aVar.c, "sp_appId", "");
            } catch (Throwable th) {
                o0.b(a.q, th.getMessage());
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        public void run() {
            try {
                a aVar = a.this;
                String unused = aVar.j = (String) w0.a(aVar.c, "sp_appKey", "");
            } catch (Throwable th) {
                o0.b(a.q, th.getMessage());
            }
        }
    }

    public interface e {
    }

    private void l() {
        try {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.i() && com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                Object a2 = w0.a(this.c, MBridgeConstans.SP_GA_ID, "");
                Object a3 = w0.a(this.c, MBridgeConstans.SP_GA_ID_LIMIT, 0);
                if (a2 instanceof String) {
                    String str = (String) a2;
                    if (!TextUtils.isEmpty(str)) {
                        f.a(str);
                    } else {
                        f.d();
                    }
                    if (a3 instanceof Integer) {
                        f.a(((Integer) a3).intValue());
                    }
                }
            }
        } catch (Exception e2) {
            o0.b(q, e2.getMessage());
        }
    }

    public abstract void a(e eVar);

    public void b(int i2) {
        this.l = i2;
    }

    public void c(int i2) {
        this.p = i2;
    }

    public Context d() {
        return this.c;
    }

    public q e() {
        return this.a;
    }

    public Context f() {
        WeakReference<Context> weakReference = this.n;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public int g() {
        return this.g;
    }

    public String h() {
        try {
            if (!TextUtils.isEmpty(this.d)) {
                return this.d;
            }
            Context context = this.c;
            if (context == null) {
                return null;
            }
            String packageName = context.getPackageName();
            this.d = packageName;
            return packageName;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String i() {
        if (!TextUtils.isEmpty(this.k)) {
            return this.k;
        }
        Context context = this.c;
        if (context != null) {
            return (String) w0.a(context, "sp_wx_appKey", "");
        }
        return null;
    }

    public JSONObject j() {
        return this.o;
    }

    public int k() {
        return this.p;
    }

    public WeakReference<Activity> a() {
        return this.e;
    }

    public void b(e eVar) {
        try {
            k0.C(this.c);
            a(eVar);
            h.a(this.c, this.f5525b);
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                try {
                    k0.d(this.c.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled ? 1 : 2);
                } catch (PackageManager.NameNotFoundException unused) {
                    k0.d(0);
                } catch (Throwable th) {
                    o0.b(q, th.getMessage());
                }
            }
            try {
                g d2 = h.b().d(c.m().b());
                if (d2 == null) {
                    d2 = h.b().a();
                }
                q e2 = c.m().e();
                if (e2 != null && e2.b() && d2 != null && d2.E() == 1) {
                    com.mbridge.msdk.foundation.same.threadpool.a.c().post(new C0167a());
                }
                if (e2 != null && e2.a()) {
                    com.mbridge.msdk.foundation.same.threadpool.a.c().post(new b());
                }
            } catch (Throwable th2) {
                o0.b(q, th2.getMessage());
            }
        } catch (Exception e3) {
            o0.b(q, e3.getMessage());
        }
    }

    public void c(e eVar) {
        if (!this.i) {
            l();
            try {
                JSONObject jSONObject = new JSONObject();
                this.o = jSONObject;
                jSONObject.put("webgl", 0);
            } catch (JSONException e2) {
                o0.b(q, e2.getMessage());
            }
            b(eVar);
        }
    }

    public void d(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.k = str;
                Context context = this.c;
                if (context != null) {
                    w0.b(context, "sp_wx_appKey", str);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void e(String str) {
        Context context;
        try {
            this.f5525b = str;
            if (!TextUtils.isEmpty(str) && (context = this.c) != null) {
                w0.b(context, "sp_appId", str);
            }
        } catch (Exception e2) {
            o0.b(q, e2.getMessage());
        }
    }

    public void f(String str) {
        Context context;
        try {
            this.j = str;
            if (!TextUtils.isEmpty(str) && (context = this.c) != null) {
                w0.b(context, "sp_appKey", str);
            }
        } catch (Exception e2) {
            o0.b(q, e2.getMessage());
        }
    }

    public void a(WeakReference<Activity> weakReference) {
        this.e = weakReference;
    }

    public void a(Context context) {
        if (context instanceof Activity) {
            this.n = new WeakReference<>(context);
        }
    }

    public void a(int i2) {
        this.g = i2;
    }

    public BitmapDrawable a(String str, int i2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = this.m) == null || !concurrentHashMap.containsKey(str) || !q0.a().a("w_m_r_l", true)) {
            return null;
        }
        String str2 = this.m.get(str);
        BitmapDrawable n2 = t0.n(str2);
        j.a(str, i2, TextUtils.isEmpty(str2) ? 2 : 1, TextUtils.isEmpty(str2) ? "get watermark failed" : n2 != null ? "" : "str to bitmap failed", n2 == null ? 2 : 1, str2);
        return n2;
    }

    public String c() {
        try {
            if (!TextUtils.isEmpty(this.j)) {
                return this.j;
            }
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new d());
            return "";
        } catch (Throwable th) {
            o0.b(q, th.getMessage());
            return "";
        }
    }

    public void a(JSONObject jSONObject) {
        this.o = jSONObject;
    }

    public void a(String str) {
        try {
            if (this.m != null && !TextUtils.isEmpty(str)) {
                if (this.m.containsKey(str)) {
                    this.m.remove(str);
                }
            }
        } catch (Exception e2) {
            o0.b(q, e2.getMessage());
        }
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.d = str;
        }
    }

    public void a(String str, JSONObject jSONObject) {
        if (q0.a().a("w_m_r_l", true)) {
            try {
                if (this.h == null) {
                    this.h = jSONObject;
                } else if (jSONObject != null) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        this.h.put(next, jSONObject.get(next));
                    }
                }
                if (this.h.has(MBridgeConstans.EXTRA_KEY_WM)) {
                    if (this.m == null) {
                        this.m = new ConcurrentHashMap<>();
                    }
                    this.m.put(str, this.h.getString(MBridgeConstans.EXTRA_KEY_WM));
                }
            } catch (Exception e2) {
                o0.b(q, e2.getMessage());
            }
        }
    }

    public String b() {
        try {
            if (!TextUtils.isEmpty(this.f5525b)) {
                return this.f5525b;
            }
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new c());
            return "";
        } catch (Exception e2) {
            o0.b(q, e2.getMessage());
            return "";
        }
    }

    public void b(String str) {
        Context context;
        try {
            this.f = str;
            if (!TextUtils.isEmpty(str) && (context = this.c) != null) {
                w0.b(context, "applicationIds", str);
            }
        } catch (Exception e2) {
            o0.b(q, e2.getMessage());
        }
    }

    public void b(Context context) {
        this.c = context;
    }
}
