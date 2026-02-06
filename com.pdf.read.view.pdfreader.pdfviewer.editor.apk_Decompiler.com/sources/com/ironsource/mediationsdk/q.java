package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.ac;
import com.ironsource.b8;
import com.ironsource.bs;
import com.ironsource.c8;
import com.ironsource.ds;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.fp;
import com.ironsource.fr;
import com.ironsource.fs;
import com.ironsource.gl;
import com.ironsource.gs;
import com.ironsource.hi;
import com.ironsource.hl;
import com.ironsource.jg;
import com.ironsource.lg;
import com.ironsource.m5;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.o;
import com.ironsource.o5;
import com.ironsource.oc;
import com.ironsource.on;
import com.ironsource.q9;
import com.ironsource.r4;
import com.ironsource.vt;
import com.ironsource.wk;
import com.ironsource.y7;
import com.ironsource.z7;
import com.ironsource.zb;
import com.itextpdf.text.pdf.PdfBoolean;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

class q extends m implements gl, gs, r4, lg, fp, o {
    private e A;
    private long B;
    private Boolean C;
    private final Object D;
    private oc E;
    private final long F;
    private final jg.a G;
    private final jg H;
    private hl e;
    private ConcurrentHashMap<String, m5> f;
    private ConcurrentHashMap<String, h.a> g;
    private m5 h;
    private h i;
    private e j;
    private JSONObject k;
    private fs l;
    private boolean m;
    private boolean n;
    /* access modifiers changed from: private */
    public long o;
    private String p = "";
    private int q;
    private NetworkStateReceiver r;
    private boolean s;
    /* access modifiers changed from: private */
    public final ConcurrentHashMap<String, r> t;
    private vt u;
    private int v;
    private String w;
    private int x;
    private boolean y;
    private boolean z;

    public class a implements Runnable {
        final /* synthetic */ NetworkSettings a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ bs f4973b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        public a(NetworkSettings networkSettings, bs bsVar, String str, String str2) {
            this.a = networkSettings;
            this.f4973b = bsVar;
            this.c = str;
            this.d = str2;
        }

        public void run() {
            q.this.a(this.a, this.f4973b, this.c, this.d);
        }
    }

    public class b extends TimerTask {
        public b() {
        }

        public void run() {
            q.this.j();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        public void run() {
            q.this.d("makeAuction()");
            long unused = q.this.o = OooOOO0.Wja3o2vx62();
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            q.this.b(hashMap, arrayList, sb, arrayList2);
            q.this.a((Map<String, Object>) hashMap, (List<String>) arrayList, sb, (List<y7>) arrayList2);
        }
    }

    public class d implements b8.b {
        final /* synthetic */ Map a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ StringBuilder f4974b;
        final /* synthetic */ List c;

        public d(Map map, StringBuilder sb, List list) {
            this.a = map;
            this.f4974b = sb;
            this.c = list;
        }

        public void a(@NotNull List<c8> list, long j, @NotNull List<String> list2) {
            q.this.c(ac.RV_COLLECT_TOKENS_COMPLETED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j)}}));
            for (c8 next : list) {
                r rVar = (r) q.this.t.get(next.c());
                if (next.a() != null) {
                    this.a.put(next.c(), next.a());
                    StringBuilder sb = this.f4974b;
                    sb.append(next.d());
                    sb.append(next.c());
                    sb.append(",");
                    if (rVar != null) {
                        rVar.a(ac.RV_INSTANCE_COLLECT_TOKEN_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(next.e())}});
                    }
                } else if (rVar != null) {
                    rVar.a(ac.RV_INSTANCE_COLLECT_TOKEN_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(next.e())}, new Object[]{"reason", next.b()}});
                }
            }
            for (String str : list2) {
                r rVar2 = (r) q.this.t.get(str);
                if (rVar2 != null) {
                    rVar2.a(ac.RV_INSTANCE_COLLECT_TOKEN_TIMED_OUT, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j)}});
                }
            }
            q.this.a((Map<String, Object>) this.a, (List<String>) this.c, this.f4974b.toString());
        }

        public void onFailure(String str) {
            q.this.c(ac.RV_COLLECT_TOKENS_FAILED, wk.a(new Object[][]{new Object[]{"reason", str}}));
            q.this.a((Map<String, Object>) this.a, (List<String>) this.c, this.f4974b.toString());
        }
    }

    public enum e {
        RV_STATE_INITIATING,
        RV_STATE_AUCTION_IN_PROGRESS,
        RV_STATE_NOT_LOADED,
        RV_STATE_LOADING_SMASHES,
        RV_STATE_READY_TO_SHOW
    }

    public q(List<NetworkSettings> list, bs bsVar, String str, String str2, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        super(hashSet, ironSourceSegment);
        boolean z2 = false;
        this.s = false;
        this.v = 1;
        this.D = new Object();
        this.G = on.O().m();
        this.H = on.U().C();
        long Wja3o2vx62 = OooOOO0.Wja3o2vx62();
        c(ac.RV_MANAGER_INIT_STARTED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.LWS_RV_MANAGER_NAME}}));
        a(e.RV_STATE_INITIATING);
        this.C = null;
        this.x = bsVar.g();
        this.y = bsVar.j();
        this.w = "";
        this.k = null;
        o5 k2 = bsVar.k();
        this.z = false;
        this.e = new hl(bsVar.k().f(), bsVar.k().i());
        this.f = new ConcurrentHashMap<>();
        this.g = new ConcurrentHashMap<>();
        this.B = OooOOO0.Wja3o2vx62();
        this.m = k2.g() > 0 ? true : z2;
        this.n = k2.n();
        if (this.m) {
            this.j = new e(IronSource.AD_UNIT.REWARDED_VIDEO, k2, this);
        }
        this.l = new fs(k2, this);
        ConcurrentHashMap<String, r> concurrentHashMap = new ConcurrentHashMap<>();
        this.t = concurrentHashMap;
        a(list, bsVar, str, str2);
        this.i = new h(list, k2.c());
        vt vtVar = new vt();
        this.u = vtVar;
        vtVar.a((List<? extends hi.b>) new ArrayList(concurrentHashMap.values()));
        this.E = new oc(bsVar.c(), this);
        this.F = bsVar.l();
        c(ac.RV_MANAGER_INIT_ENDED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - Wja3o2vx62)}}));
        a(k2.k());
    }

    /* access modifiers changed from: private */
    public void c(ac acVar, Map<String, Object> map) {
        a(acVar, map, false, false);
    }

    private List<m5> g() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (r next : this.t.values()) {
            if (!next.p() && !this.u.b(next) && this.e.b(next)) {
                copyOnWriteArrayList.add(new m5(next.c()));
            }
        }
        return copyOnWriteArrayList;
    }

    private void h() {
        a(e.RV_STATE_NOT_LOADED);
        if (!this.z) {
            b(false);
        }
        this.l.a();
    }

    private void i() {
        StringBuilder sb;
        if (this.e.c().isEmpty()) {
            d("loadSmashes -  waterfall is empty");
            a(ac.TROUBLESHOOTING_RV_LOAD_FAILED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 80004}, new Object[]{"reason", "waterfall is empty"}}));
            h();
            return;
        }
        a(e.RV_STATE_LOADING_SMASHES);
        int i2 = 0;
        for (int i3 = 0; i3 < this.e.c().size() && i2 < this.x; i3++) {
            r rVar = this.e.c().get(i3);
            if (rVar.h()) {
                if (!this.y || !rVar.p()) {
                    g(rVar);
                    i2++;
                } else if (i2 == 0) {
                    sb.append(rVar.c());
                    sb.append(". No other instances will be loaded at the same time.");
                    String sb2 = sb.toString();
                    d(sb2);
                    IronSourceUtils.sendAutomationLog(sb2);
                    g(rVar);
                    return;
                } else {
                    sb = new StringBuilder("Advanced Loading: Won't start loading bidder ");
                    sb.append(rVar.c());
                    sb.append(" as a non bidder is being loaded");
                    String sb3 = sb.toString();
                    d(sb3);
                    IronSourceUtils.sendAutomationLog(sb3);
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void j() {
        synchronized (this.D) {
            try {
                e eVar = this.A;
                e eVar2 = e.RV_STATE_AUCTION_IN_PROGRESS;
                if (eVar != eVar2) {
                    a(eVar2);
                    AsyncTask.execute(new c());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void k() {
        List<m5> g2 = g();
        a(g2, "fallback_" + System.currentTimeMillis(), this.k);
    }

    public void d(r rVar) {
        this.e.a(rVar);
        this.v++;
        a(rVar, "onRewardedVideoAdOpened");
        if (this.m) {
            m5 m5Var = this.f.get(rVar.c());
            if (m5Var != null) {
                hl hlVar = this.e;
                hlVar.a(hlVar.d(), m5Var.a(this.w), m5Var.d());
                this.j.a(m5Var, rVar.g(), this.h, this.w);
                this.g.put(rVar.c(), h.a.ISAuctionPerformanceShowedSuccessfully);
                a(m5Var, this.w);
            } else {
                String c2 = rVar.c();
                c(OooOOO0.OooO00o("onRewardedVideoAdOpened showing instance ", c2, " missing from waterfall"));
                a(ac.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1011}, new Object[]{"reason", "Showing missing " + this.A}, new Object[]{IronSourceConstants.EVENTS_EXT1, c2}}));
            }
        }
        fr.a().c(this.e.a(rVar.u()));
        b(false);
        this.l.c();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x011d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(com.ironsource.mediationsdk.r r13) {
        /*
            r12 = this;
            java.lang.String r0 = "onLoadSuccess wrong auction ID "
            java.lang.String r1 = "onLoadSuccess was invoked with auctionId: "
            java.lang.String r2 = "Loaded missing "
            java.lang.String r3 = "onLoadSuccess winner instance "
            java.lang.String r4 = "onLoadSuccess mState="
            java.lang.Object r5 = r12.D
            monitor-enter(r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b7 }
            r6.<init>(r4)     // Catch:{ all -> 0x00b7 }
            com.ironsource.mediationsdk.q$e r4 = r12.A     // Catch:{ all -> 0x00b7 }
            r6.append(r4)     // Catch:{ all -> 0x00b7 }
            java.lang.String r4 = r6.toString()     // Catch:{ all -> 0x00b7 }
            r12.a((com.ironsource.mediationsdk.r) r13, (java.lang.String) r4)     // Catch:{ all -> 0x00b7 }
            java.lang.String r4 = r13.u()     // Catch:{ all -> 0x00b7 }
            com.ironsource.hl r6 = r12.e     // Catch:{ all -> 0x00b7 }
            java.lang.String r6 = r6.d()     // Catch:{ all -> 0x00b7 }
            if (r4 != r6) goto L_0x011e
            com.ironsource.mediationsdk.q$e r4 = r12.A     // Catch:{ all -> 0x00b7 }
            com.ironsource.mediationsdk.q$e r6 = com.ironsource.mediationsdk.q.e.RV_STATE_AUCTION_IN_PROGRESS     // Catch:{ all -> 0x00b7 }
            if (r4 != r6) goto L_0x0032
            goto L_0x011e
        L_0x0032:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.h$a> r0 = r12.g     // Catch:{ all -> 0x00b7 }
            java.lang.String r1 = r13.c()     // Catch:{ all -> 0x00b7 }
            com.ironsource.mediationsdk.h$a r4 = com.ironsource.mediationsdk.h.a.ISAuctionPerformanceLoadedSuccessfully     // Catch:{ all -> 0x00b7 }
            r0.put(r1, r4)     // Catch:{ all -> 0x00b7 }
            com.ironsource.mediationsdk.q$e r0 = r12.A     // Catch:{ all -> 0x00b7 }
            com.ironsource.mediationsdk.q$e r1 = com.ironsource.mediationsdk.q.e.RV_STATE_LOADING_SMASHES     // Catch:{ all -> 0x00b7 }
            if (r0 != r1) goto L_0x011c
            com.ironsource.mediationsdk.q$e r0 = com.ironsource.mediationsdk.q.e.RV_STATE_READY_TO_SHOW     // Catch:{ all -> 0x00b7 }
            r12.a((com.ironsource.mediationsdk.q.e) r0)     // Catch:{ all -> 0x00b7 }
            java.util.Date r0 = new java.util.Date     // Catch:{ all -> 0x00b7 }
            r0.<init>()     // Catch:{ all -> 0x00b7 }
            long r6 = r0.getTime()     // Catch:{ all -> 0x00b7 }
            long r8 = r12.o     // Catch:{ all -> 0x00b7 }
            long r6 = r6 - r8
            com.ironsource.ac r0 = com.ironsource.ac.RV_BUSINESS_MEDIATION_LOAD_SUCCESS     // Catch:{ all -> 0x00b7 }
            java.lang.String r4 = "duration"
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x00b7 }
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r6}     // Catch:{ all -> 0x00b7 }
            java.lang.Object[][] r4 = new java.lang.Object[][]{r4}     // Catch:{ all -> 0x00b7 }
            java.util.Map r4 = com.ironsource.wk.a(r4)     // Catch:{ all -> 0x00b7 }
            r12.a((com.ironsource.ac) r0, (java.util.Map<java.lang.String, java.lang.Object>) r4)     // Catch:{ all -> 0x00b7 }
            com.ironsource.oc r0 = r12.E     // Catch:{ all -> 0x00b7 }
            r6 = 0
            r0.a((long) r6)     // Catch:{ all -> 0x00b7 }
            boolean r0 = r12.m     // Catch:{ all -> 0x00b7 }
            if (r0 == 0) goto L_0x0118
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.m5> r0 = r12.f     // Catch:{ all -> 0x00b7 }
            java.lang.String r4 = r13.c()     // Catch:{ all -> 0x00b7 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x00b7 }
            r11 = r0
            com.ironsource.m5 r11 = (com.ironsource.m5) r11     // Catch:{ all -> 0x00b7 }
            if (r11 == 0) goto L_0x00ba
            com.ironsource.hl r0 = r12.e     // Catch:{ all -> 0x00b7 }
            java.lang.String r1 = r0.d()     // Catch:{ all -> 0x00b7 }
            java.lang.String r2 = ""
            com.ironsource.mediationsdk.impressionData.ImpressionData r2 = r11.a(r2)     // Catch:{ all -> 0x00b7 }
            com.ironsource.cn r3 = r11.d()     // Catch:{ all -> 0x00b7 }
            r0.a(r1, r2, r3)     // Catch:{ all -> 0x00b7 }
            com.ironsource.mediationsdk.e r0 = r12.j     // Catch:{ all -> 0x00b7 }
            int r1 = r13.g()     // Catch:{ all -> 0x00b7 }
            com.ironsource.m5 r2 = r12.h     // Catch:{ all -> 0x00b7 }
            r0.a((com.ironsource.m5) r11, (int) r1, (com.ironsource.m5) r2)     // Catch:{ all -> 0x00b7 }
            com.ironsource.mediationsdk.e r6 = r12.j     // Catch:{ all -> 0x00b7 }
            com.ironsource.hl r0 = r12.e     // Catch:{ all -> 0x00b7 }
            java.util.concurrent.CopyOnWriteArrayList r7 = r0.c()     // Catch:{ all -> 0x00b7 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.m5> r8 = r12.f     // Catch:{ all -> 0x00b7 }
            int r9 = r13.g()     // Catch:{ all -> 0x00b7 }
            com.ironsource.m5 r10 = r12.h     // Catch:{ all -> 0x00b7 }
            r6.a((java.util.concurrent.CopyOnWriteArrayList<com.ironsource.mediationsdk.y>) r7, (java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.m5>) r8, (int) r9, (com.ironsource.m5) r10, (com.ironsource.m5) r11)     // Catch:{ all -> 0x00b7 }
            goto L_0x0118
        L_0x00b7:
            r13 = move-exception
            goto L_0x0169
        L_0x00ba:
            java.lang.String r0 = r13.c()     // Catch:{ all -> 0x00b7 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b7 }
            r4.<init>(r3)     // Catch:{ all -> 0x00b7 }
            r4.append(r0)     // Catch:{ all -> 0x00b7 }
            java.lang.String r3 = " missing from waterfall. auctionId: "
            r4.append(r3)     // Catch:{ all -> 0x00b7 }
            java.lang.String r13 = r13.u()     // Catch:{ all -> 0x00b7 }
            r4.append(r13)     // Catch:{ all -> 0x00b7 }
            java.lang.String r13 = " and the current id is "
            r4.append(r13)     // Catch:{ all -> 0x00b7 }
            com.ironsource.hl r13 = r12.e     // Catch:{ all -> 0x00b7 }
            java.lang.String r13 = r13.d()     // Catch:{ all -> 0x00b7 }
            r4.append(r13)     // Catch:{ all -> 0x00b7 }
            java.lang.String r13 = r4.toString()     // Catch:{ all -> 0x00b7 }
            r12.c((java.lang.String) r13)     // Catch:{ all -> 0x00b7 }
            com.ironsource.ac r13 = com.ironsource.ac.TROUBLESHOOTING_RV_NOTIFICATIONS_ERROR     // Catch:{ all -> 0x00b7 }
            java.lang.String r3 = "errorCode"
            r4 = 1010(0x3f2, float:1.415E-42)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x00b7 }
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}     // Catch:{ all -> 0x00b7 }
            java.lang.String r4 = "reason"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b7 }
            r6.<init>(r2)     // Catch:{ all -> 0x00b7 }
            r6.append(r1)     // Catch:{ all -> 0x00b7 }
            java.lang.String r1 = r6.toString()     // Catch:{ all -> 0x00b7 }
            java.lang.Object[] r1 = new java.lang.Object[]{r4, r1}     // Catch:{ all -> 0x00b7 }
            java.lang.String r2 = "ext1"
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}     // Catch:{ all -> 0x00b7 }
            java.lang.Object[][] r0 = new java.lang.Object[][]{r3, r1, r0}     // Catch:{ all -> 0x00b7 }
            java.util.Map r0 = com.ironsource.wk.a(r0)     // Catch:{ all -> 0x00b7 }
            r12.a((com.ironsource.ac) r13, (java.util.Map<java.lang.String, java.lang.Object>) r0)     // Catch:{ all -> 0x00b7 }
        L_0x0118:
            r13 = 1
            r12.b((boolean) r13)     // Catch:{ all -> 0x00b7 }
        L_0x011c:
            monitor-exit(r5)     // Catch:{ all -> 0x00b7 }
            return
        L_0x011e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b7 }
            r2.<init>(r1)     // Catch:{ all -> 0x00b7 }
            java.lang.String r1 = r13.u()     // Catch:{ all -> 0x00b7 }
            r2.append(r1)     // Catch:{ all -> 0x00b7 }
            java.lang.String r1 = " and the current id is "
            r2.append(r1)     // Catch:{ all -> 0x00b7 }
            com.ironsource.hl r1 = r12.e     // Catch:{ all -> 0x00b7 }
            java.lang.String r1 = r1.d()     // Catch:{ all -> 0x00b7 }
            r2.append(r1)     // Catch:{ all -> 0x00b7 }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x00b7 }
            r12.d((java.lang.String) r1)     // Catch:{ all -> 0x00b7 }
            com.ironsource.ac r1 = com.ironsource.ac.RV_MANAGER_UNEXPECTED_STATE     // Catch:{ all -> 0x00b7 }
            java.lang.String r2 = "errorCode"
            r3 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x00b7 }
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}     // Catch:{ all -> 0x00b7 }
            java.lang.String r3 = "reason"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b7 }
            r4.<init>(r0)     // Catch:{ all -> 0x00b7 }
            com.ironsource.mediationsdk.q$e r0 = r12.A     // Catch:{ all -> 0x00b7 }
            r4.append(r0)     // Catch:{ all -> 0x00b7 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x00b7 }
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r0}     // Catch:{ all -> 0x00b7 }
            java.lang.Object[][] r0 = new java.lang.Object[][]{r2, r0}     // Catch:{ all -> 0x00b7 }
            r13.a((com.ironsource.ac) r1, (java.lang.Object[][]) r0)     // Catch:{ all -> 0x00b7 }
            monitor-exit(r5)     // Catch:{ all -> 0x00b7 }
            return
        L_0x0169:
            monitor-exit(r5)     // Catch:{ all -> 0x00b7 }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.q.e(com.ironsource.mediationsdk.r):void");
    }

    public void f(r rVar) {
        a(rVar, "onRewardedVideoAdEnded");
        fr.a().b();
    }

    public void shouldTrackNetworkState(Context context, boolean z2) {
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "LWSProgRvManager Should Track Network State: " + z2, 0);
        try {
            this.s = z2;
            if (z2) {
                if (this.r == null) {
                    this.r = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.r, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.r != null) {
                context.getApplicationContext().unregisterReceiver(this.r);
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("Got an error from receiver with message: " + e2.getMessage());
        }
    }

    private String a(m5 m5Var) {
        r rVar = this.t.get(m5Var.c());
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(rVar != null ? Integer.toString(rVar.g()) : TextUtils.isEmpty(m5Var.k()) ? "1" : "2");
        OooOO0O.append(m5Var.c());
        return OooOO0O.toString();
    }

    private void g(r rVar) {
        String k2 = this.f.get(rVar.c()).k();
        JSONObject a2 = this.f.get(rVar.c()).a();
        rVar.c(k2);
        rVar.a(k2, a2);
    }

    public void b() {
        d("onLoadTriggered: RV load was triggered in " + this.A + " state");
        a(0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0144, code lost:
        r11 = r3.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x014c, code lost:
        if (r11.hasNext() == false) goto L_0x0158;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x014e, code lost:
        g((com.ironsource.mediationsdk.r) r11.next());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0158, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(com.ironsource.mediationsdk.r r11) {
        /*
            r10 = this;
            java.lang.String r0 = "loadError wrong auction ID "
            java.lang.String r1 = "onLoadError was invoked with auctionId:"
            java.lang.String r2 = "onLoadError mState="
            java.util.concurrent.CopyOnWriteArrayList r3 = new java.util.concurrent.CopyOnWriteArrayList
            r3.<init>()
            java.lang.Object r4 = r10.D
            monitor-enter(r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x004a }
            r5.<init>(r2)     // Catch:{ all -> 0x004a }
            com.ironsource.mediationsdk.q$e r2 = r10.A     // Catch:{ all -> 0x004a }
            r5.append(r2)     // Catch:{ all -> 0x004a }
            java.lang.String r2 = r5.toString()     // Catch:{ all -> 0x004a }
            r10.a((com.ironsource.mediationsdk.r) r11, (java.lang.String) r2)     // Catch:{ all -> 0x004a }
            java.lang.String r2 = r11.u()     // Catch:{ all -> 0x004a }
            com.ironsource.hl r5 = r10.e     // Catch:{ all -> 0x004a }
            java.lang.String r5 = r5.d()     // Catch:{ all -> 0x004a }
            if (r2 != r5) goto L_0x0159
            com.ironsource.mediationsdk.q$e r2 = r10.A     // Catch:{ all -> 0x004a }
            com.ironsource.mediationsdk.q$e r5 = com.ironsource.mediationsdk.q.e.RV_STATE_AUCTION_IN_PROGRESS     // Catch:{ all -> 0x004a }
            if (r2 != r5) goto L_0x0033
            goto L_0x0159
        L_0x0033:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.h$a> r0 = r10.g     // Catch:{ all -> 0x004a }
            java.lang.String r1 = r11.c()     // Catch:{ all -> 0x004a }
            com.ironsource.mediationsdk.h$a r2 = com.ironsource.mediationsdk.h.a.ISAuctionPerformanceFailedToLoad     // Catch:{ all -> 0x004a }
            r0.put(r1, r2)     // Catch:{ all -> 0x004a }
            com.ironsource.mediationsdk.q$e r0 = r10.A     // Catch:{ all -> 0x004a }
            com.ironsource.mediationsdk.q$e r1 = com.ironsource.mediationsdk.q.e.RV_STATE_LOADING_SMASHES     // Catch:{ all -> 0x004a }
            if (r0 == r1) goto L_0x004d
            com.ironsource.mediationsdk.q$e r1 = com.ironsource.mediationsdk.q.e.RV_STATE_READY_TO_SHOW     // Catch:{ all -> 0x004a }
            if (r0 == r1) goto L_0x004d
            monitor-exit(r4)     // Catch:{ all -> 0x004a }
            return
        L_0x004a:
            r11 = move-exception
            goto L_0x01a4
        L_0x004d:
            com.ironsource.hl r0 = r10.e     // Catch:{ all -> 0x004a }
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.c()     // Catch:{ all -> 0x004a }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x004a }
            r1 = 0
            r2 = r1
            r5 = r2
        L_0x005a:
            boolean r6 = r0.hasNext()     // Catch:{ all -> 0x004a }
            if (r6 == 0) goto L_0x0102
            java.lang.Object r6 = r0.next()     // Catch:{ all -> 0x004a }
            com.ironsource.mediationsdk.r r6 = (com.ironsource.mediationsdk.r) r6     // Catch:{ all -> 0x004a }
            boolean r7 = r6.h()     // Catch:{ all -> 0x004a }
            r8 = 1
            if (r7 == 0) goto L_0x00f0
            boolean r7 = r10.y     // Catch:{ all -> 0x004a }
            if (r7 == 0) goto L_0x00c8
            boolean r7 = r6.p()     // Catch:{ all -> 0x004a }
            if (r7 == 0) goto L_0x00c8
            if (r2 != 0) goto L_0x009d
            if (r5 == 0) goto L_0x007c
            goto L_0x009d
        L_0x007c:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x004a }
            r7.<init>()     // Catch:{ all -> 0x004a }
            java.lang.String r9 = "Advanced Loading: Starting to load bidder "
            r7.append(r9)     // Catch:{ all -> 0x004a }
            java.lang.String r9 = r6.c()     // Catch:{ all -> 0x004a }
            r7.append(r9)     // Catch:{ all -> 0x004a }
            java.lang.String r9 = ". No other instances will be loaded at the same time."
            r7.append(r9)     // Catch:{ all -> 0x004a }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x004a }
            r10.d((java.lang.String) r7)     // Catch:{ all -> 0x004a }
            com.ironsource.mediationsdk.utils.IronSourceUtils.sendAutomationLog(r7)     // Catch:{ all -> 0x004a }
            goto L_0x00c8
        L_0x009d:
            if (r2 == 0) goto L_0x00a2
            java.lang.String r11 = "a non bidder is being loaded"
            goto L_0x00a4
        L_0x00a2:
            java.lang.String r11 = "a non bidder was already loaded successfully"
        L_0x00a4:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x004a }
            r0.<init>()     // Catch:{ all -> 0x004a }
            java.lang.String r7 = "Advanced Loading: Won't start loading bidder "
            r0.append(r7)     // Catch:{ all -> 0x004a }
            java.lang.String r6 = r6.c()     // Catch:{ all -> 0x004a }
            r0.append(r6)     // Catch:{ all -> 0x004a }
            java.lang.String r6 = " as "
            r0.append(r6)     // Catch:{ all -> 0x004a }
            r0.append(r11)     // Catch:{ all -> 0x004a }
            java.lang.String r11 = r0.toString()     // Catch:{ all -> 0x004a }
            r10.d((java.lang.String) r11)     // Catch:{ all -> 0x004a }
            com.ironsource.mediationsdk.utils.IronSourceUtils.sendAutomationLog(r11)     // Catch:{ all -> 0x004a }
            goto L_0x0102
        L_0x00c8:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.m5> r7 = r10.f     // Catch:{ all -> 0x004a }
            java.lang.String r9 = r6.c()     // Catch:{ all -> 0x004a }
            java.lang.Object r7 = r7.get(r9)     // Catch:{ all -> 0x004a }
            if (r7 == 0) goto L_0x005a
            r3.add(r6)     // Catch:{ all -> 0x004a }
            boolean r7 = r10.y     // Catch:{ all -> 0x004a }
            if (r7 == 0) goto L_0x0102
            boolean r7 = r11.p()     // Catch:{ all -> 0x004a }
            if (r7 == 0) goto L_0x0102
            boolean r6 = r6.p()     // Catch:{ all -> 0x004a }
            if (r6 != 0) goto L_0x0102
            int r6 = r3.size()     // Catch:{ all -> 0x004a }
            int r7 = r10.x     // Catch:{ all -> 0x004a }
            if (r6 >= r7) goto L_0x0102
            goto L_0x00f6
        L_0x00f0:
            boolean r7 = r6.z()     // Catch:{ all -> 0x004a }
            if (r7 == 0) goto L_0x00f9
        L_0x00f6:
            r2 = r8
            goto L_0x005a
        L_0x00f9:
            boolean r6 = r6.A()     // Catch:{ all -> 0x004a }
            if (r6 == 0) goto L_0x005a
            r5 = r8
            goto L_0x005a
        L_0x0102:
            int r11 = r3.size()     // Catch:{ all -> 0x004a }
            if (r11 != 0) goto L_0x0143
            if (r5 != 0) goto L_0x0143
            if (r2 != 0) goto L_0x0143
            java.lang.String r11 = "onLoadError(): No other available smashes"
            r10.d((java.lang.String) r11)     // Catch:{ all -> 0x004a }
            boolean r11 = r10.z     // Catch:{ all -> 0x004a }
            if (r11 != 0) goto L_0x0118
            r10.b((boolean) r1)     // Catch:{ all -> 0x004a }
        L_0x0118:
            com.ironsource.ac r11 = com.ironsource.ac.TROUBLESHOOTING_RV_LOAD_FAILED     // Catch:{ all -> 0x004a }
            java.lang.String r0 = "errorCode"
            r1 = 509(0x1fd, float:7.13E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004a }
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}     // Catch:{ all -> 0x004a }
            java.lang.String r1 = "reason"
            java.lang.String r2 = "Mediation No fill"
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}     // Catch:{ all -> 0x004a }
            java.lang.Object[][] r0 = new java.lang.Object[][]{r0, r1}     // Catch:{ all -> 0x004a }
            java.util.Map r0 = com.ironsource.wk.a(r0)     // Catch:{ all -> 0x004a }
            r10.a((com.ironsource.ac) r11, (java.util.Map<java.lang.String, java.lang.Object>) r0)     // Catch:{ all -> 0x004a }
            com.ironsource.mediationsdk.q$e r11 = com.ironsource.mediationsdk.q.e.RV_STATE_NOT_LOADED     // Catch:{ all -> 0x004a }
            r10.a((com.ironsource.mediationsdk.q.e) r11)     // Catch:{ all -> 0x004a }
            com.ironsource.fs r11 = r10.l     // Catch:{ all -> 0x004a }
            r11.a()     // Catch:{ all -> 0x004a }
        L_0x0143:
            monitor-exit(r4)     // Catch:{ all -> 0x004a }
            java.util.Iterator r11 = r3.iterator()
        L_0x0148:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x0158
            java.lang.Object r0 = r11.next()
            com.ironsource.mediationsdk.r r0 = (com.ironsource.mediationsdk.r) r0
            r10.g(r0)
            goto L_0x0148
        L_0x0158:
            return
        L_0x0159:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x004a }
            r2.<init>(r1)     // Catch:{ all -> 0x004a }
            java.lang.String r1 = r11.u()     // Catch:{ all -> 0x004a }
            r2.append(r1)     // Catch:{ all -> 0x004a }
            java.lang.String r1 = " and the current id is "
            r2.append(r1)     // Catch:{ all -> 0x004a }
            com.ironsource.hl r1 = r10.e     // Catch:{ all -> 0x004a }
            java.lang.String r1 = r1.d()     // Catch:{ all -> 0x004a }
            r2.append(r1)     // Catch:{ all -> 0x004a }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x004a }
            r10.d((java.lang.String) r1)     // Catch:{ all -> 0x004a }
            com.ironsource.ac r1 = com.ironsource.ac.RV_MANAGER_UNEXPECTED_STATE     // Catch:{ all -> 0x004a }
            java.lang.String r2 = "errorCode"
            r3 = 4
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x004a }
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}     // Catch:{ all -> 0x004a }
            java.lang.String r3 = "reason"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x004a }
            r5.<init>(r0)     // Catch:{ all -> 0x004a }
            com.ironsource.mediationsdk.q$e r0 = r10.A     // Catch:{ all -> 0x004a }
            r5.append(r0)     // Catch:{ all -> 0x004a }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x004a }
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r0}     // Catch:{ all -> 0x004a }
            java.lang.Object[][] r0 = new java.lang.Object[][]{r2, r0}     // Catch:{ all -> 0x004a }
            r11.a((com.ironsource.ac) r1, (java.lang.Object[][]) r0)     // Catch:{ all -> 0x004a }
            monitor-exit(r4)     // Catch:{ all -> 0x004a }
            return
        L_0x01a4:
            monitor-exit(r4)     // Catch:{ all -> 0x004a }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.q.c(com.ironsource.mediationsdk.r):void");
    }

    private void b(ac acVar) {
        a(acVar, (Map<String, Object>) null, false, false);
    }

    private void c(r rVar, Placement placement) {
        d("showVideo()");
        this.u.a((hi.b) rVar);
        if (this.u.b(rVar)) {
            rVar.B();
            IronSourceUtils.sendAutomationLog(rVar.c() + " rewarded video is now session capped");
        }
        jg.a aVar = this.G;
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        String placementName = placement.getPlacementName();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        aVar.a(applicationContext, placementName, ad_unit);
        if (this.H.b(ContextProvider.getInstance().getApplicationContext(), placement, ad_unit)) {
            a(ac.RV_CAP_PLACEMENT);
        }
        this.E.a();
        rVar.a(placement);
    }

    private void b(ac acVar, Map<String, Object> map) {
        a(acVar, map, true, true);
    }

    private void c(String str) {
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "LWSProgRvManager: " + str, 3);
    }

    private boolean c(ac acVar) {
        return acVar == ac.RV_BUSINESS_MEDIATION_LOAD_SUCCESS || acVar == ac.RV_AUCTION_SUCCESS || acVar == ac.RV_AUCTION_FAILED || acVar == ac.RV_AD_UNIT_CAPPED;
    }

    private boolean c(boolean z2) {
        Boolean bool = this.C;
        if (bool == null) {
            return false;
        }
        return (z2 && !bool.booleanValue() && d()) || (!z2 && this.C.booleanValue());
    }

    public void b(r rVar) {
        String str;
        a(rVar, "onRewardedVideoAdClosed, mediation state: " + this.A.name());
        fr.a().b(this.e.a(rVar.u()));
        this.z = false;
        boolean z2 = this.A == e.RV_STATE_READY_TO_SHOW;
        StringBuilder sb = new StringBuilder();
        if (z2) {
            Iterator<r> it2 = this.e.c().iterator();
            while (it2.hasNext()) {
                r next = it2.next();
                if (next.y()) {
                    sb.append(next.c() + ";");
                }
            }
        }
        ac acVar = ac.RV_INSTANCE_CLOSED;
        StringBuilder sb2 = new StringBuilder("otherRVAvailable = ");
        if (sb.length() > 0) {
            str = C5436HISPj7KHQ7.R7N8DF4OVS(sb, "true|");
        } else {
            str = PdfBoolean.FALSE;
        }
        sb2.append(str);
        rVar.b(acVar, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb2.toString()}});
        if (rVar.equals(this.e.f())) {
            this.e.a((r) null);
            if (this.A != e.RV_STATE_READY_TO_SHOW) {
                b(false);
            }
        }
    }

    public void a() {
        a(e.RV_STATE_NOT_LOADED);
        a(false, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_EXPIRED_ADS)}, new Object[]{"reason", "loaded ads are expired"}}));
        a(0);
    }

    /* access modifiers changed from: private */
    public void d(String str) {
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "LWSProgRvManager: " + str, 0);
    }

    public void a(int i2, String str, int i3, String str2, long j2) {
        String str3 = "Auction failed (error " + i2 + " - " + str + ")";
        d(str3);
        IronSourceUtils.sendAutomationLog("RV: " + str3);
        this.q = i3;
        this.p = str2;
        this.k = null;
        if (this.n) {
            d("Moving to fallback waterfall");
            k();
        }
        if (TextUtils.isEmpty(str)) {
            a(ac.RV_AUCTION_FAILED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}}));
        } else {
            a(ac.RV_AUCTION_FAILED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}}));
        }
        i();
    }

    private void a(long j2) {
        if (this.u.a()) {
            d("all smashes are capped");
            a(ac.TROUBLESHOOTING_RV_LOAD_FAILED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 80001}, new Object[]{"reason", "all smashes are capped"}}));
        } else {
            a(IronSource.AD_UNIT.REWARDED_VIDEO);
            if (this.m) {
                if (!this.g.isEmpty()) {
                    this.i.a(this.g);
                    this.g.clear();
                }
                new Timer().schedule(new b(), j2);
                return;
            }
            d("auction fallback flow starting");
            k();
            if (this.e.c().isEmpty()) {
                d("loadSmashes -  waterfall is empty");
                a(ac.TROUBLESHOOTING_RV_LOAD_FAILED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 80004}, new Object[]{"reason", "waterfall is empty"}}));
            } else {
                b(ac.RV_BUSINESS_MEDIATION_LOAD);
                i();
                return;
            }
        }
        h();
    }

    public boolean d() {
        if ((!this.s || IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) && this.A == e.RV_STATE_READY_TO_SHOW && !this.z) {
            Iterator<r> it2 = this.e.c().iterator();
            while (it2.hasNext()) {
                if (it2.next().A()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void a(Activity activity, Placement placement) {
        synchronized (this.D) {
            if (placement == null) {
                try {
                    a("showRewardedVideo error: empty default placement");
                    IronSourceError ironSourceError = new IronSourceError(IronSourceError.ERROR_RV_EMPTY_DEFAULT_PLACEMENT, "showRewardedVideo error: empty default placement");
                    fr a2 = fr.a();
                    hl hlVar = this.e;
                    a2.a(ironSourceError, hlVar.a(hlVar.d()));
                    a(ac.RV_CALLBACK_SHOW_FAILED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_EMPTY_DEFAULT_PLACEMENT)}, new Object[]{"reason", "showRewardedVideo error: empty default placement"}}), false, true);
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            } else {
                this.w = placement.getPlacementName();
                b("showRewardedVideo(" + placement + ")");
                r rVar = null;
                b(ac.RV_API_SHOW_CALLED, activity != null ? wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW}}) : null);
                if (this.z) {
                    a("showRewardedVideo error: can't show ad while an ad is already showing");
                    IronSourceError ironSourceError2 = new IronSourceError(IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW, "showRewardedVideo error: can't show ad while an ad is already showing");
                    fr a3 = fr.a();
                    hl hlVar2 = this.e;
                    a3.a(ironSourceError2, hlVar2.a(hlVar2.d()));
                    b(ac.RV_CALLBACK_SHOW_FAILED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW)}, new Object[]{"reason", "showRewardedVideo error: can't show ad while an ad is already showing"}}));
                } else if (this.A != e.RV_STATE_READY_TO_SHOW) {
                    a("showRewardedVideo error: show called while no ads are available");
                    IronSourceError ironSourceError3 = new IronSourceError(IronSourceError.ERROR_RV_SHOW_CALLED_WRONG_STATE, "showRewardedVideo error: show called while no ads are available");
                    fr a4 = fr.a();
                    hl hlVar3 = this.e;
                    a4.a(ironSourceError3, hlVar3.a(hlVar3.d()));
                    b(ac.RV_CALLBACK_SHOW_FAILED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_SHOW_CALLED_WRONG_STATE)}, new Object[]{"reason", "showRewardedVideo error: show called while no ads are available"}}));
                } else if (this.H.b(ContextProvider.getInstance().getApplicationContext(), placement, IronSource.AD_UNIT.REWARDED_VIDEO)) {
                    String str = "showRewardedVideo error: placement " + this.w + " is capped";
                    a(str);
                    IronSourceError ironSourceError4 = new IronSourceError(IronSourceError.ERROR_PLACEMENT_CAPPED, str);
                    fr a5 = fr.a();
                    hl hlVar4 = this.e;
                    a5.a(ironSourceError4, hlVar4.a(hlVar4.d()));
                    b(ac.RV_CALLBACK_SHOW_FAILED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_PLACEMENT_CAPPED)}, new Object[]{"reason", str}}));
                } else {
                    StringBuffer stringBuffer = new StringBuffer();
                    Iterator<r> it2 = this.e.c().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        r next = it2.next();
                        if (next.A()) {
                            this.z = true;
                            next.b(true);
                            a(e.RV_STATE_NOT_LOADED);
                            rVar = next;
                            break;
                        }
                        if (next.e() != null) {
                            stringBuffer.append(next.c() + ":" + next.e() + ",");
                        }
                        next.b(false);
                    }
                    if (rVar == null) {
                        d("showRewardedVideo(): No ads to show");
                        fr a6 = fr.a();
                        IronSourceError buildNoAdsToShowError = ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
                        hl hlVar5 = this.e;
                        a6.a(buildNoAdsToShowError, hlVar5.a(hlVar5.d()));
                        HashMap hashMap = new HashMap();
                        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW));
                        hashMap.put("reason", "showRewardedVideo(): No ads to show");
                        if (stringBuffer.length() != 0) {
                            hashMap.put(IronSourceConstants.EVENTS_EXT1, stringBuffer.toString());
                        }
                        b(ac.RV_CALLBACK_SHOW_FAILED, (Map<String, Object>) hashMap);
                        this.l.b();
                        return;
                    }
                    c(rVar, placement);
                }
            }
        }
    }

    private void a(ac acVar) {
        a(acVar, (Map<String, Object>) null, true, true);
    }

    private void a(ac acVar, Map<String, Object> map) {
        a(acVar, map, false, true);
    }

    public void b(r rVar, Placement placement) {
        a(rVar, "onRewardedVideoAdClicked");
        fr.a().a(placement, this.e.a(rVar.u()));
    }

    private void a(ac acVar, Map<String, Object> map, boolean z2, boolean z3) {
        HashMap OooO0oo = C3038OoooO.OooO0oo(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        OooO0oo.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 2);
        if (z3 && !TextUtils.isEmpty(this.e.d())) {
            OooO0oo.put("auctionId", this.e.d());
        }
        JSONObject jSONObject = this.k;
        if (jSONObject != null && jSONObject.length() > 0) {
            OooO0oo.put("genericParams", this.k);
        }
        if (z2 && !TextUtils.isEmpty(this.w)) {
            OooO0oo.put("placement", this.w);
        }
        if (c(acVar)) {
            ds.i().a((Map<String, Object>) OooO0oo, this.q, this.p);
        }
        OooO0oo.put("sessionDepth", Integer.valueOf(this.v));
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    OooO0oo.putAll(map);
                }
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                logger.log(ironSourceTag, "LWSProgRvManager: RV sendMediationEvent " + Log.getStackTraceString(e2), 3);
            }
        }
        ds.i().a(new zb(acVar, new JSONObject(OooO0oo)));
    }

    private void b(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 0);
    }

    /* access modifiers changed from: private */
    public void b(Map<String, Object> map, List<String> list, StringBuilder sb, List<y7> list2) {
        for (r next : this.t.values()) {
            if (!this.u.b(next) && this.e.b(next)) {
                if (next.p()) {
                    list2.add(new y7(next.g(), next.c(), (AdData) null, next, (z7) null, (NetworkSettings) null));
                } else {
                    list.add(next.c());
                    sb.append(next.g() + next.c() + ",");
                }
            }
        }
    }

    private void b(boolean z2) {
        a(z2, (Map<String, Object>) null);
    }

    public void a(IronSourceError ironSourceError, r rVar) {
        m5 m5Var;
        if (this.m && (m5Var = this.f.get(rVar.c())) != null) {
            hl hlVar = this.e;
            hlVar.a(hlVar.d(), m5Var.a(this.w), m5Var.d());
        }
        a(rVar, "onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        this.z = false;
        b(ac.RV_CALLBACK_SHOW_FAILED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{"reason", ironSourceError.getErrorMessage()}}));
        fr.a().a(ironSourceError, this.e.a(rVar.u()));
        this.g.put(rVar.c(), h.a.ISAuctionPerformanceFailedToShow);
        if (this.A != e.RV_STATE_READY_TO_SHOW) {
            b(false);
        }
        this.l.b();
    }

    /* access modifiers changed from: private */
    public void a(NetworkSettings networkSettings, bs bsVar, String str, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        String providerInstanceName = networkSettings.getProviderInstanceName();
        String name = Thread.currentThread().getName();
        ironLog.verbose("Start initializing provider " + providerInstanceName + " on thread " + name);
        NetworkSettings networkSettings2 = networkSettings;
        AbstractAdapter a2 = c.b().a(networkSettings, networkSettings.getRewardedVideoSettings(), false);
        if (a2 != null) {
            r rVar = new r(str, str2, networkSettings, this, bsVar.h(), a2, this.v);
            this.t.put(rVar.c(), rVar);
        }
        String providerInstanceName2 = networkSettings.getProviderInstanceName();
        String name2 = Thread.currentThread().getName();
        ironLog.verbose("Done initializing provider " + providerInstanceName2 + " on thread " + name2);
    }

    private void a(e eVar) {
        d("current state=" + this.A + ", new state=" + eVar);
        this.A = eVar;
    }

    public void a(r rVar) {
        a(rVar, "onRewardedVideoAdStarted");
        fr.a().c();
    }

    public void a(r rVar, Placement placement) {
        a(rVar, "onRewardedVideoAdRewarded");
        fr.a().b(placement, this.e.a(rVar.u()));
    }

    private void a(r rVar, String str) {
        String str2 = rVar.c() + " : " + str;
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "LWSProgRvManager: " + str2, 0);
    }

    private void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 3);
    }

    private void a(List<NetworkSettings> list, bs bsVar, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings aVar : list) {
            arrayList.add(new a(aVar, bsVar, str, str2));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(bsVar.f(), bsVar.o(), arrayList);
    }

    public void a(List<m5> list, String str, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i2, long j2, int i3, String str2) {
        d("makeAuction(): success");
        this.h = m5Var;
        this.q = i2;
        this.k = jSONObject;
        this.p = "";
        if (!TextUtils.isEmpty(str2)) {
            a(ac.TROUBLESHOOTING_AUCTION_SUCCESSFUL_RECOVERY_ERROR, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i3)}, new Object[]{"reason", str2}}));
        }
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        a(jSONObject2, ad_unit);
        if (this.f4964b.a(ad_unit)) {
            a(ac.RV_AD_UNIT_CAPPED, wk.a(new Object[][]{new Object[]{"auctionId", str}}));
            h();
            return;
        }
        a(list, str, this.k);
        a(ac.RV_AUCTION_SUCCESS, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}}));
        i();
    }

    private void a(List<m5> list, String str, JSONObject jSONObject) {
        this.f.clear();
        this.g.clear();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        StringBuilder sb = new StringBuilder();
        for (m5 next : list) {
            sb.append(a(next) + ",");
            r rVar = this.t.get(next.c());
            if (rVar != null) {
                AbstractAdapter a2 = c.b().a(rVar.f4994b.h());
                if (a2 != null) {
                    r rVar2 = new r(rVar, this, a2, this.v, str, jSONObject, this.q, this.p);
                    rVar2.a(true);
                    copyOnWriteArrayList.add(rVar2);
                    this.f.put(rVar2.c(), next);
                    this.g.put(next.c(), h.a.ISAuctionPerformanceDidntAttemptToLoad);
                }
            } else {
                d("updateWaterfall() - could not find matching smash for auction response item " + next.c());
            }
        }
        this.e.a(copyOnWriteArrayList, str);
        if (this.e.a()) {
            ac acVar = ac.TROUBLESHOOTING_RV_WATERFALL_OVERHEAD;
            a(acVar, wk.a(new Object[][]{new Object[]{"reason", "waterfalls hold too many with size=" + this.e.e()}}));
        }
        d("updateWaterfall() - next waterfall is " + sb.toString());
        if (sb.length() == 0) {
            d("Updated waterfall is empty");
        }
        a(ac.RV_AUCTION_RESPONSE_WATERFALL, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb.toString()}}));
    }

    /* access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, String str) {
        if (map.keySet().size() == 0 && list.size() == 0) {
            c(ac.RV_AUCTION_FAILED, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1005}, new Object[]{IronSourceConstants.EVENTS_DURATION, 0}}));
            d("makeAuction() failed - No candidates available for auctioning");
            h();
            return;
        }
        d(C0810OooO0o.OooO0o("makeAuction() - request waterfall is: ", str));
        b(ac.RV_BUSINESS_MEDIATION_LOAD);
        b(ac.RV_AUCTION_REQUEST);
        c(ac.RV_AUCTION_REQUEST_WATERFALL, wk.a(new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, str.toString()}}));
        this.j.a(ContextProvider.getInstance().getApplicationContext(), map, list, this.i, this.v, this.c);
    }

    /* access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb, List<y7> list2) {
        if (list2.isEmpty()) {
            a(map, list, sb.toString());
            return;
        }
        b8 b8Var = new b8();
        d dVar = new d(map, sb, list);
        b(ac.RV_COLLECT_TOKENS);
        b8Var.a(list2, (b8.b) dVar, this.F, TimeUnit.MILLISECONDS);
    }

    public void a(boolean z2) {
        if (this.s) {
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            logger.log(ironSourceTag, "Network Availability Changed To: " + z2, 0);
            if (c(z2)) {
                b(z2);
            }
        }
    }

    private void a(boolean z2, Map<String, Object> map) {
        synchronized (this.D) {
            try {
                Boolean bool = this.C;
                if (bool != null) {
                    if (bool.booleanValue() != z2) {
                    }
                }
                this.C = Boolean.valueOf(z2);
                long time = new Date().getTime() - this.B;
                this.B = new Date().getTime();
                if (map == null) {
                    map = new HashMap<>();
                }
                map.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(time));
                a(z2 ? ac.RV_CALLBACK_AVAILABILITY_TRUE : ac.RV_CALLBACK_AVAILABILITY_FALSE, map);
                fr a2 = fr.a();
                hl hlVar = this.e;
                a2.a(z2, hlVar.a(hlVar.d()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
