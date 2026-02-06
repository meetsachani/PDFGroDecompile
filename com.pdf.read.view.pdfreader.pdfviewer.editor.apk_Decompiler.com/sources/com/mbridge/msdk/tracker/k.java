package com.mbridge.msdk.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.tracker.x;
import java.util.List;
import java.util.UUID;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONObject;

class k {
    private static volatile String o = "";
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final m f6008b;
    private Context c;
    private x d;
    private JSONObject e;
    private List<String> f;
    private List<String> g;
    private volatile c h;
    private volatile l i;
    private volatile d j;
    private volatile j k;
    private volatile s l;
    private volatile boolean m = true;
    private volatile o n;

    public k(String str, m mVar) {
        this.a = str;
        this.f6008b = mVar;
    }

    public void a(Context context) {
        this.c = context;
    }

    public x b() {
        x xVar = this.d;
        if (xVar != null) {
            return xVar;
        }
        x a2 = new x.b().a();
        this.d = a2;
        return a2;
    }

    public Context c() {
        return this.c;
    }

    public c d() {
        if (y.b((Object) this.h)) {
            synchronized (k.class) {
                try {
                    if (y.b((Object) this.h)) {
                        String t = t();
                        this.h = new c(new b(c(), e(), t), t);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.h;
    }

    public String e() {
        return TextUtils.isEmpty(v()) ? "track_manager_default.db" : OooOOO0.OooO00o("track_manager_", v(), ".db");
    }

    public d f() {
        if (y.b((Object) this.j)) {
            this.j = b().h;
        }
        return this.j;
    }

    public l g() {
        if (y.b((Object) this.i)) {
            synchronized (k.class) {
                try {
                    if (y.b((Object) this.i)) {
                        this.i = new q(new g(d(), p()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.i;
    }

    public j h() {
        if (y.b((Object) this.k)) {
            synchronized (k.class) {
                try {
                    if (y.b((Object) this.k)) {
                        this.k = new j();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.k;
    }

    public int i() {
        if (b().a < 0) {
            return 50;
        }
        return b().a;
    }

    public int j() {
        return Math.max(b().e, 0);
    }

    public int k() {
        if (b().d <= 0) {
            return 2;
        }
        return b().d;
    }

    public int l() {
        return Math.max(b().f6040b, 0);
    }

    public o m() {
        if (y.b((Object) this.n)) {
            synchronized (k.class) {
                try {
                    if (y.b((Object) this.n)) {
                        this.n = new o(k(), n(), r(), q());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.n;
    }

    public p n() {
        return b().g;
    }

    public JSONObject o() {
        JSONObject jSONObject = this.e;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        this.e = jSONObject2;
        return jSONObject2;
    }

    public s p() {
        if (y.b((Object) this.l)) {
            synchronized (k.class) {
                try {
                    if (y.b((Object) this.l)) {
                        this.l = new s(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.l;
    }

    public int q() {
        return b().c;
    }

    public w r() {
        return b().i;
    }

    public String s() {
        if (!TextUtils.isEmpty(o)) {
            return o;
        }
        String uuid = UUID.randomUUID().toString();
        o = uuid;
        return uuid;
    }

    public String t() {
        return "event_table";
    }

    public m u() {
        return this.f6008b;
    }

    public String v() {
        return this.a;
    }

    public boolean w() {
        return this.m;
    }

    public String x() {
        if (!y.b((Object) this.c) && !y.b((Object) this.d)) {
            try {
                p().j();
                this.m = false;
                if (TextUtils.isEmpty(o)) {
                    o = UUID.randomUUID().toString();
                }
                return o;
            } catch (Exception e2) {
                if (a.a) {
                    Log.e("TrackManager", "start error", e2);
                }
                this.m = true;
            }
        }
        return "";
    }

    public void a(x xVar) {
        this.d = xVar;
    }

    public void a(JSONObject jSONObject) {
        this.e = jSONObject;
    }

    public boolean a(e eVar) {
        if (y.b((Object) eVar)) {
            return false;
        }
        f fVar = b().j;
        if (y.a((Object) fVar)) {
            try {
                return fVar.a(eVar);
            } catch (Exception e2) {
                if (a.a) {
                    Log.e("TrackManager", "event filter apply exception", e2);
                }
            }
        }
        String b2 = eVar.b();
        if (TextUtils.isEmpty(b2)) {
            return false;
        }
        List<String> list = this.g;
        if (list != null) {
            try {
                return !list.contains(b2);
            } catch (Exception e3) {
                if (a.a) {
                    Log.e("TrackManager", "disallowTrackEventNames contains exception", e3);
                }
            }
        }
        List<String> list2 = this.f;
        if (list2 != null) {
            try {
                return list2.contains(b2);
            } catch (Exception e4) {
                if (a.a) {
                    Log.e("TrackManager", "allowTrackEventNames contains exception", e4);
                }
            }
        }
        return true;
    }

    public boolean a() throws IllegalStateException {
        if (y.b((Object) b())) {
            throw new IllegalStateException("config can not be null");
        } else if (y.b((Object) f())) {
            throw new IllegalStateException("decorate can not be null");
        } else if (y.b((Object) r())) {
            throw new IllegalStateException("responseHandler can not be null");
        } else if (y.b((Object) n()) || y.b((Object) n().b())) {
            throw new IllegalStateException("networkStackConfig or stack can not be null");
        } else if (!TextUtils.isEmpty(n().c())) {
            return true;
        } else {
            throw new IllegalStateException("report url is null");
        }
    }
}
