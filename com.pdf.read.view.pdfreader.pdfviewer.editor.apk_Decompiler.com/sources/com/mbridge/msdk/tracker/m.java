package com.mbridge.msdk.tracker;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public final class m {

    /* renamed from: b  reason: collision with root package name */
    private static final ConcurrentHashMap<String, m> f6009b = new ConcurrentHashMap<>();
    /* access modifiers changed from: private */
    public final k a;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            try {
                u.a().b();
                m.this.a.p().b();
            } catch (Exception e) {
                if (a.a) {
                    Log.e("TrackManager", "flush error", e);
                }
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ e a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f6010b;

        public b(e eVar, JSONObject jSONObject) {
            this.a = eVar;
            this.f6010b = jSONObject;
        }

        public void run() {
            try {
                m.this.a.g().a(this.a);
                JSONObject jSONObject = this.f6010b;
                if (jSONObject != null) {
                    jSONObject.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, m.this.d());
                    long[] e = m.this.e();
                    this.f6010b.put("track_time", e[0]);
                    this.f6010b.put("track_count", e[1]);
                    this.a.a(this.f6010b);
                }
                this.a.b((long) m.this.a.b().f);
                m.this.a.g().b(this.a);
            } catch (Exception e2) {
                Log.d("TrackManager", "trackEvent error", e2);
            }
        }
    }

    private m(String str, Context context, x xVar) {
        k kVar = new k(str, this);
        this.a = kVar;
        kVar.a(context);
        kVar.a(xVar);
    }

    public static m[] b() {
        ConcurrentHashMap<String, m> concurrentHashMap = f6009b;
        m[] mVarArr = new m[concurrentHashMap.size()];
        try {
            int i = 0;
            for (Map.Entry<String, m> value : concurrentHashMap.entrySet()) {
                mVarArr[i] = (m) value.getValue();
                i++;
            }
        } catch (Exception e) {
            if (a.a) {
                Log.e("TrackManager", "getAllTrackManager error", e);
            }
        }
        return mVarArr;
    }

    public JSONObject c() {
        return this.a.o();
    }

    public String d() {
        return this.a.s();
    }

    public long[] e() {
        return this.a.g().a();
    }

    public String f() {
        return this.a.v();
    }

    public boolean g() {
        return !this.a.w();
    }

    public String h() {
        if (!g()) {
            return this.a.x();
        }
        if (a.a) {
            Log.e("TrackManager", "MBridgeTrackManager is already running");
        }
        return d();
    }

    public static m a(String str, Context context, x xVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap<String, m> concurrentHashMap = f6009b;
        m mVar = concurrentHashMap.get(str);
        if (!y.b((Object) mVar)) {
            return mVar;
        }
        m mVar2 = new m(str, context, xVar);
        concurrentHashMap.put(str, mVar2);
        return mVar2;
    }

    public void c(e eVar) {
        d(eVar);
    }

    public void d(e eVar) {
        if (this.a.w()) {
            if (a.a) {
                Log.d("TrackManager", "SDK is shutdown, track event will not be processed");
            }
        } else if (eVar != null && b(eVar)) {
            JSONObject d = eVar.d();
            if (d != null && !d.has("ts")) {
                try {
                    d.put("ts", System.currentTimeMillis());
                } catch (Exception e) {
                    Log.e("TrackManager", "trackEvent error", e);
                }
            }
            try {
                this.a.h().a(new b(eVar, d));
            } catch (Exception e2) {
                if (a.a) {
                    Log.e("TrackManager", "trackEvent error", e2);
                }
            }
        }
    }

    private boolean b(e eVar) {
        if (y.b((Object) eVar) || TextUtils.isEmpty(eVar.b())) {
            return false;
        }
        return this.a.a(eVar);
    }

    public void a() {
        try {
            this.a.h().a(new a());
        } catch (Exception e) {
            if (a.a) {
                Log.e("TrackManager", "flush error", e);
            }
        }
    }

    public void a(JSONObject jSONObject) {
        this.a.a(jSONObject);
    }

    public boolean a(String str) {
        return a(new e(str));
    }

    public boolean a(e eVar) {
        try {
            return b(eVar);
        } catch (Exception unused) {
            return false;
        }
    }
}
