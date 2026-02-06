package com.ironsource;

import android.app.Activity;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.h2;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.s7;
import java.util.Locale;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public abstract class o7<Listener extends h2> extends s7<Listener> implements AdapterAdInteractionListener {

    public class a extends ks {
        public a() {
        }

        public void a() {
            o7.this.P();
        }
    }

    public class b extends ks {
        public b() {
        }

        public void a() {
            o7.this.S();
        }
    }

    public class c extends ks {
        public c() {
        }

        public void a() {
            o7.this.Q();
        }
    }

    public class d extends ks {
        public d() {
        }

        public void a() {
            o7.this.T();
        }
    }

    public class e extends ks {
        public e() {
        }

        public void a() {
            o7.this.R();
        }
    }

    public class f extends ks {
        final /* synthetic */ int a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5036b;

        public f(int i, String str) {
            this.a = i;
            this.f5036b = str;
        }

        public void a() {
            o7.this.b(this.a, this.f5036b);
        }
    }

    public o7(vq vqVar, k1 k1Var, BaseAdAdapter<?, ?> baseAdAdapter, a3 a3Var, m5 m5Var, Listener listener) {
        super(vqVar, k1Var, baseAdAdapter, a3Var, m5Var, listener);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x005e, code lost:
        ((com.ironsource.h2) r8.f5119b).a(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0065, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x009b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void P() {
        /*
            r8 = this;
            java.lang.String r0 = "unexpected ad closed - state = "
            java.lang.String r1 = "unexpected ad closed for "
            java.lang.String r2 = "true|"
            java.lang.String r3 = "otherInstanceAvailable = "
            com.ironsource.mediationsdk.logger.IronLog r4 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r5 = r8.d()
            r4.verbose(r5)
            java.lang.Object r5 = r8.q
            monitor-enter(r5)
            com.ironsource.s7$h r6 = r8.e     // Catch:{ all -> 0x0047 }
            com.ironsource.s7$h r7 = com.ironsource.s7.h.SHOWING     // Catch:{ all -> 0x0047 }
            if (r6 != r7) goto L_0x0066
            com.ironsource.s7$h r0 = com.ironsource.s7.h.NONE     // Catch:{ all -> 0x0047 }
            r8.a((com.ironsource.s7.h) r0)     // Catch:{ all -> 0x0047 }
            com.ironsource.c2 r0 = r8.d     // Catch:{ all -> 0x0047 }
            if (r0 == 0) goto L_0x005d
            java.lang.String r0 = ""
            com.ironsource.k1 r1 = r8.a     // Catch:{ all -> 0x0047 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = r1.a()     // Catch:{ all -> 0x0047 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r4 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ all -> 0x0047 }
            if (r1 != r4) goto L_0x0052
            Listener r0 = r8.f5119b     // Catch:{ all -> 0x0047 }
            com.ironsource.h2 r0 = (com.ironsource.h2) r0     // Catch:{ all -> 0x0047 }
            java.lang.String r0 = r0.d()     // Catch:{ all -> 0x0047 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0047 }
            r1.<init>(r3)     // Catch:{ all -> 0x0047 }
            int r3 = r0.length()     // Catch:{ all -> 0x0047 }
            if (r3 <= 0) goto L_0x0049
            java.lang.String r0 = r2.concat(r0)     // Catch:{ all -> 0x0047 }
            goto L_0x004b
        L_0x0047:
            r0 = move-exception
            goto L_0x009c
        L_0x0049:
            java.lang.String r0 = "false"
        L_0x004b:
            r1.append(r0)     // Catch:{ all -> 0x0047 }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x0047 }
        L_0x0052:
            com.ironsource.c2 r1 = r8.d     // Catch:{ all -> 0x0047 }
            com.ironsource.m0 r1 = r1.i     // Catch:{ all -> 0x0047 }
            java.lang.String r2 = r8.j()     // Catch:{ all -> 0x0047 }
            r1.a((java.lang.String) r2, (java.lang.String) r0)     // Catch:{ all -> 0x0047 }
        L_0x005d:
            monitor-exit(r5)     // Catch:{ all -> 0x0047 }
            Listener r0 = r8.f5119b
            com.ironsource.h2 r0 = (com.ironsource.h2) r0
            r0.a(r8)
            return
        L_0x0066:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0047 }
            r2.<init>(r1)     // Catch:{ all -> 0x0047 }
            java.lang.String r1 = r8.k()     // Catch:{ all -> 0x0047 }
            r2.append(r1)     // Catch:{ all -> 0x0047 }
            java.lang.String r1 = " - state = "
            r2.append(r1)     // Catch:{ all -> 0x0047 }
            com.ironsource.s7$h r1 = r8.e     // Catch:{ all -> 0x0047 }
            r2.append(r1)     // Catch:{ all -> 0x0047 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x0047 }
            r4.error(r1)     // Catch:{ all -> 0x0047 }
            com.ironsource.c2 r1 = r8.d     // Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x009a
            com.ironsource.lw r1 = r1.j     // Catch:{ all -> 0x0047 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0047 }
            r2.<init>(r0)     // Catch:{ all -> 0x0047 }
            com.ironsource.s7$h r0 = r8.e     // Catch:{ all -> 0x0047 }
            r2.append(r0)     // Catch:{ all -> 0x0047 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0047 }
            r1.l(r0)     // Catch:{ all -> 0x0047 }
        L_0x009a:
            monitor-exit(r5)     // Catch:{ all -> 0x0047 }
            return
        L_0x009c:
            monitor-exit(r5)     // Catch:{ all -> 0x0047 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.o7.P():void");
    }

    /* access modifiers changed from: private */
    public void Q() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.i.d(j());
        }
        ((h2) this.f5119b).c(this);
    }

    /* access modifiers changed from: private */
    public void R() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.i.l(j());
        }
        ((h2) this.f5119b).b(this);
    }

    /* access modifiers changed from: private */
    public void S() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.i.i(j());
        }
        ((h2) this.f5119b).d(this);
    }

    /* access modifiers changed from: private */
    public void T() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.i.k(j());
        }
    }

    public static String a(s7.h hVar, int i, String str) {
        Locale locale = Locale.ENGLISH;
        return "unexpected show failed, state - " + hVar + ", error - " + i + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str;
    }

    /* access modifiers changed from: private */
    public void b(int i, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i + ", " + str));
        s7.h hVar = this.e;
        if (hVar == s7.h.SHOWING) {
            a(s7.h.FAILED);
            c2 c2Var = this.d;
            if (c2Var != null) {
                c2Var.i.a(j(), i, str, "");
            }
            ((h2) this.f5119b).a(new IronSourceError(i, str), this);
            return;
        }
        String a2 = a(hVar, i, str);
        ironLog.error(a(a2));
        c2 c2Var2 = this.d;
        if (c2Var2 != null) {
            c2Var2.j.t(a2);
        }
    }

    public boolean B() {
        if (this.k == null || !y()) {
            return false;
        }
        try {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
            if (baseAdAdapter instanceof AdapterAdFullScreenInterface) {
                return ((AdapterAdFullScreenInterface) baseAdAdapter).isAdAvailable(this.k);
            }
            IronLog.INTERNAL.error(a("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface"));
            c2 c2Var = this.d;
            if (c2Var != null) {
                c2Var.j.g("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface");
            }
            return false;
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("isReadyToShow - exception = ", th);
            OyIbF7L6XB.append(th.getMessage());
            OyIbF7L6XB.append(" - state = ");
            OyIbF7L6XB.append(this.e);
            String sb = OyIbF7L6XB.toString();
            IronLog.INTERNAL.error(a(sb));
            c2 c2Var2 = this.d;
            if (c2Var2 != null) {
                c2Var2.j.g(sb);
            }
        }
    }

    public void onAdClosed() {
        if (!u().c()) {
            P();
        } else {
            u().a(new a());
        }
    }

    public void onAdEnded() {
        if (!u().c()) {
            Q();
        } else {
            u().a(new c());
        }
    }

    public void onAdShowFailed(int i, String str) {
        if (!u().c()) {
            b(i, str);
        } else {
            u().a(new f(i, str));
        }
    }

    public void onAdShowSuccess() {
        if (!u().c()) {
            R();
        } else {
            u().a(new e());
        }
    }

    public void onAdStarted() {
        if (!u().c()) {
            S();
        } else {
            u().a(new b());
        }
    }

    public void onAdVisible() {
        if (!u().c()) {
            T();
        } else {
            u().a(new d());
        }
    }

    public void a(Activity activity, Placement placement) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("placementName = " + placement.getPlacementName()));
        try {
            this.g = placement;
            a(s7.h.SHOWING);
            this.d.i.a(activity, j());
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
            if (baseAdAdapter instanceof AdapterAdFullScreenInterface) {
                ((AdapterAdFullScreenInterface) baseAdAdapter).showAd(this.k, this);
                return;
            }
            ironLog.error(a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
            c2 c2Var = this.d;
            if (c2Var != null) {
                c2Var.j.g("showAd - adapter not instance of AdapterAdFullScreenInterface");
            }
        } catch (Throwable th) {
            q9.d().a(th);
            a(s7.h.FAILED);
            String str = "showAd - exception = " + th.getMessage() + " - state = " + this.e;
            IronLog.INTERNAL.error(a(str));
            c2 c2Var2 = this.d;
            if (c2Var2 != null) {
                c2Var2.j.g(str);
            }
            onAdShowFailed(y1.h(this.a.a()), str);
        }
    }

    public void b(boolean z) {
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.i.a(z);
        }
    }
}
