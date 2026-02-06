package com.ironsource;

import android.text.TextUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.c2;
import com.ironsource.environment.ContextProvider;
import com.ironsource.hi;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.p2;
import com.ironsource.uu;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public abstract class s7<Listener extends p2> implements NetworkInitializationListener, uu.a, b2, AdapterAdListener, hi.b {
    protected k1 a;

    /* renamed from: b  reason: collision with root package name */
    protected Listener f5119b;
    protected BaseAdAdapter<?, AdapterAdListener> c;
    protected c2 d;
    protected h e;
    private AtomicBoolean f = new AtomicBoolean(false);
    protected Placement g;
    protected a3 h;
    protected JSONObject i;
    protected String j;
    protected AdData k;
    protected Long l;
    protected ib m;
    private uu n;
    private final m5 o;
    private final vq p;
    protected final Object q;

    public class a extends ks {
        public a() {
        }

        public void a() {
            s7.this.L();
        }
    }

    public class b extends ks {
        public b() {
        }

        public void a() {
            s7.this.K();
        }
    }

    public class c extends ks {
        final /* synthetic */ int a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5120b;

        public c(int i, String str) {
            this.a = i;
            this.f5120b = str;
        }

        public void a() {
            s7.this.a(this.a, this.f5120b);
        }
    }

    public class d extends ks {
        public d() {
        }

        public void a() {
            s7.this.I();
        }
    }

    public class e extends ks {
        final /* synthetic */ AdapterErrorType a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5121b;
        final /* synthetic */ String c;

        public e(AdapterErrorType adapterErrorType, int i, String str) {
            this.a = adapterErrorType;
            this.f5121b = i;
            this.c = str;
        }

        public void a() {
            s7.this.a(this.a, this.f5121b, this.c);
        }
    }

    public class f extends ks {
        public f() {
        }

        public void a() {
            s7.this.J();
        }
    }

    public class g extends ks {
        public g() {
        }

        public void a() {
            s7.this.H();
        }
    }

    public enum h {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        SHOWING,
        FAILED
    }

    public s7(vq vqVar, k1 k1Var, BaseAdAdapter<?, ?> baseAdAdapter, a3 a3Var, m5 m5Var, Listener listener) {
        this.a = k1Var;
        this.f5119b = listener;
        this.d = new c2(k1Var.a(), c2.b.PROVIDER, this);
        this.h = a3Var;
        this.i = a3Var.c();
        this.c = baseAdAdapter;
        this.o = m5Var;
        this.p = vqVar;
        this.n = new uu(TimeUnit.SECONDS.toMillis((long) s()));
        this.q = new Object();
        a(h.NONE);
    }

    private boolean D() {
        return this.e == h.INIT_IN_PROGRESS;
    }

    private void F() {
        IronLog.INTERNAL.verbose(d());
        a(h.LOADING);
        a(false);
        try {
            this.n.a(this);
            G();
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("unexpected error while calling adapter.loadAd() - ", th);
            OyIbF7L6XB.append(th.getMessage());
            OyIbF7L6XB.append(" - state = ");
            OyIbF7L6XB.append(this.e);
            String sb = OyIbF7L6XB.toString();
            IronLog.INTERNAL.error(a(sb));
            c2 c2Var = this.d;
            if (c2Var != null) {
                c2Var.j.g(sb);
            }
            onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, sb);
        }
    }

    /* access modifiers changed from: private */
    public void H() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.i.a(j());
        }
        this.f5119b.f(this);
    }

    /* access modifiers changed from: private */
    public void I() {
        boolean z;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        uu uuVar = this.n;
        if (uuVar != null) {
            uuVar.e();
        }
        synchronized (this.q) {
            try {
                h hVar = this.e;
                z = false;
                if (hVar == h.LOADING) {
                    long a2 = ib.a(this.m);
                    ironLog.verbose(a("Load duration = " + a2));
                    if (this.d != null) {
                        if (v()) {
                            this.d.f.a(a2);
                        } else {
                            this.d.f.a(a2, false);
                        }
                    }
                    a(h.LOADED);
                    z = O();
                } else if (hVar != h.FAILED) {
                    String k2 = k();
                    h hVar2 = this.e;
                    ironLog.error(a("unexpected load success for " + k2 + ", state - " + hVar2));
                    h hVar3 = this.e;
                    StringBuilder sb = new StringBuilder("unexpected load success, state - ");
                    sb.append(hVar3);
                    String sb2 = sb.toString();
                    if (this.d != null) {
                        if (v()) {
                            this.d.j.s(sb2);
                        } else {
                            this.d.j.p(sb2);
                        }
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (z) {
            this.f5119b.e(this);
        }
    }

    /* access modifiers changed from: private */
    public void J() {
        IronLog.INTERNAL.verbose(d());
        a(h.SHOWING);
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.i.g(j());
        }
        this.f5119b.b(this);
    }

    /* access modifiers changed from: private */
    public void K() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        if (D()) {
            uu uuVar = this.n;
            if (uuVar != null) {
                uuVar.e();
            }
            a(h.READY_TO_LOAD);
            F();
        } else if (this.e != h.FAILED) {
            String k2 = k();
            h hVar = this.e;
            ironLog.error(a("unexpected init success for " + k2 + ", state - " + hVar));
            if (this.d != null) {
                h hVar2 = this.e;
                this.d.j.n("unexpected init success, state - " + hVar2);
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x005f, code lost:
        r13.f5119b.a(com.ironsource.mediationsdk.utils.ErrorBuilder.buildLoadFailedError("time out"), r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0068, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00aa, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void L() {
        /*
            r13 = this;
            java.lang.String r0 = ", error - 1025"
            java.lang.String r1 = "unexpected timeout, state - "
            java.lang.String r2 = ", error - 1025"
            java.lang.String r3 = "unexpected timeout for "
            com.ironsource.ib r4 = r13.m
            long r6 = com.ironsource.ib.a(r4)
            com.ironsource.mediationsdk.logger.IronLog r4 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r5 = "Load duration = "
            java.lang.String r8 = ", state = "
            java.lang.StringBuilder r5 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r5, r8, r6)
            com.ironsource.s7$h r8 = r13.e
            r5.append(r8)
            java.lang.String r8 = ", isBidder = "
            r5.append(r8)
            boolean r8 = r13.w()
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r13.a((java.lang.String) r5)
            r4.verbose(r5)
            java.lang.String r11 = "time out"
            java.lang.Object r12 = r13.q
            monitor-enter(r12)
            boolean r5 = r13.z()     // Catch:{ all -> 0x005c }
            if (r5 == 0) goto L_0x0069
            com.ironsource.s7$h r0 = com.ironsource.s7.h.FAILED     // Catch:{ all -> 0x005c }
            r13.a((com.ironsource.s7.h) r0)     // Catch:{ all -> 0x005c }
            com.ironsource.c2 r0 = r13.d     // Catch:{ all -> 0x005c }
            if (r0 == 0) goto L_0x005e
            com.ironsource.bn r0 = r0.f     // Catch:{ all -> 0x005c }
            r1 = 1025(0x401, float:1.436E-42)
            r2 = 0
            r0.a((long) r6, (int) r1, (boolean) r2)     // Catch:{ all -> 0x005c }
            com.ironsource.c2 r0 = r13.d     // Catch:{ all -> 0x005c }
            com.ironsource.bn r5 = r0.f     // Catch:{ all -> 0x005c }
            r8 = 1025(0x401, float:1.436E-42)
            r10 = 0
            r9 = r11
            r5.a(r6, r8, r9, r10)     // Catch:{ all -> 0x005c }
            goto L_0x005e
        L_0x005c:
            r0 = move-exception
            goto L_0x00ab
        L_0x005e:
            monitor-exit(r12)     // Catch:{ all -> 0x005c }
            Listener r0 = r13.f5119b
            com.ironsource.mediationsdk.logger.IronSourceError r1 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildLoadFailedError(r11)
            r0.a(r1, r13)
            return
        L_0x0069:
            java.lang.String r5 = r13.k()     // Catch:{ all -> 0x005c }
            com.ironsource.s7$h r6 = r13.e     // Catch:{ all -> 0x005c }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x005c }
            r7.<init>(r3)     // Catch:{ all -> 0x005c }
            r7.append(r5)     // Catch:{ all -> 0x005c }
            java.lang.String r3 = ", state - "
            r7.append(r3)     // Catch:{ all -> 0x005c }
            r7.append(r6)     // Catch:{ all -> 0x005c }
            r7.append(r2)     // Catch:{ all -> 0x005c }
            java.lang.String r2 = r7.toString()     // Catch:{ all -> 0x005c }
            java.lang.String r2 = r13.a((java.lang.String) r2)     // Catch:{ all -> 0x005c }
            r4.error(r2)     // Catch:{ all -> 0x005c }
            com.ironsource.c2 r2 = r13.d     // Catch:{ all -> 0x005c }
            if (r2 == 0) goto L_0x00a9
            com.ironsource.s7$h r2 = r13.e     // Catch:{ all -> 0x005c }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x005c }
            r3.<init>(r1)     // Catch:{ all -> 0x005c }
            r3.append(r2)     // Catch:{ all -> 0x005c }
            r3.append(r0)     // Catch:{ all -> 0x005c }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x005c }
            com.ironsource.c2 r1 = r13.d     // Catch:{ all -> 0x005c }
            com.ironsource.lw r1 = r1.j     // Catch:{ all -> 0x005c }
            r1.u(r0)     // Catch:{ all -> 0x005c }
        L_0x00a9:
            monitor-exit(r12)     // Catch:{ all -> 0x005c }
            return
        L_0x00ab:
            monitor-exit(r12)     // Catch:{ all -> 0x005c }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.s7.L():void");
    }

    private int o() {
        return 1;
    }

    private int s() {
        m5 m5Var = this.o;
        if (m5Var == null) {
            return this.a.f();
        }
        Integer f2 = m5Var.f();
        int f3 = (f2 == null || f2.intValue() <= 0) ? this.a.f() : f2.intValue();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load timeout for " + this.o.c() + " - " + f3 + " seconds"));
        return f3;
    }

    public AtomicBoolean A() {
        return this.f;
    }

    public boolean B() {
        return y();
    }

    public boolean C() {
        return this.e == h.SHOWING;
    }

    public void E() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        m5 i2 = i();
        String k2 = i2.k();
        Map<String, Object> a2 = tk.a(i2.a());
        a2.put("adUnit", this.a.a());
        b(k2);
        try {
            boolean z = false;
            if (v()) {
                this.d.f.a();
            } else {
                this.d.f.a(false);
            }
            this.l = null;
            this.m = new ib();
            this.k = a(k2, a2);
            synchronized (this.q) {
                if (this.e != h.NONE) {
                    z = true;
                } else {
                    a(h.INIT_IN_PROGRESS);
                }
            }
            if (z) {
                String str = "loadAd - incorrect state while loading, state = " + this.e;
                ironLog.error(a(str));
                this.d.j.g(str);
                onInitFailed(y1.c(this.a.a()), str);
                return;
            }
            this.n.a(this);
            AdapterBaseInterface networkAdapter = this.c.getNetworkAdapter();
            if (networkAdapter != null) {
                networkAdapter.init(this.k, ContextProvider.getInstance().getApplicationContext(), this);
                return;
            }
            String str2 = "loadAd - network adapter not available " + k();
            ironLog.error(a(str2));
            onInitFailed(y1.c(this.a.a()), str2);
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("loadAd - exception = ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            String sb = OyIbF7L6XB.toString();
            IronLog.INTERNAL.error(a(sb));
            c2 c2Var = this.d;
            if (c2Var != null) {
                c2Var.j.g(sb);
            }
            onInitFailed(y1.c(this.a.a()), sb);
        }
    }

    public void G() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
        if (baseAdAdapter instanceof AdapterAdFullScreenInterface) {
            ((AdapterAdFullScreenInterface) baseAdAdapter).loadAd(this.k, ContextProvider.getInstance().getCurrentActiveActivity(), this);
        } else {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
        }
    }

    public void M() {
        synchronized (this) {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
            if (baseAdAdapter != null) {
                try {
                    baseAdAdapter.releaseMemory();
                    this.c = null;
                } catch (Exception e2) {
                    q9.d().a((Throwable) e2);
                    String str = "Exception while calling adapter.releaseMemory() from " + this.h.f() + " - " + e2.getMessage() + " - state = " + this.e;
                    IronLog.INTERNAL.error(a(str));
                    c2 c2Var = this.d;
                    if (c2Var != null) {
                        c2Var.j.g(str);
                    }
                }
            }
            c2 c2Var2 = this.d;
            if (c2Var2 != null) {
                c2Var2.f();
                this.d = null;
            }
            uu uuVar = this.n;
            if (uuVar != null) {
                uuVar.d();
                this.n = null;
            }
        }
    }

    public void N() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.i.a();
        }
    }

    public boolean O() {
        return true;
    }

    public AdData a(String str, Map<String, Object> map) {
        return new AdData(str, q(), a(map));
    }

    public int b() {
        return this.h.e();
    }

    public String c() {
        return this.h.f();
    }

    public String d() {
        return a((String) null);
    }

    public Long e() {
        return this.l;
    }

    public AdInfo f() {
        return new AdInfo(this.o.a(j()), this.o.d());
    }

    public IronSource.AD_UNIT g() {
        return this.a.a();
    }

    public String h() {
        return this.a.c();
    }

    public m5 i() {
        return this.o;
    }

    public String j() {
        Placement placement = this.g;
        return placement == null ? "" : placement.getPlacementName();
    }

    public String k() {
        return OooOOO0.OyIbF7L6XB(c(), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, hashCode());
    }

    public int l() {
        return this.h.d();
    }

    public String m() {
        return this.h.h().isMultipleInstances() ? this.h.h().getProviderTypeForReflection() : this.h.f();
    }

    public String n() {
        return this.h.g();
    }

    public void onAdClicked() {
        if (!this.p.c()) {
            H();
        } else {
            this.p.a(new g());
        }
    }

    public void onAdLoadFailed(@NotNull AdapterErrorType adapterErrorType, int i2, String str) {
        if (!this.p.c()) {
            a(adapterErrorType, i2, str);
        } else {
            this.p.a(new e(adapterErrorType, i2, str));
        }
    }

    public void onAdLoadSuccess() {
        if (!this.p.c()) {
            I();
        } else {
            this.p.a(new d());
        }
    }

    public void onAdOpened() {
        if (!this.p.c()) {
            J();
        } else {
            this.p.a(new f());
        }
    }

    public void onInitFailed(int i2, String str) {
        if (!this.p.c()) {
            a(i2, str);
        } else {
            this.p.a(new c(i2, str));
        }
    }

    public void onInitSuccess() {
        if (!this.p.c()) {
            K();
        } else {
            this.p.a(new b());
        }
    }

    public NetworkSettings p() {
        return this.a.g();
    }

    public Map<String, Object> q() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(tk.a(this.i));
        return hashMap;
    }

    public Integer r() {
        k1 k1Var = this.a;
        if (k1Var != null) {
            return Integer.valueOf(k1Var.h());
        }
        return null;
    }

    public h t() {
        return this.e;
    }

    public vq u() {
        return this.p;
    }

    public boolean v() {
        return false;
    }

    public boolean w() {
        return this.h.j();
    }

    public boolean x() {
        return this.e == h.FAILED;
    }

    public boolean y() {
        return this.e == h.LOADED;
    }

    public boolean z() {
        h hVar = this.e;
        return hVar == h.INIT_IN_PROGRESS || hVar == h.LOADING;
    }

    public String a(String str) {
        String str2 = this.a.a().name() + " - " + k() + " - state = " + this.e;
        return TextUtils.isEmpty(str) ? str2 : C0810OooO0o.OooO0oo(str2, " - ", str);
    }

    public void b(String str) {
        this.j = com.ironsource.mediationsdk.d.b().c(str);
    }

    private boolean b(z1 z1Var) {
        return new ArrayList(Arrays.asList(new z1[]{z1.LOAD_AD, z1.LOAD_AD_SUCCESS, z1.LOAD_AD_FAILED, z1.LOAD_AD_FAILED_WITH_REASON, z1.LOAD_AD_NO_FILL, z1.RELOAD_AD, z1.RELOAD_AD_SUCCESS, z1.RELOAD_AD_FAILED_WITH_REASON, z1.RELOAD_AD_NO_FILL, z1.DESTROY_AD, z1.AD_PRESENT_SCREEN, z1.AD_DISMISS_SCREEN, z1.AD_LEFT_APPLICATION, z1.AD_OPENED, z1.AD_CLOSED, z1.SHOW_AD, z1.SHOW_AD_FAILED, z1.AD_CLICKED, z1.AD_REWARDED})).contains(z1Var);
    }

    public Map<String, Object> a(z1 z1Var) {
        HashMap hashMap = new HashMap();
        try {
            BaseAdAdapter baseAdAdapter = this.c;
            String str = "";
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, baseAdAdapter != null ? baseAdAdapter.getNetworkAdapter().getAdapterVersion() : str);
            BaseAdAdapter baseAdAdapter2 = this.c;
            if (baseAdAdapter2 != null) {
                str = baseAdAdapter2.getNetworkAdapter().getNetworkSDKVersion();
            }
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, str);
        } catch (Exception e2) {
            StringBuilder SJowARcXwM = C5436HISPj7KHQ7.SJowARcXwM(e2, "could not get adapter version for event data");
            SJowARcXwM.append(k());
            IronLog.INTERNAL.error(a(SJowARcXwM.toString()));
        }
        hashMap.put("spId", this.h.i());
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.h.a());
        hashMap.put("instanceType", Integer.valueOf(l()));
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(o()));
        if (!TextUtils.isEmpty(this.j)) {
            hashMap.put("dynamicDemandSource", this.j);
        }
        hashMap.put("sessionDepth", r());
        if (this.a.e() != null && this.a.e().length() > 0) {
            hashMap.put("genericParams", this.a.e());
        }
        if (!TextUtils.isEmpty(this.a.c())) {
            hashMap.put("auctionId", this.a.c());
        }
        if (b(z1Var)) {
            hashMap.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.a.d()));
            if (!TextUtils.isEmpty(this.a.b())) {
                hashMap.put(IronSourceConstants.AUCTION_FALLBACK, this.a.b());
            }
        }
        if (!TextUtils.isEmpty(this.a.g().getCustomNetwork())) {
            hashMap.put(IronSourceConstants.EVENTS_CUSTOM_NETWORK_FIELD, this.a.g().getCustomNetwork());
        }
        return hashMap;
    }

    public Map<String, Object> a(Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("userId", this.a.i());
        return map;
    }

    public void a() {
        if (!this.p.c()) {
            L();
        } else {
            this.p.a(new a());
        }
    }

    /* access modifiers changed from: private */
    public void a(int i2, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i2 + ", " + str));
        if (D()) {
            uu uuVar = this.n;
            if (uuVar != null) {
                uuVar.e();
            }
            a(h.FAILED);
            a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i2, str, ib.a(this.m));
            this.f5119b.a(new IronSourceError(i2, str), this);
        } else if (this.e != h.FAILED) {
            String k2 = k();
            h hVar = this.e;
            ironLog.error(a("unexpected init failed for " + k2 + ", state - " + hVar + ", error - " + i2 + ", " + str));
            if (this.d != null) {
                h hVar2 = this.e;
                this.d.j.m("unexpected init failed, state - " + hVar2 + ", error - " + i2 + ", " + str);
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00ba, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0134, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(@org.jetbrains.annotations.NotNull com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType r13, int r14, java.lang.String r15) {
        /*
            r12 = this;
            java.lang.String r0 = "unexpected load failed, state - "
            java.lang.String r1 = "unexpected load failed for "
            java.lang.String r2 = "ad expired, state = "
            java.lang.String r3 = "ad expired for "
            com.ironsource.ib r4 = r12.m
            long r9 = com.ironsource.ib.a(r4)
            com.ironsource.mediationsdk.logger.IronLog r4 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Load duration = "
            r5.<init>(r6)
            r5.append(r9)
            java.lang.String r6 = ", error = "
            r5.append(r6)
            r5.append(r14)
            java.lang.String r6 = ", "
            r5.append(r6)
            r5.append(r15)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r12.a((java.lang.String) r5)
            r4.verbose(r5)
            com.ironsource.uu r5 = r12.n
            if (r5 == 0) goto L_0x003c
            r5.e()
        L_0x003c:
            java.lang.Object r11 = r12.q
            monitor-enter(r11)
            com.ironsource.s7$h r5 = r12.e     // Catch:{ all -> 0x005d }
            com.ironsource.s7$h r6 = com.ironsource.s7.h.LOADING     // Catch:{ all -> 0x005d }
            if (r5 != r6) goto L_0x0060
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r5.a((com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType) r6, (int) r7, (java.lang.String) r8, (long) r9)     // Catch:{ all -> 0x005d }
            com.ironsource.s7$h r13 = com.ironsource.s7.h.FAILED     // Catch:{ all -> 0x005d }
            r12.a((com.ironsource.s7.h) r13)     // Catch:{ all -> 0x005d }
            monitor-exit(r11)     // Catch:{ all -> 0x005d }
            Listener r13 = r12.f5119b
            com.ironsource.mediationsdk.logger.IronSourceError r0 = new com.ironsource.mediationsdk.logger.IronSourceError
            r0.<init>(r14, r15)
            r13.a(r0, r12)
            return
        L_0x005d:
            r13 = move-exception
            goto L_0x0135
        L_0x0060:
            com.ironsource.s7$h r6 = com.ironsource.s7.h.FAILED     // Catch:{ all -> 0x005d }
            if (r5 != r6) goto L_0x006d
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r5.a((com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType) r6, (int) r7, (java.lang.String) r8, (long) r9)     // Catch:{ all -> 0x005d }
            monitor-exit(r11)     // Catch:{ all -> 0x005d }
            return
        L_0x006d:
            com.ironsource.s7$h r6 = com.ironsource.s7.h.LOADED     // Catch:{ all -> 0x005d }
            if (r5 != r6) goto L_0x00bb
            com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType r5 = com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED     // Catch:{ all -> 0x005d }
            if (r13 != r5) goto L_0x00bb
            long r13 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x005d }
            java.lang.Long r13 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x005d }
            r12.l = r13     // Catch:{ all -> 0x005d }
            com.ironsource.a3 r13 = r12.h     // Catch:{ all -> 0x005d }
            java.lang.String r13 = r13.f()     // Catch:{ all -> 0x005d }
            com.ironsource.s7$h r14 = r12.e     // Catch:{ all -> 0x005d }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x005d }
            r15.<init>(r3)     // Catch:{ all -> 0x005d }
            r15.append(r13)     // Catch:{ all -> 0x005d }
            java.lang.String r13 = ", state = "
            r15.append(r13)     // Catch:{ all -> 0x005d }
            r15.append(r14)     // Catch:{ all -> 0x005d }
            java.lang.String r13 = r15.toString()     // Catch:{ all -> 0x005d }
            java.lang.String r13 = r12.a((java.lang.String) r13)     // Catch:{ all -> 0x005d }
            r4.error(r13)     // Catch:{ all -> 0x005d }
            com.ironsource.c2 r13 = r12.d     // Catch:{ all -> 0x005d }
            if (r13 == 0) goto L_0x00b9
            com.ironsource.lw r13 = r13.j     // Catch:{ all -> 0x005d }
            com.ironsource.s7$h r14 = r12.e     // Catch:{ all -> 0x005d }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x005d }
            r15.<init>(r2)     // Catch:{ all -> 0x005d }
            r15.append(r14)     // Catch:{ all -> 0x005d }
            java.lang.String r14 = r15.toString()     // Catch:{ all -> 0x005d }
            r13.a((java.lang.String) r14)     // Catch:{ all -> 0x005d }
        L_0x00b9:
            monitor-exit(r11)     // Catch:{ all -> 0x005d }
            return
        L_0x00bb:
            java.lang.String r13 = r12.k()     // Catch:{ all -> 0x005d }
            com.ironsource.s7$h r2 = r12.e     // Catch:{ all -> 0x005d }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x005d }
            r3.<init>(r1)     // Catch:{ all -> 0x005d }
            r3.append(r13)     // Catch:{ all -> 0x005d }
            java.lang.String r13 = ", state - "
            r3.append(r13)     // Catch:{ all -> 0x005d }
            r3.append(r2)     // Catch:{ all -> 0x005d }
            java.lang.String r13 = ", error - "
            r3.append(r13)     // Catch:{ all -> 0x005d }
            r3.append(r14)     // Catch:{ all -> 0x005d }
            java.lang.String r13 = ", "
            r3.append(r13)     // Catch:{ all -> 0x005d }
            r3.append(r15)     // Catch:{ all -> 0x005d }
            java.lang.String r13 = r3.toString()     // Catch:{ all -> 0x005d }
            java.lang.String r13 = r12.a((java.lang.String) r13)     // Catch:{ all -> 0x005d }
            r4.error(r13)     // Catch:{ all -> 0x005d }
            com.ironsource.s7$h r13 = r12.e     // Catch:{ all -> 0x005d }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x005d }
            r1.<init>(r0)     // Catch:{ all -> 0x005d }
            r1.append(r13)     // Catch:{ all -> 0x005d }
            java.lang.String r13 = ", error - "
            r1.append(r13)     // Catch:{ all -> 0x005d }
            r1.append(r14)     // Catch:{ all -> 0x005d }
            java.lang.String r13 = ", "
            r1.append(r13)     // Catch:{ all -> 0x005d }
            r1.append(r15)     // Catch:{ all -> 0x005d }
            java.lang.String r13 = r1.toString()     // Catch:{ all -> 0x005d }
            com.ironsource.c2 r14 = r12.d     // Catch:{ all -> 0x005d }
            if (r14 == 0) goto L_0x0133
            boolean r14 = r12.v()     // Catch:{ all -> 0x005d }
            if (r14 == 0) goto L_0x011c
            com.ironsource.c2 r14 = r12.d     // Catch:{ all -> 0x005d }
            com.ironsource.lw r14 = r14.j     // Catch:{ all -> 0x005d }
            r14.r(r13)     // Catch:{ all -> 0x005d }
            goto L_0x0133
        L_0x011c:
            com.ironsource.k1 r14 = r12.a     // Catch:{ all -> 0x005d }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r14 = r14.a()     // Catch:{ all -> 0x005d }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r15 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ all -> 0x005d }
            if (r14 != r15) goto L_0x012c
            com.ironsource.s7$h r14 = r12.e     // Catch:{ all -> 0x005d }
            com.ironsource.s7$h r15 = com.ironsource.s7.h.SHOWING     // Catch:{ all -> 0x005d }
            if (r14 == r15) goto L_0x0133
        L_0x012c:
            com.ironsource.c2 r14 = r12.d     // Catch:{ all -> 0x005d }
            com.ironsource.lw r14 = r14.j     // Catch:{ all -> 0x005d }
            r14.o(r13)     // Catch:{ all -> 0x005d }
        L_0x0133:
            monitor-exit(r11)     // Catch:{ all -> 0x005d }
            return
        L_0x0135:
            monitor-exit(r11)     // Catch:{ all -> 0x005d }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.s7.a(com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType, int, java.lang.String):void");
    }

    private void a(AdapterErrorType adapterErrorType, int i2, String str, long j2) {
        if (this.d == null) {
            return;
        }
        if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
            if (v()) {
                this.d.f.b(j2, i2);
            } else {
                this.d.f.a(j2, i2);
            }
        } else if (TextUtils.isEmpty(str)) {
            this.d.f.a(j2, i2, false);
        } else if (v()) {
            this.d.f.a(j2, i2, str);
        } else {
            this.d.f.a(j2, i2, str, false);
        }
    }

    public void a(h hVar) {
        IronLog.INTERNAL.verbose(d());
        this.e = hVar;
    }

    public void a(boolean z) {
        this.f.set(z);
    }
}
