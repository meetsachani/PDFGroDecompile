package com.applovin.impl.mediation;

import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.a7;
import com.applovin.impl.d5;
import com.applovin.impl.g3;
import com.applovin.impl.h;
import com.applovin.impl.j5;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.q2;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w4;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;

public class d {
    /* access modifiers changed from: private */
    public final k a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f3389b = new HashMap(4);
    private final Object c = new Object();
    private final Map d = new HashMap(4);
    private final Object e = new Object();
    private final Map f = new HashMap();
    private final Object g = new Object();

    public class a implements d5.b {
        final /* synthetic */ long a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f3390b;
        final /* synthetic */ String c;
        final /* synthetic */ MaxAdFormat d;
        final /* synthetic */ Map e;
        final /* synthetic */ Map f;
        final /* synthetic */ Context g;
        final /* synthetic */ a.C0012a h;

        public a(long j, Map map, String str, MaxAdFormat maxAdFormat, Map map2, Map map3, Context context, a.C0012a aVar) {
            this.a = j;
            this.f3390b = map;
            this.c = str;
            this.d = maxAdFormat;
            this.e = map2;
            this.f = map3;
            this.g = context;
            this.h = aVar;
        }

        public void a(JSONArray jSONArray) {
            this.f3390b.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - this.a));
            this.f3390b.put("calfc", Integer.valueOf(d.this.b(this.c)));
            j5 j5Var = new j5(this.c, this.d, this.e, this.f, this.f3390b, jSONArray, this.g, d.this.a, this.h);
            if (((Boolean) d.this.a.a(g3.L7)).booleanValue()) {
                d.this.a.q0().a((w4) j5Var, r5.b.MEDIATION);
            } else {
                d.this.a.q0().a((w4) j5Var);
            }
        }
    }

    public static class b implements a.C0012a {
        private final k a;

        /* renamed from: b  reason: collision with root package name */
        private final WeakReference f3391b;
        private final d c;
        private final c d;
        private final MaxAdFormat e;
        private final Map f;
        private final Map g;
        private final Map h;
        private final int i;
        private long j;
        private long k;

        public /* synthetic */ b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j2, long j3, d dVar, k kVar, Context context, a aVar) {
            this(map, map2, map3, cVar, maxAdFormat, j2, j3, dVar, kVar, context);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(int i2, String str) {
            this.g.put("retry_delay_sec", Integer.valueOf(i2));
            this.g.put("retry_attempt", Integer.valueOf(this.d.c));
            Context context = (Context) this.f3391b.get();
            if (context == null) {
                context = k.o();
            }
            Context context2 = context;
            this.h.put("art", h.EXPONENTIAL_RETRY.b());
            this.h.put("era", Integer.valueOf(this.d.c));
            this.k = System.currentTimeMillis();
            this.c.a(str, this.e, this.f, this.g, this.h, context2, this);
        }

        public void onAdClicked(MaxAd maxAd) {
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        public void onAdDisplayed(MaxAd maxAd) {
        }

        public void onAdHidden(MaxAd maxAd) {
            throw new IllegalStateException("Wrong callback invoked for ad: " + maxAd);
        }

        public void onAdLoadFailed(String str, MaxError maxError) {
            this.c.c(str);
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.j;
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) maxError.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.a.X().processWaterfallInfoPostback(str, this.e, maxAdWaterfallInfoImpl, maxError, this.k, elapsedRealtime);
            }
            boolean z = maxError.getCode() == -5603 && a7.c(this.a) && ((Boolean) this.a.a(l4.W5)).booleanValue();
            if (!this.a.a(g3.F7, this.e) || this.d.c >= this.i || z) {
                int unused = this.d.c = 0;
                this.d.f3392b.set(false);
                if (this.d.d != null) {
                    MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxError;
                    maxErrorImpl.setLoadTag(this.d.a);
                    maxErrorImpl.setRequestLatencyMillis(elapsedRealtime);
                    l2.a((MaxAdListener) this.d.d, str, maxError);
                    a.C0012a unused2 = this.d.d = null;
                    return;
                }
                return;
            }
            c.e(this.d);
            int pow = (int) Math.pow(2.0d, (double) this.d.c);
            AppLovinSdkUtils.runOnUiThreadDelayed(new HISPj7KHQ7(this, pow, str, 0), TimeUnit.SECONDS.toMillis((long) pow));
        }

        public void onAdLoaded(MaxAd maxAd) {
            q2 q2Var = (q2) maxAd;
            q2Var.i(this.d.a);
            q2Var.a(SystemClock.elapsedRealtime() - this.j);
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) q2Var.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.a.X().processWaterfallInfoPostback(q2Var.getAdUnitId(), this.e, maxAdWaterfallInfoImpl, (MaxError) null, this.k, q2Var.getRequestLatencyMillis());
            }
            this.c.a(maxAd.getAdUnitId());
            int unused = this.d.c = 0;
            if (this.d.d != null) {
                q2Var.A().c().a(this.d.d);
                this.d.d.onAdLoaded(q2Var);
                if (q2Var.M().endsWith("load")) {
                    this.d.d.onAdRevenuePaid(q2Var);
                }
                a.C0012a unused2 = this.d.d = null;
                if ((this.a.c(g3.B7).contains(maxAd.getAdUnitId()) || this.a.a(g3.A7, maxAd.getFormat())) && !this.a.s0().c() && !this.a.s0().d()) {
                    Context context = (Context) this.f3391b.get();
                    if (context == null) {
                        context = k.o();
                    }
                    Context context2 = context;
                    this.j = SystemClock.elapsedRealtime();
                    this.k = System.currentTimeMillis();
                    this.h.put("art", h.SEQUENTIAL_OR_PRECACHE.b());
                    this.c.a(maxAd.getAdUnitId(), maxAd.getFormat(), this.f, this.g, this.h, context2, this);
                    return;
                }
                this.d.f3392b.set(false);
                return;
            }
            this.c.a(q2Var);
            this.d.f3392b.set(false);
        }

        public void onAdRequestStarted(String str) {
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        private b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j2, long j3, d dVar, k kVar, Context context) {
            this.a = kVar;
            this.f3391b = new WeakReference(context);
            this.c = dVar;
            this.d = cVar;
            this.e = maxAdFormat;
            this.g = map2;
            this.f = map;
            this.h = map3;
            this.j = j2;
            this.k = j3;
            if (CollectionUtils.getBoolean(map2, "disable_auto_retries")) {
                this.i = -1;
            } else if (!maxAdFormat.isAdViewAd() || !CollectionUtils.getBoolean(map2, "auto_refresh_stopped")) {
                this.i = ((Integer) kVar.a(g3.E7)).intValue();
            } else {
                this.i = Math.min(2, ((Integer) kVar.a(g3.E7)).intValue());
            }
        }
    }

    public static class c {
        /* access modifiers changed from: private */
        public final String a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final AtomicBoolean f3392b;
        /* access modifiers changed from: private */
        public int c;
        /* access modifiers changed from: private */
        public volatile a.C0012a d;

        public /* synthetic */ c(String str, a aVar) {
            this(str);
        }

        public static /* synthetic */ int e(c cVar) {
            int i = cVar.c;
            cVar.c = i + 1;
            return i;
        }

        private c(String str) {
            this.f3392b = new AtomicBoolean();
            this.a = str;
        }
    }

    public d(k kVar) {
        this.a = kVar;
    }

    private String b(String str, String str2) {
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
        OooOO0O.append(str2 != null ? "-".concat(str2) : "");
        return OooOO0O.toString();
    }

    private q2 e(String str) {
        q2 q2Var;
        synchronized (this.e) {
            q2Var = (q2) this.d.get(str);
            this.d.remove(str);
        }
        return q2Var;
    }

    public void c(String str, String str2) {
        synchronized (this.c) {
            this.f3389b.remove(b(str, str2));
        }
    }

    public boolean d(String str) {
        boolean z;
        synchronized (this.e) {
            z = this.d.get(str) != null;
        }
        return z;
    }

    public void a(String str, String str2, MaxAdFormat maxAdFormat, h hVar, Map map, Map map2, Context context, a.C0012a aVar) {
        String str3 = str2;
        a.C0012a aVar2 = aVar;
        q2 e2 = (this.a.s0().d() || a7.f(k.o())) ? null : e(str);
        if (e2 != null) {
            e2.i(str3);
            e2.A().c().a(aVar2);
            aVar2.onAdLoaded(e2);
            if (e2.M().endsWith("load")) {
                aVar2.onAdRevenuePaid(e2);
            }
        }
        c a2 = a(str, str2);
        if (a2.f3392b.compareAndSet(false, true)) {
            if (e2 == null) {
                a.C0012a unused = a2.d = aVar2;
            }
            Map OooOOO0 = C0810OooO0o.OooOOO0();
            OooOOO0.put("art", hVar.b());
            if (StringUtils.isValidString(str2)) {
                OooOOO0.put("alt", str3);
            }
            a(str, maxAdFormat, map, map2, OooOOO0, context, new b(map, map2, OooOOO0, a2, maxAdFormat, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.a, context, (a) null));
            return;
        }
        if (!(a2.d == null || a2.d == aVar2)) {
            o.j("MediationAdLoadManager", "Attempting to load ad for same ad unit id (" + str + ") while another ad load is already in progress!");
        }
        a.C0012a unused2 = a2.d = aVar2;
    }

    public int b(String str) {
        int intValue;
        synchronized (this.g) {
            try {
                Integer num = (Integer) this.f.get(str);
                intValue = num != null ? num.intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return intValue;
    }

    public void c(String str) {
        synchronized (this.g) {
            try {
                this.a.O();
                if (o.a()) {
                    o O = this.a.O();
                    O.a("MediationAdLoadManager", "Incrementing ad load failures count for ad unit ID: " + str);
                }
                Integer num = (Integer) this.f.get(str);
                if (num == null) {
                    num = 0;
                }
                this.f.put(str, Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, Context context, a.C0012a aVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String str2 = str;
        MaxAdFormat maxAdFormat2 = maxAdFormat;
        Map map4 = map;
        this.a.q0().a((w4) new d5(str2, maxAdFormat2, map4, context, this.a, new a(elapsedRealtime, map3, str2, maxAdFormat2, map4, map2, context, aVar)), r5.b.MEDIATION);
    }

    /* access modifiers changed from: private */
    public void a(q2 q2Var) {
        synchronized (this.e) {
            try {
                if (this.d.containsKey(q2Var.getAdUnitId())) {
                    o.h("AppLovinSdk", "Ad in cache already: " + q2Var.getAdUnitId());
                }
                this.d.put(q2Var.getAdUnitId(), q2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private c a(String str, String str2) {
        c cVar;
        synchronized (this.c) {
            try {
                String b2 = b(str, str2);
                cVar = (c) this.f3389b.get(b2);
                if (cVar == null) {
                    cVar = new c(str2, (a) null);
                    this.f3389b.put(b2, cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    /* access modifiers changed from: private */
    public void a(String str) {
        synchronized (this.g) {
            try {
                this.a.O();
                if (o.a()) {
                    o O = this.a.O();
                    O.a("MediationAdLoadManager", "Clearing ad load failures count for ad unit ID: " + str);
                }
                this.f.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
