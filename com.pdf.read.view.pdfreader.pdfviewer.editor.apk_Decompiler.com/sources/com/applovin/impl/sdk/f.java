package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.g3;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.t6;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;

public class f implements AppLovinBroadcastManager.Receiver {
    private t6 a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f3500b = new Object();
    private final AtomicBoolean c = new AtomicBoolean();
    private boolean d;
    private final k e;
    private final WeakReference f;
    private long g;

    public interface a {
        void onAdRefresh();
    }

    public f(k kVar, a aVar) {
        this.f = new WeakReference(aVar);
        this.e = kVar;
    }

    private void e() {
        if (((Boolean) this.e.a(g3.a7)).booleanValue()) {
            k();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0033, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0059, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void f() {
        /*
            r4 = this;
            com.applovin.impl.sdk.k r0 = r4.e
            com.applovin.impl.l4 r1 = com.applovin.impl.g3.a7
            java.lang.Object r0 = r0.a((com.applovin.impl.l4) r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0065
            java.lang.Object r0 = r4.f3500b
            monitor-enter(r0)
            boolean r1 = r4.d     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x0034
            com.applovin.impl.sdk.k r1 = r4.e     // Catch:{ all -> 0x0030 }
            r1.O()     // Catch:{ all -> 0x0030 }
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x0032
            com.applovin.impl.sdk.k r1 = r4.e     // Catch:{ all -> 0x0030 }
            com.applovin.impl.sdk.o r1 = r1.O()     // Catch:{ all -> 0x0030 }
            java.lang.String r2 = "AdRefreshManager"
            java.lang.String r3 = "Fullscreen ad dismissed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh."
            r1.a((java.lang.String) r2, (java.lang.String) r3)     // Catch:{ all -> 0x0030 }
            goto L_0x0032
        L_0x0030:
            r1 = move-exception
            goto L_0x0063
        L_0x0032:
            monitor-exit(r0)     // Catch:{ all -> 0x0030 }
            return
        L_0x0034:
            com.applovin.impl.sdk.k r1 = r4.e     // Catch:{ all -> 0x0030 }
            com.applovin.impl.sdk.SessionTracker r1 = r1.m0()     // Catch:{ all -> 0x0030 }
            boolean r1 = r1.isApplicationPaused()     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x005a
            com.applovin.impl.sdk.k r1 = r4.e     // Catch:{ all -> 0x0030 }
            r1.O()     // Catch:{ all -> 0x0030 }
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x0058
            com.applovin.impl.sdk.k r1 = r4.e     // Catch:{ all -> 0x0030 }
            com.applovin.impl.sdk.o r1 = r1.O()     // Catch:{ all -> 0x0030 }
            java.lang.String r2 = "AdRefreshManager"
            java.lang.String r3 = "Waiting for the application to enter foreground to resume the timer."
            r1.a((java.lang.String) r2, (java.lang.String) r3)     // Catch:{ all -> 0x0030 }
        L_0x0058:
            monitor-exit(r0)     // Catch:{ all -> 0x0030 }
            return
        L_0x005a:
            com.applovin.impl.t6 r1 = r4.a     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x0061
            r1.e()     // Catch:{ all -> 0x0030 }
        L_0x0061:
            monitor-exit(r0)     // Catch:{ all -> 0x0030 }
            goto L_0x0065
        L_0x0063:
            monitor-exit(r0)     // Catch:{ all -> 0x0030 }
            throw r1
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.f.f():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i() {
        l();
        a aVar = (a) this.f.get();
        if (aVar != null) {
            aVar.onAdRefresh();
        }
    }

    private void k() {
        synchronized (this.f3500b) {
            try {
                t6 t6Var = this.a;
                if (t6Var != null) {
                    t6Var.d();
                } else {
                    this.e.O();
                    if (o.a()) {
                        this.e.O().a("AdRefreshManager", "An ad load is in progress. Will pause refresh once the ad finishes loading.");
                    }
                    this.c.set(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l() {
        synchronized (this.f3500b) {
            try {
                this.a = null;
                if (!((Boolean) this.e.a(g3.b7)).booleanValue()) {
                    AppLovinBroadcastManager.unregisterReceiver(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n() {
        synchronized (this.f3500b) {
            try {
                t6 t6Var = this.a;
                if (t6Var != null) {
                    t6Var.e();
                } else {
                    this.c.set(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(long j) {
        synchronized (this.f3500b) {
            try {
                a();
                this.g = j;
                this.a = t6.a(j, this.e, new C3381OooO0Oo(this, 15));
                if (!((Boolean) this.e.a(g3.b7)).booleanValue()) {
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_displayed"));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_hidden"));
                }
                if (((Boolean) this.e.a(g3.a7)).booleanValue() && (this.e.I().c() || this.e.m0().isApplicationPaused())) {
                    this.a.d();
                }
                if (this.c.compareAndSet(true, false) && ((Boolean) this.e.a(g3.c7)).booleanValue()) {
                    this.e.O();
                    if (o.a()) {
                        this.e.O().a("AdRefreshManager", "Pausing refresh for a previous request.");
                    }
                    this.a.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long b() {
        long c2;
        synchronized (this.f3500b) {
            try {
                t6 t6Var = this.a;
                c2 = t6Var != null ? t6Var.c() : -1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2;
    }

    public void c() {
        if (((Boolean) this.e.a(g3.Z6)).booleanValue()) {
            k();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0033, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0059, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0089, code lost:
        if (r1 == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008b, code lost:
        r0 = (com.applovin.impl.sdk.f.a) r7.f.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0093, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0095, code lost:
        r0.onAdRefresh();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d() {
        /*
            r7 = this;
            com.applovin.impl.sdk.k r0 = r7.e
            com.applovin.impl.l4 r1 = com.applovin.impl.g3.Z6
            java.lang.Object r0 = r0.a((com.applovin.impl.l4) r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x009b
            java.lang.Object r0 = r7.f3500b
            monitor-enter(r0)
            boolean r1 = r7.d     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x0034
            com.applovin.impl.sdk.k r1 = r7.e     // Catch:{ all -> 0x0030 }
            r1.O()     // Catch:{ all -> 0x0030 }
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x0032
            com.applovin.impl.sdk.k r1 = r7.e     // Catch:{ all -> 0x0030 }
            com.applovin.impl.sdk.o r1 = r1.O()     // Catch:{ all -> 0x0030 }
            java.lang.String r2 = "AdRefreshManager"
            java.lang.String r3 = "Application resumed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh."
            r1.a((java.lang.String) r2, (java.lang.String) r3)     // Catch:{ all -> 0x0030 }
            goto L_0x0032
        L_0x0030:
            r1 = move-exception
            goto L_0x0099
        L_0x0032:
            monitor-exit(r0)     // Catch:{ all -> 0x0030 }
            return
        L_0x0034:
            com.applovin.impl.sdk.k r1 = r7.e     // Catch:{ all -> 0x0030 }
            com.applovin.impl.sdk.n r1 = r1.I()     // Catch:{ all -> 0x0030 }
            boolean r1 = r1.c()     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x005a
            com.applovin.impl.sdk.k r1 = r7.e     // Catch:{ all -> 0x0030 }
            r1.O()     // Catch:{ all -> 0x0030 }
            boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x0058
            com.applovin.impl.sdk.k r1 = r7.e     // Catch:{ all -> 0x0030 }
            com.applovin.impl.sdk.o r1 = r1.O()     // Catch:{ all -> 0x0030 }
            java.lang.String r2 = "AdRefreshManager"
            java.lang.String r3 = "Waiting for the full screen ad to be dismissed to resume the timer."
            r1.a((java.lang.String) r2, (java.lang.String) r3)     // Catch:{ all -> 0x0030 }
        L_0x0058:
            monitor-exit(r0)     // Catch:{ all -> 0x0030 }
            return
        L_0x005a:
            com.applovin.impl.t6 r1 = r7.a     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x0087
            long r1 = r7.g     // Catch:{ all -> 0x0030 }
            long r3 = r7.b()     // Catch:{ all -> 0x0030 }
            long r1 = r1 - r3
            com.applovin.impl.sdk.k r3 = r7.e     // Catch:{ all -> 0x0030 }
            com.applovin.impl.l4 r4 = com.applovin.impl.g3.Y6     // Catch:{ all -> 0x0030 }
            java.lang.Object r3 = r3.a((com.applovin.impl.l4) r4)     // Catch:{ all -> 0x0030 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0030 }
            long r3 = r3.longValue()     // Catch:{ all -> 0x0030 }
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 < 0) goto L_0x0082
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x0082
            r7.a()     // Catch:{ all -> 0x0030 }
            r1 = 1
            goto L_0x0088
        L_0x0082:
            com.applovin.impl.t6 r1 = r7.a     // Catch:{ all -> 0x0030 }
            r1.e()     // Catch:{ all -> 0x0030 }
        L_0x0087:
            r1 = 0
        L_0x0088:
            monitor-exit(r0)     // Catch:{ all -> 0x0030 }
            if (r1 == 0) goto L_0x009b
            java.lang.ref.WeakReference r0 = r7.f
            java.lang.Object r0 = r0.get()
            com.applovin.impl.sdk.f$a r0 = (com.applovin.impl.sdk.f.a) r0
            if (r0 == 0) goto L_0x009b
            r0.onAdRefresh()
            goto L_0x009b
        L_0x0099:
            monitor-exit(r0)     // Catch:{ all -> 0x0030 }
            throw r1
        L_0x009b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.f.d():void");
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        boolean z;
        synchronized (this.f3500b) {
            z = this.a != null;
        }
        return z;
    }

    public void j() {
        synchronized (this.f3500b) {
            k();
            this.d = true;
        }
    }

    public void m() {
        synchronized (this.f3500b) {
            n();
            this.d = false;
        }
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            c();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            d();
        } else if ("com.applovin.fullscreen_ad_displayed".equals(action)) {
            e();
        } else if ("com.applovin.fullscreen_ad_hidden".equals(action)) {
            f();
        }
    }

    public void a() {
        synchronized (this.f3500b) {
            try {
                t6 t6Var = this.a;
                if (t6Var != null) {
                    t6Var.a();
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
