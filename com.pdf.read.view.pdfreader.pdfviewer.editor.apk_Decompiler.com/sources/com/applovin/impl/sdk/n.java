package com.applovin.impl.sdk;

import com.applovin.impl.l3;
import com.applovin.impl.l4;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;

public class n {
    private static final a j = new a();
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f3514b = new AtomicBoolean();
    private long c;
    private final Object d = new Object();
    private final AtomicBoolean e = new AtomicBoolean();
    private long f;
    private Object g;
    private final Map h = new HashMap();
    private final Object i = new Object();

    public n(k kVar) {
        this.a = kVar;
    }

    public void a(boolean z) {
        synchronized (this.d) {
            try {
                this.e.set(z);
                if (z) {
                    this.f = System.currentTimeMillis();
                    this.a.O();
                    if (o.a()) {
                        o O = this.a.O();
                        O.a("FullScreenAdTracker", "Setting fullscreen ad pending display: " + this.f);
                    }
                    Long l = (Long) this.a.a(l4.H1);
                    if (l.longValue() >= 0) {
                        AppLovinSdkUtils.runOnUiThreadDelayed(new C3419BsUTWEAMAI(5, this, l), l.longValue());
                    }
                } else {
                    this.f = 0;
                    this.a.O();
                    if (o.a()) {
                        o O2 = this.a.O();
                        O2.a("FullScreenAdTracker", "Setting fullscreen ad not pending display: " + System.currentTimeMillis());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long b() {
        return this.c;
    }

    public boolean c() {
        return this.f3514b.get();
    }

    public boolean d() {
        return this.e.get();
    }

    public static class a {
        /* access modifiers changed from: private */
        public long a = -1;

        /* renamed from: b  reason: collision with root package name */
        private int f3515b;

        public boolean a(Object obj) {
            return obj instanceof a;
        }

        public long b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.a((Object) this) && b() == aVar.b() && a() == aVar.a();
        }

        public int hashCode() {
            long b2 = b();
            return a() + ((((int) (b2 ^ (b2 >>> 32))) + 59) * 59);
        }

        public String toString() {
            return "FullScreenAdTracker.LostShowAttemptsData(lastAttemptedTimeMillis=" + b() + ", attemptCount=" + a() + ")";
        }

        public static /* synthetic */ int a(a aVar) {
            int i = aVar.f3515b;
            aVar.f3515b = i + 1;
            return i;
        }

        public int a() {
            return this.f3515b;
        }
    }

    public void b(Object obj) {
        if (!l3.a(obj) && this.f3514b.compareAndSet(true, false)) {
            this.g = null;
            this.a.O();
            if (o.a()) {
                o O = this.a.O();
                O.a("FullScreenAdTracker", "Setting fullscreen ad hidden: " + System.currentTimeMillis());
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_hidden", obj);
        }
    }

    public void c(String str) {
        synchronized (this.i) {
            try {
                a aVar = (a) this.h.get(str);
                if (aVar == null) {
                    aVar = new a();
                    this.h.put(str, aVar);
                }
                long unused = aVar.a = System.currentTimeMillis();
                a.a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public a b(String str) {
        a aVar;
        synchronized (this.i) {
            aVar = (a) this.h.get(str);
            if (aVar == null) {
                aVar = j;
            }
        }
        return aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Long l) {
        if (d() && System.currentTimeMillis() - this.f >= l.longValue()) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("FullScreenAdTracker", "Resetting \"pending display\" state...");
            }
            this.e.set(false);
        }
    }

    public Object a() {
        return this.g;
    }

    public void a(Object obj) {
        if (!l3.a(obj) && this.f3514b.compareAndSet(false, true)) {
            this.g = obj;
            this.c = System.currentTimeMillis();
            this.a.O();
            if (o.a()) {
                o O = this.a.O();
                O.a("FullScreenAdTracker", "Setting fullscreen ad displayed: " + this.c);
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_displayed", obj);
            Long l = (Long) this.a.a(l4.I1);
            if (l.longValue() >= 0) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new C3429HISPj7KHQ7(this, 3, l, obj), l.longValue());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Long l, Object obj) {
        if (this.f3514b.get() && System.currentTimeMillis() - this.c >= l.longValue()) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("FullScreenAdTracker", "Resetting \"display\" state...");
            }
            b(obj);
        }
    }

    public void a(String str) {
        synchronized (this.i) {
            this.h.remove(str);
        }
    }
}
