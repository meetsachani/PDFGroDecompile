package com.ironsource;

import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.ironsource.b8;
import com.ironsource.c2;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.hi;
import com.ironsource.ii;
import com.ironsource.jg;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.i;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.n;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.s7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class p7<Smash extends s7<?>, Listener extends AdapterAdListener> implements p2, r4, b2, hn, fp, o, lx, z7, vq {
    private AdInfo A;
    private xk B;
    final ii C;
    final ii.a D;
    protected final jg E;
    private final jg.a F;
    private boolean G;
    private jv H;
    private AtomicBoolean I;
    @Nullable
    private gk J;
    protected kx<Smash> a;

    /* renamed from: b  reason: collision with root package name */
    protected ConcurrentHashMap<String, h.a> f5057b;
    protected com.ironsource.mediationsdk.e c;
    protected h d;
    protected int e;
    protected String f;
    protected JSONObject g;
    protected m5 h;
    protected Placement i;
    protected boolean j;
    private NetworkStateReceiver k;
    protected vt l;
    protected ib m;
    protected ib n;
    protected t0 o;
    protected f p;
    protected o2 q;
    protected oc r;
    protected c2 s;
    protected j2 t;
    protected r u;
    protected IronSourceSegment v;
    protected UUID w;
    protected final Object x;
    private long y;
    private Boolean z;

    public class a extends ks {
        public a() {
        }

        public void a() {
            p7.this.B();
        }
    }

    public class b implements Runnable {
        final /* synthetic */ NetworkSettings a;

        public b(NetworkSettings networkSettings) {
            this.a = networkSettings;
        }

        public void run() {
            p7.this.c(this.a);
        }
    }

    public class c extends TimerTask {
        public c() {
        }

        public void run() {
            p7.this.D();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        public void run() {
            p7.this.g = new JSONObject();
            p7.this.s.h.a((Double) null);
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            p7.this.b(hashMap, arrayList, sb, arrayList2);
            p7.this.a((Map<String, Object>) hashMap, (List<String>) arrayList, sb, (List<y7>) arrayList2);
        }
    }

    public class e implements b8.b {
        final /* synthetic */ Map a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ StringBuilder f5059b;
        final /* synthetic */ List c;

        public e(Map map, StringBuilder sb, List list) {
            this.a = map;
            this.f5059b = sb;
            this.c = list;
        }

        public void a(@NotNull List<c8> list, long j, @NotNull List<String> list2) {
            p7.this.s.g.a(j);
            for (c8 next : list) {
                NetworkSettings a2 = p7.this.o.a(next.c());
                Map a3 = p7.this.b(a2, com.ironsource.mediationsdk.c.b().b(a2, p7.this.o.b(), p7.this.k()));
                if (next.a() != null) {
                    this.a.put(next.c(), next.a());
                    StringBuilder sb = this.f5059b;
                    sb.append(next.d());
                    sb.append(next.c());
                    sb.append(",");
                    p7.this.s.g.a(a3, next.e());
                } else {
                    p7.this.s.g.a(a3, next.e(), next.b());
                }
            }
            for (String a4 : list2) {
                NetworkSettings a5 = p7.this.o.a(a4);
                p7.this.s.g.b(p7.this.b(a5, com.ironsource.mediationsdk.c.b().b(a5, p7.this.o.b(), p7.this.k())), j);
            }
            p7.this.a((Map<String, Object>) this.a, (List<String>) this.c, this.f5059b.toString());
        }

        public void onFailure(String str) {
            p7.this.s.g.a(str);
            p7.this.a((Map<String, Object>) this.a, (List<String>) this.c, this.f5059b.toString());
        }
    }

    public enum f {
        NONE,
        READY_TO_LOAD,
        AUCTION,
        LOADING,
        READY_TO_SHOW,
        SHOWING
    }

    public p7(fg fgVar, eg egVar, t0 t0Var, xk xkVar, IronSourceSegment ironSourceSegment) {
        this.f = "";
        this.j = false;
        this.x = new Object();
        this.y = 0;
        this.I = new AtomicBoolean(false);
        this.w = UUID.randomUUID();
        this.C = fgVar.k();
        this.D = egVar.e();
        this.E = fgVar.C();
        this.F = egVar.m();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("adUnit = " + t0Var.b() + ", loading mode = " + t0Var.h().a());
        StringBuilder sb = new StringBuilder();
        sb.append(t0Var.b());
        sb.append(" initiated object per waterfall mode");
        IronSourceUtils.sendAutomationLog(sb.toString());
        ib ibVar = new ib();
        this.J = a(t0Var);
        this.v = ironSourceSegment;
        this.o = t0Var;
        this.s = new c2(t0Var.b(), c2.b.MEDIATION, this);
        this.t = g();
        this.q = h();
        a(f.NONE);
        this.B = xkVar;
        this.a = new kx<>(this.o.d().f(), this.o.d().i(), this);
        this.s.e.a(o(), this.o.h().a().toString());
        this.f5057b = new ConcurrentHashMap<>();
        this.i = null;
        G();
        this.g = new JSONObject();
        if (this.o.q()) {
            this.c = new com.ironsource.mediationsdk.e(new com.ironsource.mediationsdk.f(this.o.d(), IronSourceUtils.getSessionId()));
        }
        this.d = new h(this.o.j(), this.o.d().c());
        s();
        r();
        this.m = new ib();
        a(f.READY_TO_LOAD);
        this.r = new oc(t0Var.a(), this);
        this.u = new r();
        this.s.e.a(ib.a(ibVar));
        if (this.o.h().e()) {
            ironLog.verbose("first automatic load");
            A();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0100, code lost:
        if (r4.o.q() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0102, code lost:
        r0.verbose(b("auction disabled"));
        L();
        C();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void B() {
        /*
            r4 = this;
            com.ironsource.mediationsdk.logger.IronLog r0 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r1 = r4.i()
            r0.verbose(r1)
            java.lang.Object r1 = r4.x
            monitor-enter(r1)
            com.ironsource.t0 r2 = r4.o     // Catch:{ all -> 0x0039 }
            com.ironsource.m2 r2 = r2.h()     // Catch:{ all -> 0x0039 }
            boolean r2 = r2.e()     // Catch:{ all -> 0x0039 }
            if (r2 == 0) goto L_0x003c
            com.ironsource.vt r2 = r4.l     // Catch:{ all -> 0x0039 }
            boolean r2 = r2.a()     // Catch:{ all -> 0x0039 }
            if (r2 == 0) goto L_0x003c
            java.lang.String r2 = "all smashes are capped"
            java.lang.String r3 = r4.b((java.lang.String) r2)     // Catch:{ all -> 0x0039 }
            r0.verbose(r3)     // Catch:{ all -> 0x0039 }
            com.ironsource.t0 r0 = r4.o     // Catch:{ all -> 0x0039 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r0 = r0.b()     // Catch:{ all -> 0x0039 }
            int r0 = com.ironsource.y1.a(r0)     // Catch:{ all -> 0x0039 }
            r3 = 0
            r4.a((int) r0, (java.lang.String) r2, (boolean) r3)     // Catch:{ all -> 0x0039 }
            monitor-exit(r1)     // Catch:{ all -> 0x0039 }
            return
        L_0x0039:
            r0 = move-exception
            goto L_0x0112
        L_0x003c:
            boolean r2 = r4.t()     // Catch:{ all -> 0x0039 }
            if (r2 != 0) goto L_0x0067
            com.ironsource.p7$f r2 = r4.p     // Catch:{ all -> 0x0039 }
            com.ironsource.p7$f r3 = com.ironsource.p7.f.SHOWING     // Catch:{ all -> 0x0039 }
            if (r2 != r3) goto L_0x0067
            java.lang.String r0 = "load cannot be invoked while showing an ad"
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.API     // Catch:{ all -> 0x0039 }
            java.lang.String r3 = r4.b((java.lang.String) r0)     // Catch:{ all -> 0x0039 }
            r2.error(r3)     // Catch:{ all -> 0x0039 }
            com.ironsource.mediationsdk.logger.IronSourceError r2 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0039 }
            com.ironsource.t0 r3 = r4.o     // Catch:{ all -> 0x0039 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r3 = r3.b()     // Catch:{ all -> 0x0039 }
            int r3 = com.ironsource.y1.d(r3)     // Catch:{ all -> 0x0039 }
            r2.<init>(r3, r0)     // Catch:{ all -> 0x0039 }
            r4.a((com.ironsource.mediationsdk.logger.IronSourceError) r2)     // Catch:{ all -> 0x0039 }
            monitor-exit(r1)     // Catch:{ all -> 0x0039 }
            return
        L_0x0067:
            com.ironsource.t0 r2 = r4.o     // Catch:{ all -> 0x0039 }
            com.ironsource.m2 r2 = r2.h()     // Catch:{ all -> 0x0039 }
            com.ironsource.m2$a r2 = r2.a()     // Catch:{ all -> 0x0039 }
            com.ironsource.m2$a r3 = com.ironsource.m2.a.AUTOMATIC_LOAD_WHILE_SHOW     // Catch:{ all -> 0x0039 }
            if (r2 == r3) goto L_0x00aa
            com.ironsource.t0 r2 = r4.o     // Catch:{ all -> 0x0039 }
            com.ironsource.m2 r2 = r2.h()     // Catch:{ all -> 0x0039 }
            com.ironsource.m2$a r2 = r2.a()     // Catch:{ all -> 0x0039 }
            com.ironsource.m2$a r3 = com.ironsource.m2.a.MANUAL_WITH_LOAD_ON_SHOW     // Catch:{ all -> 0x0039 }
            if (r2 == r3) goto L_0x00aa
            com.ironsource.p7$f r2 = r4.p     // Catch:{ all -> 0x0039 }
            com.ironsource.p7$f r3 = com.ironsource.p7.f.READY_TO_LOAD     // Catch:{ all -> 0x0039 }
            if (r2 == r3) goto L_0x008d
            com.ironsource.p7$f r3 = com.ironsource.p7.f.READY_TO_SHOW     // Catch:{ all -> 0x0039 }
            if (r2 != r3) goto L_0x009d
        L_0x008d:
            com.ironsource.mediationsdk.n r2 = com.ironsource.mediationsdk.n.a()     // Catch:{ all -> 0x0039 }
            com.ironsource.t0 r3 = r4.o     // Catch:{ all -> 0x0039 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r3 = r3.b()     // Catch:{ all -> 0x0039 }
            boolean r2 = r2.b(r3)     // Catch:{ all -> 0x0039 }
            if (r2 == 0) goto L_0x00aa
        L_0x009d:
            com.ironsource.mediationsdk.logger.IronLog r0 = com.ironsource.mediationsdk.logger.IronLog.API     // Catch:{ all -> 0x0039 }
            java.lang.String r2 = "load is already in progress"
            java.lang.String r2 = r4.b((java.lang.String) r2)     // Catch:{ all -> 0x0039 }
            r0.error(r2)     // Catch:{ all -> 0x0039 }
            monitor-exit(r1)     // Catch:{ all -> 0x0039 }
            return
        L_0x00aa:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ all -> 0x0039 }
            r2.<init>()     // Catch:{ all -> 0x0039 }
            r4.g = r2     // Catch:{ all -> 0x0039 }
            r4.F()     // Catch:{ all -> 0x0039 }
            boolean r2 = r4.v()     // Catch:{ all -> 0x0039 }
            if (r2 == 0) goto L_0x00c2
            com.ironsource.c2 r2 = r4.s     // Catch:{ all -> 0x0039 }
            com.ironsource.bn r2 = r2.f     // Catch:{ all -> 0x0039 }
            r2.a()     // Catch:{ all -> 0x0039 }
            goto L_0x00cd
        L_0x00c2:
            com.ironsource.c2 r2 = r4.s     // Catch:{ all -> 0x0039 }
            com.ironsource.bn r2 = r2.f     // Catch:{ all -> 0x0039 }
            boolean r3 = r4.q()     // Catch:{ all -> 0x0039 }
            r2.a((boolean) r3)     // Catch:{ all -> 0x0039 }
        L_0x00cd:
            com.ironsource.ib r2 = new com.ironsource.ib     // Catch:{ all -> 0x0039 }
            r2.<init>()     // Catch:{ all -> 0x0039 }
            r4.n = r2     // Catch:{ all -> 0x0039 }
            com.ironsource.t0 r2 = r4.o     // Catch:{ all -> 0x0039 }
            boolean r2 = r2.q()     // Catch:{ all -> 0x0039 }
            if (r2 == 0) goto L_0x00f4
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.h$a> r2 = r4.f5057b     // Catch:{ all -> 0x0039 }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x0039 }
            if (r2 != 0) goto L_0x00f0
            com.ironsource.mediationsdk.h r2 = r4.d     // Catch:{ all -> 0x0039 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.h$a> r3 = r4.f5057b     // Catch:{ all -> 0x0039 }
            r2.a((java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.h.a>) r3)     // Catch:{ all -> 0x0039 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.h$a> r2 = r4.f5057b     // Catch:{ all -> 0x0039 }
            r2.clear()     // Catch:{ all -> 0x0039 }
        L_0x00f0:
            r4.K()     // Catch:{ all -> 0x0039 }
            goto L_0x00f9
        L_0x00f4:
            com.ironsource.p7$f r2 = com.ironsource.p7.f.LOADING     // Catch:{ all -> 0x0039 }
            r4.a((com.ironsource.p7.f) r2)     // Catch:{ all -> 0x0039 }
        L_0x00f9:
            monitor-exit(r1)     // Catch:{ all -> 0x0039 }
            com.ironsource.t0 r1 = r4.o
            boolean r1 = r1.q()
            if (r1 != 0) goto L_0x0111
            java.lang.String r1 = "auction disabled"
            java.lang.String r1 = r4.b((java.lang.String) r1)
            r0.verbose(r1)
            r4.L()
            r4.C()
        L_0x0111:
            return
        L_0x0112:
            monitor-exit(r1)     // Catch:{ all -> 0x0039 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.p7.B():void");
    }

    private void C() {
        qx E2 = E();
        if (E2.c()) {
            a((int) IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill", false);
        }
        for (s7 E3 : E2.a()) {
            E3.E();
        }
    }

    /* access modifiers changed from: private */
    public void D() {
        IronLog.INTERNAL.verbose(i());
        AsyncTask.execute(new d());
    }

    private qx<Smash> E() {
        IronLog.INTERNAL.verbose();
        return new px(this.o).d(this.a.b());
    }

    private void F() {
        this.u.a(this.o.b(), false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
        r4.I.set(false);
        r2 = r4.o.d().k() - com.ironsource.ib.a(r4.m);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0035, code lost:
        if (r2 <= 0) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0037, code lost:
        new java.util.Timer().schedule(new com.ironsource.p7.c(r4), r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0045, code lost:
        D();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void K() {
        /*
            r4 = this;
            com.ironsource.mediationsdk.logger.IronLog r0 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r1 = r4.i()
            r0.verbose(r1)
            java.lang.Object r0 = r4.x
            monitor-enter(r0)
            com.ironsource.p7$f r1 = r4.p     // Catch:{ all -> 0x0014 }
            com.ironsource.p7$f r2 = com.ironsource.p7.f.AUCTION     // Catch:{ all -> 0x0014 }
            if (r1 != r2) goto L_0x0016
            monitor-exit(r0)     // Catch:{ all -> 0x0014 }
            return
        L_0x0014:
            r1 = move-exception
            goto L_0x0049
        L_0x0016:
            r4.a((com.ironsource.p7.f) r2)     // Catch:{ all -> 0x0014 }
            monitor-exit(r0)     // Catch:{ all -> 0x0014 }
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.I
            r1 = 0
            r0.set(r1)
            com.ironsource.ib r0 = r4.m
            long r0 = com.ironsource.ib.a(r0)
            com.ironsource.t0 r2 = r4.o
            com.ironsource.o5 r2 = r2.d()
            long r2 = r2.k()
            long r2 = r2 - r0
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0045
            java.util.Timer r0 = new java.util.Timer
            r0.<init>()
            com.ironsource.p7$c r1 = new com.ironsource.p7$c
            r1.<init>()
            r0.schedule(r1, r2)
            goto L_0x0048
        L_0x0045:
            r4.D()
        L_0x0048:
            return
        L_0x0049:
            monitor-exit(r0)     // Catch:{ all -> 0x0014 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.p7.K():void");
    }

    private void L() {
        IronLog.INTERNAL.verbose(i());
        a(j(), m());
    }

    @Nullable
    private gk a(t0 t0Var) {
        if (t0Var.l()) {
            return IronSourceThreadManager.INSTANCE.getSharedManagersThread();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void c(NetworkSettings networkSettings) {
        IronLog ironLog = IronLog.INTERNAL;
        String providerInstanceName = networkSettings.getProviderInstanceName();
        String name = Thread.currentThread().getName();
        ironLog.verbose(b("Start initializing provider " + providerInstanceName + " on thread " + name));
        AdData a2 = a(networkSettings, this.o.o());
        AdapterBaseInterface b2 = com.ironsource.mediationsdk.c.b().b(networkSettings, this.o.b(), k());
        if (b2 != null) {
            try {
                b2.init(a2, ContextProvider.getInstance().getApplicationContext(), (NetworkInitializationListener) null);
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                lw lwVar = this.s.j;
                lwVar.g("initProvider - exception while calling networkAdapter.init with " + networkSettings.getProviderName() + " - " + e2);
            }
        }
        IronLog ironLog2 = IronLog.INTERNAL;
        String providerInstanceName2 = networkSettings.getProviderInstanceName();
        String name2 = Thread.currentThread().getName();
        ironLog2.verbose(b("Done initializing provider " + providerInstanceName2 + " on thread " + name2));
    }

    private boolean d(NetworkSettings networkSettings) {
        AdapterBaseInterface b2 = com.ironsource.mediationsdk.c.b().b(networkSettings, this.o.b(), k());
        if (b2 instanceof AdapterSettingsInterface) {
            return this.a.a(this.o.h().a(), networkSettings.getProviderInstanceName(), networkSettings.getProviderTypeForReflection(), a(networkSettings, b2), b2, this.o.b());
        }
        return false;
    }

    private List<m5> j() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (NetworkSettings next : this.o.j()) {
            if (!next.isBidder(this.o.b()) && d(next)) {
                ut utVar = new ut(next.getProviderInstanceName(), next.getMaxAdsPerSession(this.o.b()));
                if (!this.l.b(utVar)) {
                    copyOnWriteArrayList.add(new m5(utVar.c()));
                }
            }
        }
        return copyOnWriteArrayList;
    }

    private int p() {
        return 1;
    }

    private void r() {
        IronLog.INTERNAL.verbose(i());
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings next : this.o.j()) {
            if (c(next, com.ironsource.mediationsdk.c.b().b(next, this.o.b(), k()))) {
                arrayList.add(new b(next));
            }
        }
        IronSourceThreadManager.INSTANCE.executeTasks(this.o.k(), this.o.p(), arrayList);
    }

    private void s() {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings next : this.o.j()) {
            arrayList.add(new ut(next.getProviderInstanceName(), next.getMaxAdsPerSession(this.o.b())));
        }
        vt vtVar = new vt();
        this.l = vtVar;
        vtVar.a((List<? extends hi.b>) arrayList);
    }

    public void A() {
        if (!c()) {
            B();
        } else {
            a((Runnable) new a());
        }
    }

    public void G() {
        n.a().a(this.o.b(), this.o.f());
    }

    public boolean H() {
        return true;
    }

    public boolean I() {
        return true;
    }

    public void J() {
        for (NetworkSettings b2 : this.o.j()) {
            com.ironsource.mediationsdk.c.b().b(b2, this.o.b(), k());
        }
    }

    public abstract Smash a(NetworkSettings networkSettings, BaseAdAdapter<?, Listener> baseAdAdapter, int i2, String str, m5 m5Var);

    public String b(String str) {
        String str2 = this.o.b().name() + " state:" + this.p;
        return TextUtils.isEmpty(str) ? str2 : C0810OooO0o.OooO0oo(str2, " - ", str);
    }

    public abstract JSONObject b(NetworkSettings networkSettings);

    public void e(s7<?> s7Var) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b(s7Var.k()));
        if (!s7Var.h().equals(this.a.c())) {
            ironLog.error(b("invoked from " + s7Var.c() + " with state = " + this.p + " auctionId: " + s7Var.h() + " and the current id is " + this.a.c()));
            lw lwVar = this.s.j;
            StringBuilder sb = new StringBuilder("onAdLoadSuccess invoked with state = ");
            sb.append(this.p);
            lwVar.p(sb.toString());
            return;
        }
        if (this.o.m()) {
            List<Smash> b2 = this.a.b();
            px pxVar = new px(this.o);
            boolean a2 = pxVar.a(s7Var, b2);
            synchronized (this.x) {
                if (a2) {
                    try {
                        if (w()) {
                            i(s7Var);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (pxVar.a(b2)) {
                    i(pxVar.c(b2));
                }
            }
        }
        this.f5057b.put(s7Var.c(), h.a.ISAuctionPerformanceLoadedSuccessfully);
        if (a(f.LOADING, f.READY_TO_SHOW)) {
            long a3 = ib.a(this.n);
            if (v()) {
                this.s.f.a(a3);
            } else {
                this.s.f.a(a3, q());
            }
            if (this.o.h().e()) {
                this.r.a(0);
            }
            if (!this.o.m()) {
                i(s7Var);
            }
            h(s7Var);
        }
    }

    public void f(s7<?> s7Var) {
        IronLog.INTERNAL.verbose(b(s7Var.k()));
        this.s.i.a(n());
        this.t.a(this.i, s7Var.f());
    }

    public abstract j2 g();

    public void g(s7<?> s7Var) {
        this.t.d(s7Var.f());
    }

    public o2 h() {
        return new o2(this.o.h(), this);
    }

    public String i() {
        return b((String) null);
    }

    public UUID k() {
        return this.w;
    }

    public abstract String l();

    public String m() {
        return "fallback_" + System.currentTimeMillis();
    }

    public String n() {
        Placement placement = this.i;
        return placement == null ? "" : placement.getPlacementName();
    }

    public abstract String o();

    public boolean q() {
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u() {
        return false;
    }

    public abstract boolean v();

    public boolean w() {
        boolean z2;
        synchronized (this.x) {
            try {
                f fVar = this.p;
                if (fVar != f.LOADING) {
                    if (fVar != f.READY_TO_SHOW) {
                        z2 = false;
                    }
                }
                z2 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public boolean x() {
        boolean z2;
        synchronized (this.x) {
            z2 = this.p == f.READY_TO_SHOW;
        }
        return z2;
    }

    public boolean y() {
        boolean z2;
        synchronized (this.x) {
            z2 = this.p == f.AUCTION;
        }
        return z2;
    }

    public boolean z() {
        boolean z2;
        synchronized (this.x) {
            z2 = this.p == f.LOADING;
        }
        return z2;
    }

    public p7(t0 t0Var, xk xkVar, IronSourceSegment ironSourceSegment) {
        this(on.U(), on.O(), t0Var, xkVar, ironSourceSegment);
    }

    public LoadWhileShowSupportState a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return LoadWhileShowSupportState.NONE;
    }

    public boolean c() {
        gk gkVar = this.J;
        if (gkVar == null || gkVar == Thread.currentThread()) {
            return false;
        }
        return this.o.l();
    }

    public void h(s7<?> s7Var) {
        if (this.o.h().f()) {
            a(s7Var, s7Var.f());
        } else {
            a(true, false, s7Var);
        }
    }

    public void i(s7<?> s7Var) {
        if (this.o.q() && this.I.compareAndSet(false, true)) {
            m5 i2 = s7Var.i();
            this.c.a(i2, s7Var.l(), this.h);
            ArrayList arrayList = new ArrayList();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (Smash smash : this.a.b()) {
                arrayList.add(smash.c());
                concurrentHashMap.put(smash.c(), smash.i());
            }
            this.c.a((ArrayList<String>) arrayList, (ConcurrentHashMap<String, m5>) concurrentHashMap, s7Var.l(), this.h, i2);
        }
    }

    private boolean c(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (this.a.a(adapterBaseInterface, this.o.b(), networkSettings.getProviderInstanceName())) {
            return false;
        }
        return networkSettings.shouldEarlyInit() || networkSettings.isIronSource() || networkSettings.isBidder(this.o.b());
    }

    public BaseAdAdapter<?, Listener> a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit) {
        BaseAdAdapter<?, ?> a2 = com.ironsource.mediationsdk.c.b().a(networkSettings, ad_unit, k());
        if (a2 != null) {
            return a2;
        }
        return null;
    }

    private boolean c(z1 z1Var) {
        return new ArrayList(Arrays.asList(new z1[]{z1.LOAD_AD_SUCCESS, z1.LOAD_AD_FAILED, z1.LOAD_AD_FAILED_WITH_REASON, z1.AUCTION_SUCCESS, z1.AUCTION_FAILED, z1.AUCTION_FAILED_NO_CANDIDATES, z1.AD_FORMAT_CAPPED, z1.AD_OPENED, z1.SHOW_AD, z1.SHOW_AD_FAILED, z1.AD_CLICKED, z1.RELOAD_AD_FAILED_WITH_REASON, z1.RELOAD_AD_SUCCESS, z1.AD_LEFT_APPLICATION})).contains(z1Var);
    }

    public AdData a(NetworkSettings networkSettings, String str) {
        return AdData.createAdDataForNetworkAdapter(b(networkSettings), this.o.b(), str);
    }

    private Smash a(m5 m5Var, String str) {
        NetworkSettings a2 = this.o.a(m5Var.c());
        if (a2 != null) {
            com.ironsource.mediationsdk.c.b().b(a2, this.o.b(), k());
            BaseAdAdapter a3 = a(a2, this.o.b());
            if (a3 != null) {
                Smash a4 = a(a2, a3, this.C.a(this.o.b()), str, m5Var);
                this.f5057b.put(m5Var.c(), h.a.ISAuctionPerformanceDidntAttemptToLoad);
                return a4;
            }
            IronLog.INTERNAL.error(b("addSmashToWaterfall - could not load ad adapter for " + a2.getProviderInstanceName()));
        } else {
            String str2 = "could not find matching provider settings for auction response item - item = " + m5Var.c() + " state = " + this.p;
            IronLog.INTERNAL.error(b(str2));
            this.s.j.i(str2);
        }
        return null;
    }

    private boolean c(boolean z2) {
        Boolean bool = this.z;
        if (bool == null) {
            return false;
        }
        return (z2 && !bool.booleanValue() && u()) || (!z2 && this.z.booleanValue());
    }

    public String a(m5 m5Var, int i2) {
        return OooOOO0.DxDJysLV5r(i2, m5Var.c());
    }

    /* access modifiers changed from: private */
    public Map<String, Object> b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, networkSettings.getProviderDefaultInstance());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, adapterBaseInterface.getAdapterVersion());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, adapterBaseInterface.getNetworkSDKVersion());
            hashMap.put("spId", networkSettings.getSubProviderId());
            hashMap.put("instanceType", Integer.valueOf(networkSettings.getInstanceType(this.o.b())));
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(p()));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            logger.logException(ironSourceTag, "getProviderEventData " + networkSettings.getProviderDefaultInstance(), e2);
        }
        return hashMap;
    }

    public void b() {
        IronLog.INTERNAL.verbose(i());
        A();
    }

    public void b(m5 m5Var, String str) {
        if (m5Var != null) {
            ImpressionData a2 = m5Var.a(str);
            if (a2 != null) {
                Iterator it2 = new HashSet(this.B.a()).iterator();
                while (it2.hasNext()) {
                    ImpressionDataListener impressionDataListener = (ImpressionDataListener) it2.next();
                    IronLog ironLog = IronLog.CALLBACK;
                    ironLog.info(b("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + a2));
                    impressionDataListener.onImpressionSuccess(a2);
                }
                return;
            }
            return;
        }
        IronLog.INTERNAL.error(b("reportImpressionDataToPublisher - no auctionResponseItem or listener"));
        c2 c2Var = this.s;
        if (c2Var != null) {
            c2Var.j.g("reportImpressionDataToPublisher - no auctionResponseItem or listener");
        }
    }

    private String a(List<m5> list, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b("waterfall.size() = " + list.size()));
        this.f5057b.clear();
        StringBuilder sb = new StringBuilder();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            m5 m5Var = list.get(i2);
            s7 a2 = a(m5Var, str);
            if (a2 != null) {
                copyOnWriteArrayList.add(a2);
                sb.append(a(m5Var, a2.l()));
            }
            if (i2 != list.size() - 1) {
                sb.append(",");
            }
        }
        this.a.a(this.o.h().a(), copyOnWriteArrayList, str);
        IronLog.INTERNAL.verbose(b("updateWaterfall() - next waterfall is " + sb));
        return sb.toString();
    }

    public void b(s7<?> s7Var) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b(s7Var.k()));
        this.s.i.g(n());
        this.a.a(s7Var);
        this.a.b(s7Var);
        this.l.a((hi.b) s7Var);
        if (this.l.b(s7Var)) {
            ironLog.verbose(b(s7Var.c() + " was session capped"));
            s7Var.N();
            IronSourceUtils.sendAutomationLog(s7Var.c() + " was session capped");
        }
        this.F.a(ContextProvider.getInstance().getApplicationContext(), n(), this.o.b());
        if (this.E.b(ContextProvider.getInstance().getApplicationContext(), this.i, this.o.b())) {
            ironLog.verbose(b("placement " + n() + " is capped"));
            this.s.i.b(n(), (String) null);
        }
        this.D.b(this.o.b());
        if (this.o.q()) {
            m5 i2 = s7Var.i();
            this.c.a(i2, s7Var.l(), this.h, n());
            this.f5057b.put(s7Var.c(), h.a.ISAuctionPerformanceShowedSuccessfully);
            if (H()) {
                b(i2, n());
            }
        }
        g(s7Var);
        if (this.o.h().e()) {
            b(false);
        }
        this.q.h();
    }

    /* access modifiers changed from: private */
    public void b(Map<String, Object> map, List<String> list, StringBuilder sb, List<y7> list2) {
        StringBuilder sb2;
        String str;
        for (NetworkSettings next : this.o.j()) {
            jv jvVar = this.H;
            if (jvVar == null || jvVar.a(next, this.o.b())) {
                if (!this.l.b(new ut(next.getProviderInstanceName(), next.getMaxAdsPerSession(this.o.b()))) && d(next)) {
                    AdData a2 = a(next, (String) null);
                    if (next.isBidder(this.o.b())) {
                        AdapterBaseInterface b2 = com.ironsource.mediationsdk.c.b().b(next, this.o.b(), k());
                        if (b2 instanceof a8) {
                            list2.add(new y7(next.getInstanceType(this.o.b()), next.getProviderInstanceName(), a2, (a8) b2, this, next));
                        } else {
                            if (b2 == null) {
                                sb2 = new StringBuilder("prepareAuctionCandidates - could not load network adapter ");
                                str = next.getProviderName();
                            } else {
                                sb2 = new StringBuilder("network adapter ");
                                sb2.append(next.getProviderName());
                                str = " does not implementing BiddingDataInterface";
                            }
                            sb2.append(str);
                            this.s.j.g(sb2.toString());
                        }
                    } else {
                        list.add(next.getProviderInstanceName());
                        sb.append(next.getInstanceType(this.o.b()));
                        sb.append(next.getProviderInstanceName());
                        sb.append(",");
                    }
                }
            }
        }
    }

    public Map<String, Object> a(z1 z1Var) {
        HashMap OooO0oo = C3038OoooO.OooO0oo(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        OooO0oo.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        JSONObject jSONObject = this.g;
        if (jSONObject != null && jSONObject.length() > 0) {
            OooO0oo.put("genericParams", this.g);
        }
        OooO0oo.put("sessionDepth", Integer.valueOf(this.C.a(this.o.b())));
        if (c(z1Var)) {
            OooO0oo.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.e));
            if (!TextUtils.isEmpty(this.f)) {
                OooO0oo.put(IronSourceConstants.AUCTION_FALLBACK, this.f);
            }
        }
        if (b(z1Var) && !TextUtils.isEmpty(this.a.c())) {
            OooO0oo.put("auctionId", this.a.c());
        }
        return OooO0oo;
    }

    private void b(JSONObject jSONObject) {
        int i2;
        if (jSONObject == null) {
            this.o.b(false);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose(b("loading configuration from auction response is null, using the following: " + this.o.r()));
            return;
        }
        try {
            if (jSONObject.has(com.ironsource.mediationsdk.d.x) && (i2 = jSONObject.getInt(com.ironsource.mediationsdk.d.x)) > 0) {
                this.o.a(i2);
            }
            if (jSONObject.has(com.ironsource.mediationsdk.d.y)) {
                this.o.a(jSONObject.getBoolean(com.ironsource.mediationsdk.d.y));
            }
            this.o.b(jSONObject.optBoolean(com.ironsource.mediationsdk.d.z, false));
            IronLog.INTERNAL.verbose(b(this.o.r()));
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.error("failed to update loading configuration for" + this.o.b() + " Error: " + e2.getMessage());
            ironLog2.verbose(b(this.o.r()));
        } catch (Throwable th) {
            IronLog.INTERNAL.verbose(b(this.o.r()));
            throw th;
        }
    }

    public void b(boolean z2) {
        a(false, z2, (s7<?>) null);
    }

    private boolean b(z1 z1Var) {
        return !new ArrayList(Arrays.asList(new z1[]{z1.INIT_STARTED, z1.LOAD_AD, z1.AUCTION_REQUEST, z1.AUCTION_REQUEST_WATERFALL, z1.AUCTION_FAILED_NO_CANDIDATES, z1.COLLECT_TOKEN, z1.COLLECT_TOKENS_COMPLETED, z1.COLLECT_TOKENS_FAILED, z1.INSTANCE_COLLECT_TOKEN, z1.INSTANCE_COLLECT_TOKEN_SUCCESS, z1.INSTANCE_COLLECT_TOKEN_FAILED, z1.INSTANCE_COLLECT_TOKEN_TIMED_OUT})).contains(z1Var);
    }

    public void a() {
        if (this.o.h().e()) {
            a(f.READY_TO_LOAD);
            b(true);
            A();
        }
    }

    public void a(int i2) {
        lw lwVar = this.s.j;
        lwVar.v("waterfalls hold too many with size = " + i2);
    }

    public void a(int i2, String str, int i3, String str2, long j2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        if (y()) {
            String str3 = "Auction failed (error " + i2 + " - " + str + ")";
            ironLog.verbose(b(str3));
            IronSourceUtils.sendAutomationLog(l() + ": " + str3);
            this.e = i3;
            this.f = str2;
            this.g = new JSONObject();
            if (this.o.d().n()) {
                ironLog.verbose(b("Moving to fallback waterfall"));
                L();
            }
            this.s.h.a(j2, i2, str);
            a(f.LOADING);
            C();
            return;
        }
        String str4 = "unexpected auction fail - error = " + i2 + ", " + str + " state = " + this.p;
        ironLog.error(b(str4));
        this.s.j.j(str4);
    }

    public void a(int i2, String str, boolean z2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        a(f.READY_TO_LOAD);
        ironLog.verbose(b("errorCode = " + i2 + ", errorReason = " + str));
        if (this.o.h().f()) {
            if (!z2) {
                this.s.f.a(ib.a(this.n), i2, str, q());
            }
            a(new IronSourceError(i2, str));
        } else {
            if (!z2) {
                this.s.j.b(i2, str);
            }
            b(false);
        }
        this.q.e();
    }

    public void a(Context context, i iVar, r4 r4Var) {
        com.ironsource.mediationsdk.e eVar = this.c;
        if (eVar != null) {
            eVar.a(context, iVar, r4Var);
        } else {
            IronLog.INTERNAL.error(b("mAuctionHandler is null"));
        }
    }

    public void a(Context context, boolean z2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b("track = " + z2));
        try {
            this.j = z2;
            if (z2) {
                if (this.k == null) {
                    this.k = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.k, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.k != null) {
                context.getApplicationContext().unregisterReceiver(this.k);
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.error("Got an error from receiver with message: " + e2.getMessage());
        }
    }

    public void a(j2 j2Var) {
        this.t = j2Var;
    }

    public void a(jv jvVar) {
        this.H = jvVar;
        this.G = jvVar != null;
        this.z = null;
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.v = ironSourceSegment;
    }

    public void a(IronSourceError ironSourceError) {
        n.a().b(this.o.b(), ironSourceError);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0072, code lost:
        if (r7 != null) goto L_0x0075;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0074, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007b, code lost:
        if (r6.o.m() == false) goto L_0x00a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x007d, code lost:
        r8 = r6.x;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007f, code lost:
        monitor-enter(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0084, code lost:
        if (r7.b() == false) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008a, code lost:
        if (w() == false) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x008c, code lost:
        r0 = new com.ironsource.px(r6.o).c(r6.a.b());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x009d, code lost:
        if (r0 == null) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x009f, code lost:
        i(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a3, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a5, code lost:
        monitor-exit(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a8, code lost:
        throw r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a9, code lost:
        r7 = r7.a().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b5, code lost:
        if (r7.hasNext() == false) goto L_0x00c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00b7, code lost:
        ((com.ironsource.s7) r7.next()).E();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c1, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.ironsource.mediationsdk.logger.IronSourceError r7, com.ironsource.s7<?> r8) {
        /*
            r6 = this;
            java.lang.String r0 = "onAdLoadFailed was invoked with state ="
            java.lang.String r1 = "onAdLoadFailed was invoked from "
            java.lang.Object r2 = r6.x
            monitor-enter(r2)
            com.ironsource.mediationsdk.logger.IronLog r3 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch:{ all -> 0x005a }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x005a }
            r4.<init>()     // Catch:{ all -> 0x005a }
            java.lang.String r5 = r8.k()     // Catch:{ all -> 0x005a }
            r4.append(r5)     // Catch:{ all -> 0x005a }
            java.lang.String r5 = " - error = "
            r4.append(r5)     // Catch:{ all -> 0x005a }
            r4.append(r7)     // Catch:{ all -> 0x005a }
            java.lang.String r7 = r4.toString()     // Catch:{ all -> 0x005a }
            java.lang.String r7 = r6.b((java.lang.String) r7)     // Catch:{ all -> 0x005a }
            r3.verbose(r7)     // Catch:{ all -> 0x005a }
            java.lang.String r7 = r8.h()     // Catch:{ all -> 0x005a }
            com.ironsource.kx<Smash> r4 = r6.a     // Catch:{ all -> 0x005a }
            java.lang.String r4 = r4.c()     // Catch:{ all -> 0x005a }
            boolean r7 = r7.equals(r4)     // Catch:{ all -> 0x005a }
            if (r7 == 0) goto L_0x00c2
            com.ironsource.p7$f r7 = r6.p     // Catch:{ all -> 0x005a }
            com.ironsource.p7$f r4 = com.ironsource.p7.f.AUCTION     // Catch:{ all -> 0x005a }
            if (r7 != r4) goto L_0x0040
            goto L_0x00c2
        L_0x0040:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.h$a> r7 = r6.f5057b     // Catch:{ all -> 0x005a }
            java.lang.String r8 = r8.c()     // Catch:{ all -> 0x005a }
            com.ironsource.mediationsdk.h$a r0 = com.ironsource.mediationsdk.h.a.ISAuctionPerformanceFailedToLoad     // Catch:{ all -> 0x005a }
            r7.put(r8, r0)     // Catch:{ all -> 0x005a }
            boolean r7 = r6.z()     // Catch:{ all -> 0x005a }
            if (r7 != 0) goto L_0x005d
            boolean r7 = r6.x()     // Catch:{ all -> 0x005a }
            if (r7 == 0) goto L_0x0058
            goto L_0x005d
        L_0x0058:
            r7 = 0
            goto L_0x0071
        L_0x005a:
            r7 = move-exception
            goto L_0x0114
        L_0x005d:
            com.ironsource.qx r7 = r6.E()     // Catch:{ all -> 0x005a }
            boolean r8 = r7.c()     // Catch:{ all -> 0x005a }
            if (r8 == 0) goto L_0x0071
            java.lang.String r7 = "Mediation No fill"
            r8 = 0
            r0 = 509(0x1fd, float:7.13E-43)
            r6.a((int) r0, (java.lang.String) r7, (boolean) r8)     // Catch:{ all -> 0x005a }
            monitor-exit(r2)     // Catch:{ all -> 0x005a }
            return
        L_0x0071:
            monitor-exit(r2)     // Catch:{ all -> 0x005a }
            if (r7 != 0) goto L_0x0075
            return
        L_0x0075:
            com.ironsource.t0 r8 = r6.o
            boolean r8 = r8.m()
            if (r8 == 0) goto L_0x00a9
            java.lang.Object r8 = r6.x
            monitor-enter(r8)
            boolean r0 = r7.b()     // Catch:{ all -> 0x00a3 }
            if (r0 == 0) goto L_0x00a5
            boolean r0 = r6.w()     // Catch:{ all -> 0x00a3 }
            if (r0 == 0) goto L_0x00a5
            com.ironsource.px r0 = new com.ironsource.px     // Catch:{ all -> 0x00a3 }
            com.ironsource.t0 r1 = r6.o     // Catch:{ all -> 0x00a3 }
            r0.<init>(r1)     // Catch:{ all -> 0x00a3 }
            com.ironsource.kx<Smash> r1 = r6.a     // Catch:{ all -> 0x00a3 }
            java.util.List r1 = r1.b()     // Catch:{ all -> 0x00a3 }
            com.ironsource.s7 r0 = r0.c(r1)     // Catch:{ all -> 0x00a3 }
            if (r0 == 0) goto L_0x00a5
            r6.i(r0)     // Catch:{ all -> 0x00a3 }
            goto L_0x00a5
        L_0x00a3:
            r7 = move-exception
            goto L_0x00a7
        L_0x00a5:
            monitor-exit(r8)     // Catch:{ all -> 0x00a3 }
            goto L_0x00a9
        L_0x00a7:
            monitor-exit(r8)     // Catch:{ all -> 0x00a3 }
            throw r7
        L_0x00a9:
            java.util.List r7 = r7.a()
            java.util.Iterator r7 = r7.iterator()
        L_0x00b1:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x00c1
            java.lang.Object r8 = r7.next()
            com.ironsource.s7 r8 = (com.ironsource.s7) r8
            r8.E()
            goto L_0x00b1
        L_0x00c1:
            return
        L_0x00c2:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x005a }
            r7.<init>(r1)     // Catch:{ all -> 0x005a }
            java.lang.String r1 = r8.c()     // Catch:{ all -> 0x005a }
            r7.append(r1)     // Catch:{ all -> 0x005a }
            java.lang.String r1 = " with state ="
            r7.append(r1)     // Catch:{ all -> 0x005a }
            com.ironsource.p7$f r1 = r6.p     // Catch:{ all -> 0x005a }
            r7.append(r1)     // Catch:{ all -> 0x005a }
            java.lang.String r1 = " auctionId: "
            r7.append(r1)     // Catch:{ all -> 0x005a }
            java.lang.String r8 = r8.h()     // Catch:{ all -> 0x005a }
            r7.append(r8)     // Catch:{ all -> 0x005a }
            java.lang.String r8 = " and the current id is "
            r7.append(r8)     // Catch:{ all -> 0x005a }
            com.ironsource.kx<Smash> r8 = r6.a     // Catch:{ all -> 0x005a }
            java.lang.String r8 = r8.c()     // Catch:{ all -> 0x005a }
            r7.append(r8)     // Catch:{ all -> 0x005a }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x005a }
            java.lang.String r7 = r6.b((java.lang.String) r7)     // Catch:{ all -> 0x005a }
            r3.error(r7)     // Catch:{ all -> 0x005a }
            com.ironsource.c2 r7 = r6.s     // Catch:{ all -> 0x005a }
            com.ironsource.lw r7 = r7.j     // Catch:{ all -> 0x005a }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x005a }
            r8.<init>(r0)     // Catch:{ all -> 0x005a }
            com.ironsource.p7$f r0 = r6.p     // Catch:{ all -> 0x005a }
            r8.append(r0)     // Catch:{ all -> 0x005a }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x005a }
            r7.o(r8)     // Catch:{ all -> 0x005a }
            monitor-exit(r2)     // Catch:{ all -> 0x005a }
            return
        L_0x0114:
            monitor-exit(r2)     // Catch:{ all -> 0x005a }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.p7.a(com.ironsource.mediationsdk.logger.IronSourceError, com.ironsource.s7):void");
    }

    public void a(NetworkSettings networkSettings) {
        AdapterBaseInterface b2 = com.ironsource.mediationsdk.c.b().b(networkSettings, this.o.b(), k());
        if (b2 != null) {
            this.s.g.a(b(networkSettings, b2));
        }
    }

    public void a(f fVar) {
        synchronized (this.x) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("set current state to = " + fVar);
            this.p = fVar;
        }
    }

    public void a(s7<?> s7Var, AdInfo adInfo) {
        this.t.c(adInfo);
    }

    public void a(Runnable runnable) {
        gk gkVar = this.J;
        if (gkVar != null) {
            gkVar.a(runnable);
        }
    }

    public void a(String str) {
        this.s.j.g(str);
    }

    public void a(List<m5> list, String str, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i2, long j2, int i3, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        if (y()) {
            this.f = "";
            this.e = i2;
            this.h = m5Var;
            this.g = jSONObject;
            if (!TextUtils.isEmpty(str2)) {
                this.s.j.a(i3, str2);
            }
            a(jSONObject2);
            if (this.u.a(this.o.b())) {
                this.s.h.a(str);
                a((int) IronSourceError.ERROR_AD_FORMAT_CAPPED, "Ad unit is capped", true);
                return;
            }
            String a2 = a(list, str);
            q4 q4Var = this.s.h;
            q4Var.a(j2, this.o.r() + ";wtf=" + list.size());
            this.s.h.c(a2);
            a(f.LOADING);
            C();
            return;
        }
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("unexpected auction success for auctionId - ", str, " state = ");
        OooOOO0.append(this.p);
        ironLog.error(b(OooOOO0.toString()));
        lw lwVar = this.s.j;
        lwVar.k("unexpected auction success, state = " + this.p);
    }

    /* access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b("auction waterfallString = " + str));
        boolean z2 = false;
        if (map.size() == 0 && list.size() == 0) {
            ironLog.verbose(b("auction failed - no candidates"));
            this.s.h.a(1005, "No candidates available for auctioning");
            a(y1.e(this.o.b()), "no available ad to load", false);
            return;
        }
        this.s.h.b(str);
        if (this.c != null) {
            int a2 = this.C.a(this.o.b());
            i iVar = new i(this.o.b());
            iVar.b(IronSourceUtils.isEncryptedResponse());
            iVar.a(map);
            iVar.a(list);
            iVar.a(this.d);
            iVar.a(a2);
            iVar.a(this.v);
            iVar.d(this.G);
            jv jvVar = this.H;
            if (jvVar != null && jvVar.b()) {
                z2 = true;
            }
            iVar.e(z2);
            a(ContextProvider.getInstance().getApplicationContext(), iVar, (r4) this);
            return;
        }
        ironLog.error(b("mAuctionHandler is null"));
    }

    /* access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb, List<y7> list2) {
        if (list2.isEmpty()) {
            a(map, list, sb.toString());
            return;
        }
        b8 b8Var = new b8();
        e eVar = new e(map, sb, list);
        this.s.g.a();
        b8Var.a(list2, (b8.b) eVar, this.o.e(), TimeUnit.MILLISECONDS);
    }

    private void a(JSONObject jSONObject) {
        boolean z2 = false;
        if (jSONObject != null) {
            z2 = jSONObject.optBoolean(com.ironsource.mediationsdk.d.f, false);
        }
        this.u.a(this.o.b(), z2);
        b(jSONObject);
    }

    public void a(boolean z2) {
        if (this.j && !this.o.h().f()) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("network availability changed to - " + z2);
            if (c(z2)) {
                a(z2, false, (s7<?>) null);
            }
        }
    }

    public void a(boolean z2, boolean z3, s7<?> s7Var) {
        synchronized (this.x) {
            try {
                Boolean bool = this.z;
                if (bool != null) {
                    if (bool.booleanValue() != z2) {
                    }
                }
                this.z = Boolean.valueOf(z2);
                long j2 = 0;
                if (this.y != 0) {
                    j2 = new Date().getTime() - this.y;
                }
                this.y = new Date().getTime();
                this.s.f.a(z2, j2, z3);
                AdInfo f2 = s7Var != null ? s7Var.f() : this.A;
                this.A = f2;
                j2 j2Var = this.t;
                if (!z2) {
                    f2 = null;
                }
                j2Var.a(z2, f2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean a(f fVar, f fVar2) {
        boolean z2;
        synchronized (this.x) {
            try {
                if (this.p == fVar) {
                    IronLog ironLog = IronLog.INTERNAL;
                    ironLog.verbose("expected state = " + fVar + ", state to set = " + fVar2);
                    this.p = fVar2;
                    z2 = true;
                } else {
                    IronLog ironLog2 = IronLog.INTERNAL;
                    ironLog2.verbose("wrong state, current state = " + this.p + ", expected state = " + fVar);
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }
}
