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
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import org.json.JSONArray;

public class e {
    /* access modifiers changed from: private */
    public final k a;

    /* renamed from: b  reason: collision with root package name */
    private final Map f3396b = new HashMap(4);
    private final Object c = new Object();
    /* access modifiers changed from: private */
    public final Map d = new HashMap(4);
    /* access modifiers changed from: private */
    public final Object e = new Object();
    /* access modifiers changed from: private */
    public final Map f = Collections.synchronizedMap(new HashMap(4));
    private final Map g = new HashMap();
    private final Object h = new Object();

    public class a implements d5.b {
        final /* synthetic */ long a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f3397b;
        final /* synthetic */ String c;
        final /* synthetic */ MaxAdFormat d;
        final /* synthetic */ Map e;
        final /* synthetic */ Map f;
        final /* synthetic */ Context g;
        final /* synthetic */ a.C0012a h;

        public a(long j, Map map, String str, MaxAdFormat maxAdFormat, Map map2, Map map3, Context context, a.C0012a aVar) {
            this.a = j;
            this.f3397b = map;
            this.c = str;
            this.d = maxAdFormat;
            this.e = map2;
            this.f = map3;
            this.g = context;
            this.h = aVar;
        }

        public void a(JSONArray jSONArray) {
            this.f3397b.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - this.a));
            this.f3397b.put("calfc", Integer.valueOf(e.this.b(this.c)));
            j5 j5Var = new j5(this.c, this.d, this.e, this.f, this.f3397b, jSONArray, this.g, e.this.a, this.h);
            if (((Boolean) e.this.a.a(g3.L7)).booleanValue()) {
                e.this.a.q0().a((w4) j5Var, r5.b.MEDIATION);
            } else {
                e.this.a.q0().a((w4) j5Var);
            }
        }
    }

    public static class b implements a.C0012a {
        private final k a;

        /* renamed from: b  reason: collision with root package name */
        private final WeakReference f3398b;
        private final e c;
        private final c d;
        private final MaxAdFormat e;
        private final Map f;
        private final Map g;
        private final Map h;
        private final int i;
        private long j;
        private long k;

        public /* synthetic */ b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j2, long j3, e eVar, k kVar, Context context, a aVar) {
            this(map, map2, map3, cVar, maxAdFormat, j2, j3, eVar, kVar, context);
        }

        private void a(MaxAd maxAd) {
            Context context = (Context) this.f3398b.get();
            if (context == null) {
                context = k.o();
            }
            Context context2 = context;
            this.j = SystemClock.elapsedRealtime();
            this.k = System.currentTimeMillis();
            this.h.put("art", h.SEQUENTIAL_OR_PRECACHE.b());
            this.c.a(maxAd.getAdUnitId(), maxAd.getFormat(), this.f, this.g, this.h, context2, this);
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
            this.c.d(str);
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.j;
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) maxError.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.a.X().processWaterfallInfoPostback(str, this.e, maxAdWaterfallInfoImpl, maxError, this.k, elapsedRealtime);
            }
            boolean z = maxError.getCode() == -5603 && a7.c(this.a) && ((Boolean) this.a.a(l4.W5)).booleanValue();
            if (!this.a.a(g3.F7, this.e) || this.d.c >= this.i || z) {
                int unused = this.d.c = 0;
                this.d.f3399b.set(false);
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
            AppLovinSdkUtils.runOnUiThreadDelayed(new HISPj7KHQ7(this, pow, str, 1), TimeUnit.SECONDS.toMillis((long) pow));
        }

        public void onAdLoaded(MaxAd maxAd) {
            int sizeSafely;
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
                this.c.f.put(maxAd.getAdUnitId(), q2Var);
                if (q2Var.M().endsWith("load")) {
                    this.d.d.onAdRevenuePaid(q2Var);
                }
                a.C0012a unused2 = this.d.d = null;
                if ((this.a.c(g3.B7).contains(maxAd.getAdUnitId()) || this.a.a(g3.A7, maxAd.getFormat())) && !this.a.s0().c() && !this.a.s0().d()) {
                    int K = q2Var.K();
                    this.a.O();
                    if (o.a()) {
                        o O = this.a.O();
                        O.a("MediationAdLoadManagerV2", "Preloading waterfall 1 of " + K);
                    }
                    a(maxAd);
                    return;
                }
                this.d.f3399b.set(false);
                return;
            }
            this.c.a(q2Var);
            this.d.f3399b.set(false);
            int K2 = q2Var.K();
            synchronized (this.c.e) {
                sizeSafely = CollectionUtils.getSizeSafely((Queue) this.c.d.get(maxAd.getAdUnitId()));
            }
            if (sizeSafely < K2) {
                int i2 = sizeSafely + 1;
                this.a.O();
                if (o.a()) {
                    this.a.O().a("MediationAdLoadManagerV2", C8900eyd3OXAZgV.eyd3OXAZgV(i2, K2, "Preloading waterfall ", " of "));
                }
                a(maxAd);
            }
        }

        public void onAdRequestStarted(String str) {
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        private b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j2, long j3, e eVar, k kVar, Context context) {
            this.a = kVar;
            this.f3398b = new WeakReference(context);
            this.c = eVar;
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

        /* access modifiers changed from: private */
        public /* synthetic */ void a(int i2, String str) {
            this.g.put("retry_delay_sec", Integer.valueOf(i2));
            this.g.put("retry_attempt", Integer.valueOf(this.d.c));
            Context context = (Context) this.f3398b.get();
            if (context == null) {
                context = k.o();
            }
            Context context2 = context;
            this.h.put("art", h.EXPONENTIAL_RETRY.b());
            this.h.put("era", Integer.valueOf(this.d.c));
            this.k = System.currentTimeMillis();
            this.c.a(str, this.e, this.f, this.g, this.h, context2, this);
        }
    }

    public static class c {
        /* access modifiers changed from: private */
        public final String a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final AtomicBoolean f3399b;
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
            this.f3399b = new AtomicBoolean();
            this.a = str;
        }
    }

    public e(k kVar) {
        this.a = kVar;
    }

    private String b(String str, String str2) {
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
        OooOO0O.append(str2 != null ? "-".concat(str2) : "");
        return OooOO0O.toString();
    }

    private q2 f(String str) {
        synchronized (this.e) {
            try {
                Queue queue = (Queue) this.d.get(str);
                if (CollectionUtils.isEmpty(queue)) {
                    return null;
                }
                q2 q2Var = (q2) queue.poll();
                return q2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e(String str) {
        boolean z;
        synchronized (this.e) {
            z = !CollectionUtils.isEmpty((Queue) this.d.get(str));
        }
        return z;
    }

    public Queue c(String str) {
        ArrayDeque arrayDeque = new ArrayDeque();
        q2 q2Var = (q2) this.f.get(str);
        if (q2Var != null) {
            arrayDeque.add(q2Var);
        }
        synchronized (this.c) {
            try {
                Queue queue = (Queue) this.d.get(str);
                if (queue != null) {
                    arrayDeque.addAll(queue);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayDeque;
    }

    public void d(String str) {
        synchronized (this.h) {
            try {
                this.a.O();
                if (o.a()) {
                    o O = this.a.O();
                    O.a("MediationAdLoadManagerV2", "Incrementing ad load failures count for ad unit ID: " + str);
                }
                Integer num = (Integer) this.g.get(str);
                if (num == null) {
                    num = 0;
                }
                this.g.put(str, Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, String str2, MaxAdFormat maxAdFormat, h hVar, Map map, Map map2, Context context, a.C0012a aVar) {
        String str3 = str;
        String str4 = str2;
        a.C0012a aVar2 = aVar;
        q2 f2 = (this.a.s0().d() || a7.f(k.o())) ? null : f(str);
        if (f2 != null) {
            f2.i(str4);
            f2.A().c().a(aVar2);
            aVar2.onAdLoaded(f2);
            this.f.put(str3, f2);
            if (f2.M().endsWith("load")) {
                aVar2.onAdRevenuePaid(f2);
            }
        }
        c a2 = a(str, str2);
        if (a2.f3399b.compareAndSet(false, true)) {
            if (f2 == null) {
                a.C0012a unused = a2.d = aVar2;
            }
            Map OooOOO0 = C0810OooO0o.OooOOO0();
            OooOOO0.put("art", hVar.b());
            if (StringUtils.isValidString(str2)) {
                OooOOO0.put("alt", str4);
            }
            a(str, maxAdFormat, map, map2, OooOOO0, context, new b(map, map2, OooOOO0, a2, maxAdFormat, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.a, context, (a) null));
            return;
        }
        if (!(a2.d == null || a2.d == aVar2)) {
            o.j("MediationAdLoadManagerV2", "Attempting to load ad for same ad unit id (" + str3 + ") while another ad load is already in progress!");
        }
        a.C0012a unused2 = a2.d = aVar2;
    }

    public int b(String str) {
        int intValue;
        synchronized (this.h) {
            try {
                Integer num = (Integer) this.g.get(str);
                intValue = num != null ? num.intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return intValue;
    }

    public void c(String str, String str2) {
        synchronized (this.c) {
            this.f3396b.remove(b(str, str2));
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
                Queue queue = (Queue) this.d.get(q2Var.getAdUnitId());
                if (queue == null) {
                    queue = new ArrayDeque();
                    this.d.put(q2Var.getAdUnitId(), queue);
                }
                queue.add(q2Var);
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
                cVar = (c) this.f3396b.get(b2);
                if (cVar == null) {
                    cVar = new c(str2, (a) null);
                    this.f3396b.put(b2, cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    /* access modifiers changed from: private */
    public void a(String str) {
        synchronized (this.h) {
            try {
                this.a.O();
                if (o.a()) {
                    o O = this.a.O();
                    O.a("MediationAdLoadManagerV2", "Clearing ad load failures count for ad unit ID: " + str);
                }
                this.g.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
