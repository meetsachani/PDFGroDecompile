package com.ironsource;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.d9;
import com.ironsource.ji;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mh;
import com.ironsource.o0;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class dk implements js, x9, w9, u9, v9, ik, qp {
    private static final String m = "IronSourceAdsPublisherAgent";
    private static dk n;
    /* access modifiers changed from: private */
    public com.ironsource.sdk.controller.e a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f4704b;
    /* access modifiers changed from: private */
    public String c;
    /* access modifiers changed from: private */
    public wa d;
    private ro e;
    private boolean f = false;
    private g9 g;
    private FeaturesManager h = FeaturesManager.getInstance();
    private ji.a i = on.O().g();
    private o0.a j = on.O().F();
    private o0 k = on.U().G();
    private kh l = on.U().A();

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4705b;
        final /* synthetic */ va c;

        public a(String str, String str2, va vaVar) {
            this.a = str;
            this.f4705b = str2;
            this.c = vaVar;
        }

        public void run() {
            dk.this.a.a(this.a, this.f4705b, this.c, (x9) dk.this);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ JSONObject a;

        public b(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        public void run() {
            dk.this.a.a(this.a, (x9) dk.this);
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f4707b;
        final /* synthetic */ va c;

        public c(String str, String str2, va vaVar) {
            this.a = str;
            this.f4707b = str2;
            this.c = vaVar;
        }

        public void run() {
            dk.this.a.a(this.a, this.f4707b, this.c, (w9) dk.this);
        }
    }

    public class d implements Runnable {
        final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        public void run() {
            dk.this.a.a(this.a, (w9) dk.this);
        }
    }

    public class e implements Runnable {
        final /* synthetic */ JSONObject a;

        public e(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        public void run() {
            dk.this.a.a(this.a, (w9) dk.this);
        }
    }

    public class f implements Runnable {
        final /* synthetic */ zj a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f4710b;

        public f(zj zjVar, Map map) {
            this.a = zjVar;
            this.f4710b = map;
        }

        public void run() {
            mh.e eVar = this.a.i() ? mh.e.Banner : mh.e.Interstitial;
            va a2 = dk.this.d.a(eVar, this.a);
            oh ohVar = new oh();
            ohVar.a(dc.x, Boolean.valueOf(this.a.j())).a(dc.G, Boolean.valueOf(this.a.m())).a(dc.v, this.a.g()).a(dc.w, jk.a(this.a)).a(dc.I, Long.valueOf(l0.a.b(this.a.e())));
            th.a(hs.h, (Map<String, Object>) ohVar.a());
            if (eVar == mh.e.Banner) {
                dk.this.a.a(dk.this.f4704b, dk.this.c, a2, (v9) dk.this);
                dk.this.a.a(a2, (Map<String, String>) this.f4710b, (v9) dk.this);
                return;
            }
            dk.this.a.a(dk.this.f4704b, dk.this.c, a2, (w9) dk.this);
            dk.this.a.b(a2, this.f4710b, dk.this);
        }
    }

    public class g implements Runnable {
        final /* synthetic */ va a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f4711b;

        public g(va vaVar, Map map) {
            this.a = vaVar;
            this.f4711b = map;
        }

        public void run() {
            dk.this.a.a(this.a, (Map<String, String>) this.f4711b, (w9) dk.this);
        }
    }

    public class h implements Runnable {
        final /* synthetic */ zj a;

        public h(zj zjVar) {
            this.a = zjVar;
        }

        public void run() {
            mh.e eVar = this.a.i() ? mh.e.Banner : mh.e.Interstitial;
            va a2 = dk.this.d.a(eVar, this.a);
            oh ohVar = new oh();
            ohVar.a(dc.x, Boolean.valueOf(this.a.j())).a(dc.v, this.a.g()).a(dc.w, jk.a(this.a)).a("isMultipleAdObjects", Boolean.valueOf(this.a.l()));
            th.a(hs.m, (Map<String, Object>) ohVar.a());
            if (eVar == mh.e.Banner) {
                dk.this.a.a(a2);
                return;
            }
            a2.a(false);
            dk.this.a.b(a2);
        }
    }

    private dk(Context context, int i2) {
        c(context);
    }

    public static synchronized dk a(Context context, int i2) throws Exception {
        dk dkVar;
        synchronized (dk.class) {
            try {
                Logger.i(m, "getInstance()");
                if (n == null) {
                    n = new dk(context, i2);
                }
                dkVar = n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dkVar;
    }

    public static synchronized dk b(Context context) throws Exception {
        dk a2;
        synchronized (dk.class) {
            a2 = a(context, 0);
        }
        return a2;
    }

    private sp c(va vaVar) {
        if (vaVar == null) {
            return null;
        }
        return (sp) vaVar.i();
    }

    private va d(mh.e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.d.a(eVar, str);
    }

    public void onInterstitialAdRewarded(String str, int i2) {
        va d2 = d(mh.e.Interstitial, str);
        np b2 = b(d2);
        if (d2 != null && b2 != null) {
            b2.onInterstitialAdRewarded(str, i2);
        }
    }

    public void onPause(Activity activity) {
        if (!this.f) {
            b(activity);
        }
    }

    public void onResume(Activity activity) {
        if (!this.f) {
            c(activity);
        }
    }

    public dk(String str, String str2, Context context) {
        this.f4704b = str;
        this.c = str2;
        c(context);
    }

    public static ik a(Context context, String str, String str2) {
        return a(str, str2, context);
    }

    private np b(va vaVar) {
        if (vaVar == null) {
            return null;
        }
        return (np) vaVar.i();
    }

    public static synchronized ik a(String str, String str2, Context context) {
        dk dkVar;
        synchronized (dk.class) {
            try {
                if (n == null) {
                    th.a(hs.a);
                    n = new dk(str, str2, context);
                }
                dkVar = n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dkVar;
    }

    public void c(Activity activity) {
        this.g.a(activity);
        this.a.f();
        this.a.b((Context) activity);
    }

    public void d(String str, String str2) {
        sp c2;
        va d2 = d(mh.e.RewardedVideo, str);
        if (d2 != null && (c2 = c(d2)) != null) {
            c2.a(str2);
        }
    }

    private lp a(va vaVar) {
        if (vaVar == null) {
            return null;
        }
        return (lp) vaVar.i();
    }

    private void c(Context context) {
        try {
            SDKUtils.getNetworkConfiguration();
            pk.a(context);
            IronSourceStorageUtils.initializeCacheDirectory(context, new vu(SDKUtils.getNetworkConfiguration().optJSONObject(d9.a.k)));
            pk.e().d(SDKUtils.getSDKVersion());
            this.d = new wa();
            g9 g9Var = new g9();
            this.g = g9Var;
            if (context instanceof Activity) {
                g9Var.a((Activity) context);
            }
            int debugMode = this.h.getDebugMode();
            this.e = new ro();
            this.a = new com.ironsource.sdk.controller.e(context, this.g, this.d, pg.a, debugMode, this.h.getDataManagerConfig(), this.f4704b, this.c, this.e);
            Logger.enableLogging(debugMode);
            Logger.i(m, "C'tor");
            a(context);
            this.e.d();
            this.e.e();
            this.e.a(context);
            this.e.b();
            this.e.a();
            this.e.b(context);
            this.e.c();
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public void b(Activity activity) {
        try {
            this.a.d();
            this.a.a((Context) activity);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public com.ironsource.sdk.controller.e a() {
        return this.a;
    }

    public void b(Activity activity, zj zjVar, Map<String, String> map) {
        if (on.U().d().f()) {
            this.g.a(activity);
        }
        a(zjVar, map);
    }

    public void c(mh.e eVar, String str) {
        lp a2;
        va d2 = d(eVar, str);
        if (d2 == null) {
            return;
        }
        if (eVar == mh.e.RewardedVideo) {
            sp c2 = c(d2);
            if (c2 != null) {
                c2.d();
            }
        } else if (eVar == mh.e.Interstitial) {
            np b2 = b(d2);
            if (b2 != null) {
                b2.onInterstitialClick();
            }
        } else if (eVar == mh.e.Banner && (a2 = a(d2)) != null) {
            a2.onBannerClick();
        }
    }

    private void c(zj zjVar, Map<String, String> map) {
        try {
            map = a(map);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            oh a2 = new oh().a(dc.A, e2.getMessage()).a(dc.x, Boolean.valueOf(zjVar.j())).a(dc.G, Boolean.valueOf(zjVar.m())).a(dc.v, zjVar.g()).a(dc.w, jk.a(zjVar)).a(dc.I, Long.valueOf(l0.a.b(zjVar.e())));
            l0.a.a(zjVar.e());
            th.a(hs.k, (Map<String, Object>) a2.a());
            IronLog.INTERNAL.error(e2.toString());
            Logger.d(m, "loadInAppBiddingAd failed decoding  ADM " + e2.getMessage());
        }
        b(zjVar, map);
    }

    public void b(mh.e eVar, String str) {
        sp c2;
        va d2 = d(eVar, str);
        if (d2 == null) {
            return;
        }
        if (eVar == mh.e.Interstitial) {
            np b2 = b(d2);
            if (b2 != null) {
                b2.onInterstitialOpen();
            }
        } else if (eVar == mh.e.RewardedVideo && (c2 = c(d2)) != null) {
            c2.a();
        }
    }

    private Map<String, String> a(Map<String, String> map) {
        map.put("adm", SDKUtils.decodeString(map.get("adm")));
        return map;
    }

    public void b(zj zjVar) {
        Logger.d(m, "destroyInstance " + zjVar.e());
        if (c(zjVar)) {
            this.j.a(l1.DESTROYED, zjVar.e());
            this.i.a(new bu(this.k.a(zjVar.e())));
        }
        this.a.a((Runnable) new h(zjVar));
    }

    public void c(String str) {
        sp c2;
        va d2 = d(mh.e.RewardedVideo, str);
        if (d2 != null && (c2 = c(d2)) != null) {
            c2.b();
        }
    }

    private void b(zj zjVar, Map<String, String> map) {
        Logger.d(m, "loadOnNewInstance " + zjVar.e());
        this.a.a((Runnable) new f(zjVar, map));
    }

    public void a(Activity activity) {
        try {
            Logger.i(m, "release()");
            za.g();
            this.g.b();
            this.a.a((Context) activity);
            this.a.destroy();
            this.a = null;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
        }
        n = null;
    }

    public void c(String str, String str2) {
        mh.e eVar = mh.e.Interstitial;
        va d2 = d(eVar, str);
        oh ohVar = new oh();
        ohVar.a(dc.A, str2).a(dc.v, str);
        if (d2 != null) {
            oh a2 = ohVar.a(dc.w, uh.a(d2, eVar)).a(dc.y, d2.e() == 2 ? dc.E : dc.F).a(dc.x, Boolean.valueOf(uh.a(d2)));
            l0 l0Var = l0.a;
            a2.a(dc.I, Long.valueOf(l0Var.b(d2.h())));
            l0Var.a(d2.h());
            np b2 = b(d2);
            if (b2 != null) {
                b2.onInterstitialLoadFailed(str2);
            }
        }
        th.a(hs.g, (Map<String, Object>) ohVar.a());
    }

    public void a(Activity activity, zj zjVar, Map<String, String> map) {
        this.g.a(activity);
        Logger.i(m, "showAd " + zjVar.e());
        va a2 = this.d.a(mh.e.Interstitial, zjVar.e());
        if (a2 != null) {
            this.a.a((Runnable) new g(a2, map));
        }
    }

    public void b(String str) {
        va d2 = d(mh.e.Interstitial, str);
        if (d2 != null) {
            zj c2 = d2.c();
            this.j.a(l1.SHOW_SUCCESS, c2.e());
            if (c(c2)) {
                this.i.a(new fu(this.k.a(c2.e())));
            }
            np b2 = b(d2);
            if (b2 != null) {
                b2.onInterstitialShowSuccess();
            }
        }
    }

    public void c(JSONObject jSONObject) {
        this.a.a((Runnable) new e(jSONObject));
    }

    public void a(Context context) {
        this.f = false;
        Boolean c2 = this.l.c(d9.a.g);
        if (c2 == null) {
            c2 = Boolean.FALSE;
        }
        boolean booleanValue = c2.booleanValue();
        this.f = booleanValue;
        if (booleanValue) {
            try {
                ((Application) context).registerActivityLifecycleCallbacks(new i(this));
            } catch (Throwable th) {
                q9.d().a(th);
                oh ohVar = new oh();
                ohVar.a(dc.y, th.getMessage());
                th.a(hs.u, (Map<String, Object>) ohVar.a());
            }
        }
    }

    public void b(String str, String str2) {
        va d2 = d(mh.e.Interstitial, str);
        if (d2 != null) {
            zj c2 = d2.c();
            this.j.a(l1.SHOW_FAIL, c2.e());
            if (c(c2)) {
                this.i.a(new eu(this.k.a(c2.e())));
            }
            np b2 = b(d2);
            if (b2 != null) {
                b2.onInterstitialShowFailed(str2);
            }
        }
    }

    public boolean c(zj zjVar) {
        return zjVar.l() && !zjVar.i() && a(zjVar);
    }

    public void a(mh.e eVar, String str) {
        np b2;
        va d2 = d(eVar, str);
        if (d2 == null) {
            return;
        }
        if (eVar == mh.e.RewardedVideo) {
            sp c2 = c(d2);
            if (c2 != null) {
                c2.c();
            }
        } else if (eVar == mh.e.Interstitial && (b2 = b(d2)) != null) {
            b2.onInterstitialClose();
        }
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject != null) {
            String optString = jSONObject.optString("demandSourceName");
            if (!TextUtils.isEmpty(optString)) {
                this.a.a((Runnable) new d(optString));
            }
        }
    }

    public void a(mh.e eVar, String str, x2 x2Var) {
        lp a2;
        va d2 = d(eVar, str);
        if (d2 != null) {
            d2.b(2);
            if (eVar == mh.e.RewardedVideo) {
                sp c2 = c(d2);
                if (c2 != null) {
                    c2.a(x2Var);
                }
            } else if (eVar == mh.e.Interstitial) {
                np b2 = b(d2);
                if (b2 != null) {
                    b2.onInterstitialInitSuccess();
                }
            } else if (eVar == mh.e.Banner && (a2 = a(d2)) != null) {
                a2.onBannerInitSuccess();
            }
        }
    }

    public void a(mh.e eVar, String str, String str2) {
        lp a2;
        va d2 = d(eVar, str);
        oh a3 = new oh().a(dc.v, str).a(dc.w, eVar).a(dc.A, str2);
        if (d2 != null) {
            l0 l0Var = l0.a;
            a3.a(dc.I, Long.valueOf(l0Var.b(d2.h())));
            a3.a(dc.x, Boolean.valueOf(uh.a(d2)));
            l0Var.a(d2.h());
            d2.b(3);
            if (eVar == mh.e.RewardedVideo) {
                sp c2 = c(d2);
                if (c2 != null) {
                    c2.b(str2);
                }
            } else if (eVar == mh.e.Interstitial) {
                np b2 = b(d2);
                if (b2 != null) {
                    b2.onInterstitialInitFailed(str2);
                }
            } else if (eVar == mh.e.Banner && (a2 = a(d2)) != null) {
                a2.onBannerLoadFail(str2);
            }
        }
        th.a(hs.i, (Map<String, Object>) a3.a());
    }

    public void a(mh.e eVar, String str, String str2, JSONObject jSONObject) {
        lp a2;
        va d2 = d(eVar, str);
        if (d2 != null && !TextUtils.isEmpty(str2)) {
            try {
                Logger.i(m, "Received Event Notification: " + str2 + " for demand source: " + d2.f());
                if (eVar == mh.e.Interstitial) {
                    np b2 = b(d2);
                    if (b2 != null) {
                        jSONObject.put("demandSourceName", str);
                        b2.onInterstitialEventNotificationReceived(str2, jSONObject);
                    }
                } else if (eVar == mh.e.RewardedVideo) {
                    sp c2 = c(d2);
                    if (c2 != null) {
                        jSONObject.put("demandSourceName", str);
                        c2.a(str2, jSONObject);
                    }
                } else if (eVar == mh.e.Banner && (a2 = a(d2)) != null) {
                    jSONObject.put("demandSourceName", str);
                    if (str2.equalsIgnoreCase("impressions")) {
                        a2.onBannerShowSuccess();
                    }
                }
            } catch (JSONException e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }
    }

    public void a(zj zjVar, Map<String, String> map) {
        long currentTimeMillis = System.currentTimeMillis();
        map.put(d9.h.y0, String.valueOf(currentTimeMillis));
        l0.a.a(zjVar.e(), currentTimeMillis);
        oh ohVar = new oh();
        ohVar.a(dc.x, Boolean.valueOf(zjVar.j())).a(dc.G, Boolean.valueOf(zjVar.m())).a(dc.v, zjVar.g()).a(dc.w, jk.a(zjVar)).a(dc.I, Long.valueOf(currentTimeMillis));
        th.a(hs.f, (Map<String, Object>) ohVar.a());
        Logger.d(m, "loadAd " + zjVar.e());
        n0 n0Var = new n0(zjVar);
        this.j.a(n0Var);
        this.j.a(new JSONObject(map), l1.LOAD_REQUEST, n0Var.c());
        if (c(zjVar)) {
            this.i.a(new cu(n0Var));
        }
        if (zjVar.k()) {
            c(zjVar, map);
        } else {
            b(zjVar, map);
        }
    }

    public void a(String str, int i2) {
        sp c2;
        va d2 = d(mh.e.RewardedVideo, str);
        if (d2 != null && (c2 = c(d2)) != null) {
            c2.a(i2);
        }
    }

    public void a(String str, dh dhVar) {
        lp a2;
        va d2 = d(mh.e.Banner, str);
        if (d2 != null && (a2 = a(d2)) != null) {
            a2.onBannerLoadSuccess(d2.c(), dhVar);
        }
    }

    public void a(String str, String str2) {
        lp a2;
        va d2 = d(mh.e.Banner, str);
        if (d2 != null && (a2 = a(d2)) != null) {
            a2.onBannerLoadFail(str2);
        }
    }

    public void a(String str, String str2, int i2) {
        mh.e productType;
        va a2;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (productType = SDKUtils.getProductType(str)) != null && (a2 = this.d.a(productType, str2)) != null) {
            a2.c(i2);
        }
    }

    public void a(String str, String str2, String str3, Map<String, String> map, np npVar) {
        this.f4704b = str;
        this.c = str2;
        this.a.a((Runnable) new c(str, str2, this.d.a(mh.e.Interstitial, str3, map, npVar)));
    }

    public void a(String str, String str2, String str3, Map<String, String> map, sp spVar) {
        this.f4704b = str;
        this.c = str2;
        this.a.a((Runnable) new a(str, str2, this.d.a(mh.e.RewardedVideo, str3, map, spVar)));
    }

    public void a(String str, JSONObject jSONObject) {
        mh.e eVar = mh.e.Interstitial;
        va d2 = d(eVar, str);
        oh a2 = new oh().a(dc.v, str);
        if (d2 != null) {
            zj c2 = d2.c();
            this.j.a(jSONObject, l1.LOAD_SUCCESS, c2.e());
            if (c(c2)) {
                this.i.a(new du(this.k.a(c2.e())));
            }
            oh a3 = a2.a(dc.w, uh.a(d2, eVar)).a(dc.x, Boolean.valueOf(uh.a(d2)));
            l0 l0Var = l0.a;
            a3.a(dc.I, Long.valueOf(l0Var.b(d2.h())));
            l0Var.a(d2.h());
            np b2 = b(d2);
            if (b2 != null) {
                b2.onInterstitialLoadSuccess(d2.c());
            }
        }
        th.a(hs.l, (Map<String, Object>) a2.a());
    }

    public void a(JSONObject jSONObject) {
        this.a.a((Runnable) new b(jSONObject));
    }

    public boolean a(zj zjVar) {
        Logger.d(m, "isAdAvailable " + zjVar.e());
        va a2 = this.d.a(mh.e.Interstitial, zjVar.e());
        if (a2 == null) {
            return false;
        }
        return a2.d();
    }

    public boolean a(String str) {
        return this.a.a(str);
    }
}
