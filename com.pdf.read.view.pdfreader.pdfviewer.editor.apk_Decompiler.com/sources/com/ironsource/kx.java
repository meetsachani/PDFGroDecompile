package com.ironsource;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.m2;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.s7;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class kx<Smash extends s7<?>> {
    ConcurrentHashMap<String, CopyOnWriteArrayList<Smash>> a = new ConcurrentHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private String f4881b = "";
    private String c = "";
    s7<?> d;
    private final List<String> e;
    private final int f;
    private final Timer g = new Timer();
    lx h;
    private final int i = 5;

    public class a extends TimerTask {
        final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        public void run() {
            try {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("removing waterfall with id " + this.a + " from memory");
                kx.this.a.remove(this.a);
                ironLog.verbose("waterfall size is currently " + kx.this.a.size());
            } finally {
                cancel();
            }
        }
    }

    public kx(List<String> list, int i2, lx lxVar) {
        this.e = list;
        this.f = i2;
        this.h = lxVar;
    }

    private void a() {
        for (s7 s7Var : b()) {
            if (!s7Var.equals(this.d)) {
                s7Var.M();
            }
        }
    }

    private synchronized boolean e() {
        s7<?> s7Var;
        s7Var = this.d;
        return s7Var != null && s7Var.C() && this.d.h().equals(this.c);
    }

    public List<Smash> b() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.a.get(this.f4881b);
        return copyOnWriteArrayList == null ? new CopyOnWriteArrayList() : copyOnWriteArrayList;
    }

    public String c() {
        return this.f4881b;
    }

    public s7<?> d() {
        return this.d;
    }

    public void a(m2.a aVar, CopyOnWriteArrayList<Smash> copyOnWriteArrayList, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("updating new waterfall with id " + str);
        a();
        if (aVar == m2.a.AUTOMATIC_LOAD_WHILE_SHOW || aVar == m2.a.MANUAL_WITH_LOAD_ON_SHOW) {
            this.a.put(str, copyOnWriteArrayList);
            if (!TextUtils.isEmpty(this.c)) {
                if (e()) {
                    StringBuilder sb = new StringBuilder("ad from previous waterfall ");
                    sb.append(this.c);
                    sb.append(" is still showing - the current waterfall ");
                    C5436HISPj7KHQ7.OooOO0o(sb, this.f4881b, " will be deleted instead", ironLog);
                    String str2 = this.f4881b;
                    this.f4881b = this.c;
                    this.c = str2;
                }
                this.g.schedule(new a(this.c), (long) this.f);
            }
        } else {
            this.a.clear();
            this.a.put(str, copyOnWriteArrayList);
        }
        this.c = this.f4881b;
        this.f4881b = str;
        if (this.a.size() > 5) {
            this.h.a(this.a.size());
        }
    }

    public synchronized void b(s7<?> s7Var) {
        IronLog.INTERNAL.verbose();
        this.d = s7Var;
    }

    public synchronized void a(s7<?> s7Var) {
        IronLog.INTERNAL.verbose();
        s7<?> s7Var2 = this.d;
        if (s7Var2 != null && !s7Var2.equals(s7Var)) {
            this.d.M();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003a, code lost:
        if (r0.e.contains(r3) == false) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0046, code lost:
        if (r0.d.n().equals(r3) == false) goto L_0x0049;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x004b A[Catch:{ all -> 0x0012 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean a(com.ironsource.m2.a r1, java.lang.String r2, java.lang.String r3, com.ironsource.mediationsdk.LoadWhileShowSupportState r4, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface r5, com.ironsource.mediationsdk.IronSource.AD_UNIT r6) {
        /*
            r0 = this;
            monitor-enter(r0)
            boolean r5 = r0.a((com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface) r5, (com.ironsource.mediationsdk.IronSource.AD_UNIT) r6, (java.lang.String) r2)     // Catch:{ all -> 0x0012 }
            if (r5 == 0) goto L_0x0008
            goto L_0x0048
        L_0x0008:
            com.ironsource.m2$a r5 = com.ironsource.m2.a.AUTOMATIC_LOAD_WHILE_SHOW     // Catch:{ all -> 0x0012 }
            r6 = 1
            if (r1 == r5) goto L_0x0014
            com.ironsource.m2$a r5 = com.ironsource.m2.a.MANUAL_WITH_LOAD_ON_SHOW     // Catch:{ all -> 0x0012 }
            if (r1 == r5) goto L_0x0014
            goto L_0x0049
        L_0x0012:
            r1 = move-exception
            goto L_0x0063
        L_0x0014:
            com.ironsource.s7<?> r1 = r0.d     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0049
            boolean r1 = r1.C()     // Catch:{ all -> 0x0012 }
            if (r1 != 0) goto L_0x001f
            goto L_0x0049
        L_0x001f:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r1 = com.ironsource.mediationsdk.LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_NETWORK     // Catch:{ all -> 0x0012 }
            if (r4 != r1) goto L_0x0030
            com.ironsource.s7<?> r1 = r0.d     // Catch:{ all -> 0x0012 }
            java.lang.String r1 = r1.c()     // Catch:{ all -> 0x0012 }
            boolean r1 = r1.equals(r2)     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0030
            goto L_0x0048
        L_0x0030:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r1 = com.ironsource.mediationsdk.LoadWhileShowSupportState.NONE     // Catch:{ all -> 0x0012 }
            if (r4 == r1) goto L_0x003c
            java.util.List<java.lang.String> r1 = r0.e     // Catch:{ all -> 0x0012 }
            boolean r1 = r1.contains(r3)     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0049
        L_0x003c:
            com.ironsource.s7<?> r1 = r0.d     // Catch:{ all -> 0x0012 }
            java.lang.String r1 = r1.n()     // Catch:{ all -> 0x0012 }
            boolean r1 = r1.equals(r3)     // Catch:{ all -> 0x0012 }
            if (r1 == 0) goto L_0x0049
        L_0x0048:
            r6 = 0
        L_0x0049:
            if (r6 != 0) goto L_0x0061
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch:{ all -> 0x0012 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0012 }
            r3.<init>()     // Catch:{ all -> 0x0012 }
            r3.append(r2)     // Catch:{ all -> 0x0012 }
            java.lang.String r2 = " will not be added to the auction request"
            r3.append(r2)     // Catch:{ all -> 0x0012 }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x0012 }
            r1.verbose(r2)     // Catch:{ all -> 0x0012 }
        L_0x0061:
            monitor-exit(r0)
            return r6
        L_0x0063:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.kx.a(com.ironsource.m2$a, java.lang.String, java.lang.String, com.ironsource.mediationsdk.LoadWhileShowSupportState, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface, com.ironsource.mediationsdk.IronSource$AD_UNIT):boolean");
    }

    public boolean a(AdapterBaseInterface adapterBaseInterface, IronSource.AD_UNIT ad_unit, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !(adapterBaseInterface instanceof AdapterSettingsInterface) || !((AdapterSettingsInterface) adapterBaseInterface).isUsingActivityBeforeImpression(ad_unit)) {
            return false;
        }
        ironLog.verbose(str + " - is using activity before impression and activity is null");
        return true;
    }
}
