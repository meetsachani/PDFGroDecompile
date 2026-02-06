package com.ironsource;

import android.app.Activity;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.o7;
import com.ironsource.p7;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public abstract class n7<Smash extends o7<?>, Listener extends AdapterAdInteractionListener> extends p7<Smash, Listener> implements h2 {

    public class a extends ks {
        final /* synthetic */ Activity a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Placement f5017b;

        public a(Activity activity, Placement placement) {
            this.a = activity;
            this.f5017b = placement;
        }

        public void a() {
            n7.this.b(this.a, this.f5017b);
        }
    }

    public n7(fg fgVar, eg egVar, t0 t0Var, xk xkVar, IronSourceSegment ironSourceSegment) {
        super(fgVar, egVar, t0Var, xkVar, ironSourceSegment);
    }

    private String a(List<Smash> list) {
        StringBuilder sb = new StringBuilder();
        for (Smash smash : list) {
            if (smash.e() != null) {
                sb.append(smash.c());
                sb.append(":");
                sb.append(smash.e());
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARNING: type inference failed for: r2v7, types: [com.ironsource.s7] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(android.app.Activity r8, com.ironsource.mediationsdk.model.Placement r9) {
        /*
            r7 = this;
            java.lang.String r0 = "placement "
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "state = "
            r2.<init>(r3)
            com.ironsource.p7$f r3 = r7.p
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r2 = r7.b((java.lang.String) r2)
            r1.verbose(r2)
            java.lang.Object r1 = r7.x
            monitor-enter(r1)
            r7.i = r9     // Catch:{ all -> 0x0044 }
            com.ironsource.c2 r2 = r7.s     // Catch:{ all -> 0x0044 }
            com.ironsource.m0 r2 = r2.i     // Catch:{ all -> 0x0044 }
            java.lang.String r3 = r7.n()     // Catch:{ all -> 0x0044 }
            r2.a((android.app.Activity) r8, (java.lang.String) r3)     // Catch:{ all -> 0x0044 }
            com.ironsource.p7$f r2 = r7.p     // Catch:{ all -> 0x0044 }
            com.ironsource.p7$f r3 = com.ironsource.p7.f.SHOWING     // Catch:{ all -> 0x0044 }
            r4 = 0
            if (r2 != r3) goto L_0x0047
            java.lang.String r9 = "can't show ad while an ad is already showing"
            com.ironsource.mediationsdk.logger.IronSourceError r0 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0044 }
            com.ironsource.t0 r2 = r7.o     // Catch:{ all -> 0x0044 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r2 = r2.b()     // Catch:{ all -> 0x0044 }
            int r2 = com.ironsource.y1.g(r2)     // Catch:{ all -> 0x0044 }
            r0.<init>(r2, r9)     // Catch:{ all -> 0x0044 }
            goto L_0x00a5
        L_0x0044:
            r8 = move-exception
            goto L_0x00fa
        L_0x0047:
            com.ironsource.p7$f r5 = com.ironsource.p7.f.READY_TO_SHOW     // Catch:{ all -> 0x0044 }
            if (r2 == r5) goto L_0x0055
            java.lang.String r9 = "show called while no ads are available"
            com.ironsource.mediationsdk.logger.IronSourceError r0 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0044 }
            r2 = 509(0x1fd, float:7.13E-43)
            r0.<init>(r2, r9)     // Catch:{ all -> 0x0044 }
            goto L_0x00a5
        L_0x0055:
            if (r9 != 0) goto L_0x0069
            java.lang.String r9 = "empty default placement"
            com.ironsource.mediationsdk.logger.IronSourceError r0 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0044 }
            com.ironsource.t0 r2 = r7.o     // Catch:{ all -> 0x0044 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r2 = r2.b()     // Catch:{ all -> 0x0044 }
            int r2 = com.ironsource.y1.b(r2)     // Catch:{ all -> 0x0044 }
            r0.<init>(r2, r9)     // Catch:{ all -> 0x0044 }
            goto L_0x00a5
        L_0x0069:
            com.ironsource.jg r2 = r7.E     // Catch:{ all -> 0x0044 }
            com.ironsource.environment.ContextProvider r5 = com.ironsource.environment.ContextProvider.getInstance()     // Catch:{ all -> 0x0044 }
            android.content.Context r5 = r5.getApplicationContext()     // Catch:{ all -> 0x0044 }
            com.ironsource.t0 r6 = r7.o     // Catch:{ all -> 0x0044 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r6 = r6.b()     // Catch:{ all -> 0x0044 }
            boolean r2 = r2.b(r5, r9, r6)     // Catch:{ all -> 0x0044 }
            if (r2 == 0) goto L_0x00a4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0044 }
            r2.<init>(r0)     // Catch:{ all -> 0x0044 }
            java.lang.String r9 = r9.getPlacementName()     // Catch:{ all -> 0x0044 }
            r2.append(r9)     // Catch:{ all -> 0x0044 }
            java.lang.String r9 = " is capped"
            r2.append(r9)     // Catch:{ all -> 0x0044 }
            java.lang.String r9 = r2.toString()     // Catch:{ all -> 0x0044 }
            com.ironsource.mediationsdk.logger.IronSourceError r0 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0044 }
            com.ironsource.t0 r2 = r7.o     // Catch:{ all -> 0x0044 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r2 = r2.b()     // Catch:{ all -> 0x0044 }
            int r2 = com.ironsource.y1.f(r2)     // Catch:{ all -> 0x0044 }
            r0.<init>(r2, r9)     // Catch:{ all -> 0x0044 }
            goto L_0x00a5
        L_0x00a4:
            r0 = r4
        L_0x00a5:
            if (r0 == 0) goto L_0x00ba
            com.ironsource.mediationsdk.logger.IronLog r9 = com.ironsource.mediationsdk.logger.IronLog.API     // Catch:{ all -> 0x0044 }
            java.lang.String r2 = r0.getErrorMessage()     // Catch:{ all -> 0x0044 }
            java.lang.String r2 = r7.b((java.lang.String) r2)     // Catch:{ all -> 0x0044 }
            r9.error(r2)     // Catch:{ all -> 0x0044 }
            java.lang.String r9 = ""
        L_0x00b6:
            r7.a((com.ironsource.mediationsdk.logger.IronSourceError) r0, (java.lang.String) r9)     // Catch:{ all -> 0x0044 }
            goto L_0x00f1
        L_0x00ba:
            com.ironsource.kx<Smash> r9 = r7.a     // Catch:{ all -> 0x0044 }
            java.util.List r9 = r9.b()     // Catch:{ all -> 0x0044 }
            com.ironsource.px r0 = new com.ironsource.px     // Catch:{ all -> 0x0044 }
            com.ironsource.t0 r2 = r7.o     // Catch:{ all -> 0x0044 }
            r0.<init>(r2)     // Catch:{ all -> 0x0044 }
            com.ironsource.s7 r2 = r0.c(r9)     // Catch:{ all -> 0x0044 }
            r4 = r2
            com.ironsource.o7 r4 = (com.ironsource.o7) r4     // Catch:{ all -> 0x0044 }
            java.util.List r0 = r0.b(r9)     // Catch:{ all -> 0x0044 }
            r7.a(r4, r0)     // Catch:{ all -> 0x0044 }
            if (r4 == 0) goto L_0x00de
            r7.a((com.ironsource.p7.f) r3)     // Catch:{ all -> 0x0044 }
            r7.i(r4)     // Catch:{ all -> 0x0044 }
            goto L_0x00f1
        L_0x00de:
            com.ironsource.t0 r0 = r7.o     // Catch:{ all -> 0x0044 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r0 = r0.b()     // Catch:{ all -> 0x0044 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0044 }
            com.ironsource.mediationsdk.logger.IronSourceError r0 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildNoAdsToShowError(r0)     // Catch:{ all -> 0x0044 }
            java.lang.String r9 = r7.a(r9)     // Catch:{ all -> 0x0044 }
            goto L_0x00b6
        L_0x00f1:
            monitor-exit(r1)     // Catch:{ all -> 0x0044 }
            if (r4 == 0) goto L_0x00f9
            com.ironsource.mediationsdk.model.Placement r9 = r7.i
            r7.a((android.app.Activity) r8, (com.ironsource.o7<?>) r4, (com.ironsource.mediationsdk.model.Placement) r9)
        L_0x00f9:
            return
        L_0x00fa:
            monitor-exit(r1)     // Catch:{ all -> 0x0044 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.n7.b(android.app.Activity, com.ironsource.mediationsdk.model.Placement):void");
    }

    public void c(o7<?> o7Var) {
        IronLog.INTERNAL.verbose(b(o7Var.k()));
        this.t.a();
    }

    public String d() {
        StringBuilder sb = new StringBuilder();
        if (this.p == p7.f.READY_TO_SHOW) {
            for (Smash smash : this.a.b()) {
                if (smash.y()) {
                    sb.append(smash.c());
                    sb.append(";");
                }
            }
        }
        return sb.toString();
    }

    public boolean u() {
        if (!x()) {
            return false;
        }
        if (this.j && !IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) {
            return false;
        }
        for (Smash B : this.a.b()) {
            if (B.B()) {
                return true;
            }
        }
        return false;
    }

    public boolean v() {
        return false;
    }

    public n7(t0 t0Var, xk xkVar, IronSourceSegment ironSourceSegment) {
        super(t0Var, xkVar, ironSourceSegment);
    }

    public void a(Activity activity, Placement placement) {
        if (!c()) {
            b(activity, placement);
        } else {
            a((Runnable) new a(activity, placement));
        }
    }

    public void b(o7<?> o7Var) {
        IronLog.INTERNAL.verbose(b(o7Var.k()));
        this.t.g(o7Var.f());
    }

    public void d(o7<?> o7Var) {
        IronLog.INTERNAL.verbose(b(o7Var.k()));
        this.t.b();
    }

    private void a(Activity activity, o7<?> o7Var, Placement placement) {
        if (this.o.h().e()) {
            this.r.a();
        }
        o7Var.a(activity, placement);
    }

    public void a(IronSourceError ironSourceError, o7<?> o7Var) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b(o7Var.k() + " - error = " + ironSourceError));
        this.f5057b.put(o7Var.c(), h.a.ISAuctionPerformanceFailedToShow);
        a(p7.f.READY_TO_LOAD);
        a(ironSourceError, o7Var, "");
    }

    private void a(IronSourceError ironSourceError, o7<?> o7Var, String str) {
        this.s.i.a(n(), ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), str);
        this.q.g();
        this.t.a(ironSourceError, o7Var != null ? o7Var.f() : null);
        if (this.o.h().e()) {
            b(false);
        }
    }

    private void a(IronSourceError ironSourceError, String str) {
        a(ironSourceError, (o7<?>) null, str);
    }

    public void a(o7<?> o7Var) {
        IronLog.INTERNAL.verbose(b(o7Var.k()));
        if (this.p == p7.f.SHOWING) {
            a(p7.f.READY_TO_LOAD);
        }
        this.q.f();
        this.t.a(o7Var.f());
    }

    private void a(@Nullable Smash smash, List<Smash> list) {
        for (Smash smash2 : list) {
            if (smash == null || smash2 != smash) {
                smash2.b(false);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose(b(smash2.k() + " - not ready to show"));
            } else {
                smash.b(true);
                return;
            }
        }
    }
}
