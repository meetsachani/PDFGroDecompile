package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class oe {
    private final vf a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<String, Object> f5040b;
    /* access modifiers changed from: private */
    public final AtomicBoolean c;
    private final AtomicBoolean d;

    public class a implements Runnable {
        final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        public void run() {
            try {
                oe.this.e(this.a);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
            oe.this.c.set(false);
        }
    }

    public static class b {
        static volatile oe a = new oe((a) null);

        private b() {
        }
    }

    private oe() {
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.a = on.U().f();
        this.f5040b = new ConcurrentHashMap<>();
    }

    public static oe b() {
        return b.a;
    }

    private void d(Context context) {
        if (context != null && !this.d.getAndSet(true)) {
            a(ne.L0, (Object) this.a.t(context));
            a("model", (Object) this.a.e());
            a(ne.t, (Object) this.a.g());
            a(ne.E, (Object) this.a.m());
            a(ne.p, (Object) this.a.r(context));
            String adQualitySdkVersion = AdQualityBridge.getAdQualitySdkVersion();
            if (!TextUtils.isEmpty(adQualitySdkVersion)) {
                a(ne.A1, (Object) adQualitySdkVersion);
            }
            String p = this.a.p();
            if (p != null) {
                a(ne.F, (Object) p.replaceAll("[^0-9/.]", ""));
                a(ne.I, (Object) p);
            }
            a(ne.a, (Object) String.valueOf(this.a.l()));
            String j = this.a.j(context);
            if (!TextUtils.isEmpty(j)) {
                a(ne.O0, (Object) j);
            }
            String e = b4.e(context);
            if (!TextUtils.isEmpty(e)) {
                a(ne.o, (Object) e);
            }
            String i = this.a.i(context);
            if (!TextUtils.isEmpty(i)) {
                a(ne.u0, (Object) i);
            }
            a("bid", (Object) context.getPackageName());
            a(ne.v, (Object) String.valueOf(this.a.h(context)));
            a(ne.a0, (Object) "2.0");
            a(ne.b0, (Object) Long.valueOf(b4.f(context)));
            a(ne.Z, (Object) Long.valueOf(b4.d(context)));
            a(ne.d, (Object) b4.b(context));
            a(ne.N, (Object) Integer.valueOf(z8.f(context)));
            a(ne.X, (Object) z8.g(context));
            a("stid", (Object) fq.c(context));
            a(ne.G, (Object) "android");
            a(ne.z, (Object) this.a.i());
            a(ne.y, (Object) this.a.a(this.a.z(context)));
            a();
        }
    }

    /* access modifiers changed from: private */
    public void e(Context context) {
        if (context != null) {
            try {
                String p = this.a.p(context);
                if (!TextUtils.isEmpty(p)) {
                    a(ne.T0, (Object) p);
                }
                String a2 = this.a.a(context);
                if (!TextUtils.isEmpty(a2)) {
                    a(ne.s, (Object) Boolean.valueOf(Boolean.parseBoolean(a2)));
                }
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    private void f(Context context) {
        if (context != null) {
            a(context);
            String G = this.a.G(context);
            if (!TextUtils.isEmpty(G)) {
                a(ne.J0, (Object) G);
            } else if (a(ne.J0)) {
                b(ne.J0);
            }
            a(ne.M0, (Object) this.a.w(context));
            String b2 = this.a.b(context);
            if (!TextUtils.isEmpty(b2)) {
                a(ne.q, (Object) b2.toUpperCase(Locale.getDefault()));
            }
            a(ne.r, (Object) this.a.I(context));
            String b3 = this.a.b();
            if (!TextUtils.isEmpty(b3)) {
                a("tz", (Object) b3);
            }
            String b4 = a9.b(context);
            if (!TextUtils.isEmpty(b4) && !b4.equals("none")) {
                a(ne.j, (Object) b4);
            }
            String d2 = a9.d(context);
            if (!TextUtils.isEmpty(d2)) {
                a(ne.k, (Object) d2);
            }
            a("vpn", (Object) Boolean.valueOf(a9.e(context)));
            String n = this.a.n(context);
            if (!TextUtils.isEmpty(n)) {
                a("icc", (Object) n);
            }
            int B = this.a.B(context);
            if (B >= 0) {
                a(ne.i1, (Object) Integer.valueOf(B));
            }
            a(ne.j1, (Object) this.a.D(context));
            a(ne.k1, (Object) this.a.K(context));
            a(ne.g0, (Object) Float.valueOf(this.a.m(context)));
            a(ne.m, (Object) String.valueOf(this.a.o()));
            a(ne.Q, (Object) Integer.valueOf(this.a.d()));
            a(ne.P, (Object) Integer.valueOf(this.a.k()));
            a(ne.W0, (Object) String.valueOf(this.a.j()));
            a(ne.f1, (Object) String.valueOf(this.a.q()));
            a("mcc", (Object) Integer.valueOf(z8.b(context)));
            a("mnc", (Object) Integer.valueOf(z8.c(context)));
            a(ne.S, (Object) Boolean.valueOf(this.a.c()));
            a(ne.g, (Object) Boolean.valueOf(this.a.J(context)));
            a(ne.h, (Object) Integer.valueOf(this.a.l(context)));
            a(ne.f5021b, (Object) Boolean.valueOf(this.a.c(context)));
            a(ne.J, (Object) Boolean.valueOf(this.a.d(context)));
            a("rt", (Object) Boolean.valueOf(this.a.f()));
            a(ne.Y, (Object) String.valueOf(this.a.h()));
            a(ne.e, (Object) Integer.valueOf(this.a.y(context)));
            a(ne.X0, (Object) Boolean.valueOf(this.a.q(context)));
            a(ne.c, (Object) this.a.f(context));
            a(ne.c0, (Object) this.a.t());
            y yVar = new y(on.U().k());
            HashMap hashMap = new HashMap();
            yVar.a(hashMap);
            a(ne.C0, (Object) hashMap);
            a(ne.K, (Object) ConfigFile.getConfigFile().getPluginType());
            a(ne.L, (Object) ConfigFile.getConfigFile().getPluginVersion());
            a(ne.M, (Object) ConfigFile.getConfigFile().getPluginFrameworkVersion());
        }
    }

    public void c(Context context) {
        try {
            d(context);
            f(context);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public /* synthetic */ oe(a aVar) {
        this();
    }

    private void a() {
        String a2 = ow.a.a();
        if (a2 != null) {
            HashMap OooO0oo = C3038OoooO.OooO0oo("sdk", a2);
            HashMap hashMap = new HashMap();
            hashMap.put(ne.F1, OooO0oo);
            HashMap hashMap2 = new HashMap();
            hashMap2.put(ne.C1, hashMap);
            a((Map<String, Object>) hashMap2);
        }
    }

    public JSONObject b(Context context) throws JSONException {
        f(context);
        return new JSONObject(qe.a(this.f5040b));
    }

    public void b(String str) {
        if (str != null) {
            try {
                this.f5040b.remove(str);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public void b(String str, Object obj) {
        a(str, obj);
    }

    private void a(Context context) {
        if (!this.c.get()) {
            try {
                this.c.set(true);
                IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(context));
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
                this.c.set(false);
            }
        }
    }

    private void a(String str, Object obj) {
        if (str != null && obj != null) {
            try {
                if (obj instanceof Boolean) {
                    obj = Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                }
                this.f5040b.put(str, obj);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public void a(String str, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                Object obj = this.f5040b.get(str);
                if (!(obj instanceof JSONArray)) {
                    a(str, (Object) jSONArray);
                    return;
                }
                JSONArray jSONArray2 = (JSONArray) obj;
                for (int i = 0; i < jSONArray.length(); i++) {
                    jSONArray2.put(jSONArray.get(i));
                }
                a(str, (Object) jSONArray2);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public void a(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                Object obj = this.f5040b.get(str);
                if (!(obj instanceof JSONObject)) {
                    a(str, (Object) jSONObject);
                    return;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject2.putOpt(next, jSONObject.opt(next));
                }
                a(str, (Object) jSONObject2);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public void a(Map<String, Object> map) {
        if (map != null) {
            try {
                for (String next : map.keySet()) {
                    if (map.containsKey(next)) {
                        a(next, map.get(next));
                    }
                }
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    private boolean a(String str) {
        return str != null && this.f5040b.containsKey(str);
    }
}
