package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.ag;
import com.ironsource.d9;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.events.ISErrorListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class u7 implements zf {
    private int[] A;
    /* access modifiers changed from: private */
    public int[] B;
    private int[] C;
    private Map<String, String> D = new HashMap();
    /* access modifiers changed from: private */
    public Map<String, String> E = new HashMap();
    private String F = "";
    int G;
    String H;
    String I;
    Set<Integer> J;
    /* access modifiers changed from: private */
    public cc K;
    private IronSourceSegment L;
    private rt M;
    /* access modifiers changed from: private */
    public ISErrorListener N;
    private final Object O = new Object();
    final int a = 1;

    /* renamed from: b  reason: collision with root package name */
    final int f5269b = 100;
    final int c = 5000;
    final int d = 90000;
    final int e = 1024;
    final int f = 5;
    final String g = "supersonic_sdk.db";
    final String h = IronSourceConstants.EVENTS_PROVIDER;
    final String i = "placement";
    private final String j = ne.N0;
    private final String k = ne.Y0;
    private boolean l;
    /* access modifiers changed from: private */
    public boolean m = false;
    private boolean n = false;
    private int o = -1;
    /* access modifiers changed from: private */
    public fa p;
    private e q;
    /* access modifiers changed from: private */
    public ArrayList<zb> r;
    private boolean s = true;
    /* access modifiers changed from: private */
    public int t;
    /* access modifiers changed from: private */
    public fi u;
    /* access modifiers changed from: private */
    public Context v;
    private int w = 100;
    private int x = 5000;
    private int y = 1;
    private int[] z;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            u7.this.a();
        }
    }

    public class b implements Runnable {
        final /* synthetic */ zb a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSource.AD_UNIT f5270b;

        public b(zb zbVar, IronSource.AD_UNIT ad_unit) {
            this.a = zbVar;
            this.f5270b = ad_unit;
        }

        public void run() {
            this.a.a("eventSessionId", u7.this.u.b());
            this.a.a("essn", Integer.valueOf(u7.this.u.c()));
            String connectionType = IronSourceUtils.getConnectionType(u7.this.v);
            if (u7.this.g(this.a)) {
                this.a.a(d9.i.t, connectionType);
            }
            if (u7.this.a(connectionType, this.a)) {
                zb zbVar = this.a;
                zbVar.a(u7.this.b(zbVar));
            }
            String d = a9.d(u7.this.v);
            if (d != null) {
                this.a.a(d9.i.u, d);
            }
            int a2 = u7.this.a(this.a.c(), this.f5270b);
            if (a2 != e.NOT_SUPPORTED.a()) {
                this.a.a("adUnit", Integer.valueOf(a2));
            }
            u7.this.a(this.a, "reason");
            u7.this.a(this.a, IronSourceConstants.EVENTS_EXT1);
            if (!u7.this.E.isEmpty()) {
                for (Map.Entry entry : u7.this.E.entrySet()) {
                    if (!(this.a.b().has((String) entry.getKey()) || entry.getKey() == "eventId" || entry.getKey() == "timestamp")) {
                        this.a.a((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            if (u7.this.i(this.a)) {
                if (u7.this.h(this.a) && !u7.this.e(this.a)) {
                    this.a.a("sessionDepth", Integer.valueOf(u7.this.c(this.a)));
                }
                if (u7.this.j(this.a)) {
                    u7.this.f(this.a);
                }
                long a3 = u7.this.u.a();
                if (a3 > 0) {
                    this.a.a("firstSessionTimestamp", Long.valueOf(a3));
                }
                IronLog.EVENT.verbose(this.a.toString());
                u7.this.r.add(this.a);
                u7.d(u7.this);
            }
            u7 u7Var = u7.this;
            boolean a4 = u7Var.a(u7Var.B) ? u7.this.a(this.a.c(), u7.this.B) : u7.this.d(this.a);
            if (!u7.this.m && a4) {
                boolean unused = u7.this.m = true;
            }
            if (u7.this.p == null) {
                return;
            }
            if (u7.this.g()) {
                u7.this.f();
                return;
            }
            u7 u7Var2 = u7.this;
            if (u7Var2.b((ArrayList<zb>) u7Var2.r) || a4) {
                u7.this.a();
            }
        }
    }

    public class c implements ag {
        public c() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(ag.a aVar) {
            try {
                if (aVar.c()) {
                    int unused = u7.this.t = u7.this.p.a(u7.this.I).size() + u7.this.r.size();
                } else {
                    IronLog.INTERNAL.error("Failed to send events. Saving them back to storage.");
                    u7.this.a((ArrayList<zb>) u7.this.a(aVar.b(), aVar.a()));
                }
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                if (u7.this.N != null) {
                    u7.this.N.onError(new IllegalStateException("Error on sending data ", e));
                }
            }
            a(aVar.b());
        }

        public synchronized void a(ag.a aVar) {
            u7.this.K.a(new Wja3o2vx62(1, this, aVar));
        }

        public void a(ArrayList<zb> arrayList) {
            if (arrayList != null) {
                try {
                    arrayList.clear();
                } catch (Exception e) {
                    q9.d().a((Throwable) e);
                    IronLog ironLog = IronLog.INTERNAL;
                    ironLog.error("clearData exception: " + e.getMessage());
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        public void run() {
            u7.this.f();
        }
    }

    public enum e {
        NOT_SUPPORTED(-1),
        INTERSTITIAL(2),
        REWARDED_VIDEO(3),
        NATIVE_AD(4),
        BANNER(8);
        
        private int a;

        private e(int i) {
            this.a = i;
        }

        public int a() {
            return this.a;
        }
    }

    /* access modifiers changed from: private */
    public int a(int i2, @Nullable IronSource.AD_UNIT ad_unit) {
        e eVar;
        int a2 = e.NOT_SUPPORTED.a();
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO || ((i2 >= 1000 && i2 < 2000) || (i2 >= 91000 && i2 < 92000))) {
            eVar = e.REWARDED_VIDEO;
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL || ((i2 >= 2000 && i2 < 3000) || (i2 >= 92000 && i2 < 93000))) {
            eVar = e.INTERSTITIAL;
        } else if (ad_unit == IronSource.AD_UNIT.BANNER || ((i2 >= 3000 && i2 < 4000) || (i2 >= 93000 && i2 < 94000))) {
            eVar = e.BANNER;
        } else if (ad_unit != IronSource.AD_UNIT.NATIVE_AD && ((i2 < 4000 || i2 >= 5000) && (i2 < 94000 || i2 >= 95000))) {
            return a2;
        } else {
            eVar = e.NATIVE_AD;
        }
        return eVar.a();
    }

    /* access modifiers changed from: private */
    public synchronized int b(zb zbVar) {
        return zbVar.c() + 90000;
    }

    public static /* synthetic */ int d(u7 u7Var) {
        int i2 = u7Var.t;
        u7Var.t = i2 + 1;
        return i2;
    }

    public abstract int c(zb zbVar);

    public abstract void d();

    public abstract boolean d(zb zbVar);

    public abstract String e(int i2);

    public void e() {
        this.r = new ArrayList<>();
        this.t = 0;
        this.q = hc.a(this.H, this.G);
        cc ccVar = new cc(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.I, "EventThread"));
        this.K = ccVar;
        ccVar.start();
        this.K.a();
        this.u = on.U().h();
        this.J = new HashSet();
        d();
    }

    public int f(int i2) {
        return a(i2, (IronSource.AD_UNIT) null);
    }

    public abstract void f(zb zbVar);

    public void h() {
        this.K.a(new d());
    }

    public abstract boolean j(zb zbVar);

    /* access modifiers changed from: private */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f() {
        /*
            r7 = this;
            r0 = 0
            r7.m = r0     // Catch:{ all -> 0x0071 }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x0071 }
            r1.<init>()     // Catch:{ all -> 0x0071 }
            java.lang.Object r2 = r7.O     // Catch:{ all -> 0x003c }
            monitor-enter(r2)     // Catch:{ all -> 0x003c }
            com.ironsource.fa r3 = r7.p     // Catch:{ all -> 0x003e }
            java.lang.String r4 = r7.I     // Catch:{ all -> 0x003e }
            java.util.ArrayList r3 = r3.a((java.lang.String) r4)     // Catch:{ all -> 0x003e }
            com.ironsource.fa r4 = r7.p     // Catch:{ all -> 0x003e }
            java.lang.String r5 = r7.I     // Catch:{ all -> 0x003e }
            r4.b(r5)     // Catch:{ all -> 0x003e }
            monitor-exit(r2)     // Catch:{ all -> 0x003e }
            com.ironsource.ec$c r2 = new com.ironsource.ec$c     // Catch:{ all -> 0x003c }
            com.ironsource.ec$a r4 = new com.ironsource.ec$a     // Catch:{ all -> 0x003c }
            java.util.ArrayList<com.ironsource.zb> r5 = r7.r     // Catch:{ all -> 0x003c }
            r4.<init>(r3, r5)     // Catch:{ all -> 0x003c }
            int r3 = r7.x     // Catch:{ all -> 0x003c }
            r2.<init>(r4, r3)     // Catch:{ all -> 0x003c }
            com.ironsource.fa r3 = r7.p     // Catch:{ all -> 0x003c }
            java.util.List r4 = r2.a()     // Catch:{ all -> 0x003c }
            java.lang.String r5 = r7.I     // Catch:{ all -> 0x003c }
            r3.a((java.util.List<com.ironsource.zb>) r4, (java.lang.String) r5)     // Catch:{ all -> 0x003c }
            java.util.List r2 = r2.b()     // Catch:{ all -> 0x003c }
            r1.addAll(r2)     // Catch:{ all -> 0x003c }
            goto L_0x007c
        L_0x003c:
            r2 = move-exception
            goto L_0x0041
        L_0x003e:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x003e }
            throw r3     // Catch:{ all -> 0x003c }
        L_0x0041:
            com.ironsource.q9 r3 = com.ironsource.q9.d()     // Catch:{ all -> 0x0071 }
            r3.a((java.lang.Throwable) r2)     // Catch:{ all -> 0x0071 }
            com.ironsource.mediationsdk.logger.IronLog r3 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch:{ all -> 0x0071 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0071 }
            r4.<init>()     // Catch:{ all -> 0x0071 }
            java.lang.String r5 = "CombinedEventList exception: "
            r4.append(r5)     // Catch:{ all -> 0x0071 }
            java.lang.String r5 = r2.getMessage()     // Catch:{ all -> 0x0071 }
            r4.append(r5)     // Catch:{ all -> 0x0071 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0071 }
            r3.error(r4)     // Catch:{ all -> 0x0071 }
            com.ironsource.mediationsdk.events.ISErrorListener r3 = r7.N     // Catch:{ all -> 0x0071 }
            if (r3 == 0) goto L_0x0074
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0071 }
            java.lang.String r5 = "Combined event exception: "
            r4.<init>(r5, r2)     // Catch:{ all -> 0x0071 }
            r3.onError(r4)     // Catch:{ all -> 0x0071 }
            goto L_0x0074
        L_0x0071:
            r0 = move-exception
            goto L_0x0190
        L_0x0074:
            r1.clear()     // Catch:{ all -> 0x0071 }
            java.util.ArrayList<com.ironsource.zb> r2 = r7.r     // Catch:{ all -> 0x0071 }
            r1.addAll(r2)     // Catch:{ all -> 0x0071 }
        L_0x007c:
            int r2 = r1.size()     // Catch:{ all -> 0x0071 }
            if (r2 <= 0) goto L_0x01ae
            java.util.ArrayList<com.ironsource.zb> r2 = r7.r     // Catch:{ all -> 0x0071 }
            r2.clear()     // Catch:{ all -> 0x0071 }
            r7.t = r0     // Catch:{ all -> 0x0071 }
            com.ironsource.ke r2 = com.ironsource.ke.a()     // Catch:{ all -> 0x0071 }
            org.json.JSONObject r2 = r2.b()     // Catch:{ all -> 0x0071 }
            r7.a((org.json.JSONObject) r2)     // Catch:{ all -> 0x00a4 }
            java.lang.String r3 = r7.b()     // Catch:{ all -> 0x00a4 }
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x00a4 }
            if (r4 != 0) goto L_0x00a6
            java.lang.String r4 = "abt"
            r2.put(r4, r3)     // Catch:{ all -> 0x00a4 }
            goto L_0x00a6
        L_0x00a4:
            r3 = move-exception
            goto L_0x0112
        L_0x00a6:
            com.ironsource.mediationsdk.p r3 = com.ironsource.mediationsdk.p.j()     // Catch:{ all -> 0x00a4 }
            java.lang.String r3 = r3.n()     // Catch:{ all -> 0x00a4 }
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x00a4 }
            if (r4 != 0) goto L_0x00b9
            java.lang.String r4 = "mt"
            r2.put(r4, r3)     // Catch:{ all -> 0x00a4 }
        L_0x00b9:
            java.util.Map r3 = r7.c()     // Catch:{ all -> 0x00a4 }
            boolean r4 = r3.isEmpty()     // Catch:{ all -> 0x00a4 }
            if (r4 != 0) goto L_0x00f1
            java.util.Set r3 = r3.entrySet()     // Catch:{ all -> 0x00a4 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x00a4 }
        L_0x00cb:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x00a4 }
            if (r4 == 0) goto L_0x00f1
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x00a4 }
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch:{ all -> 0x00a4 }
            java.lang.Object r5 = r4.getKey()     // Catch:{ all -> 0x00a4 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x00a4 }
            boolean r5 = r2.has(r5)     // Catch:{ all -> 0x00a4 }
            if (r5 != 0) goto L_0x00cb
            java.lang.Object r5 = r4.getKey()     // Catch:{ all -> 0x00a4 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x00a4 }
            java.lang.Object r4 = r4.getValue()     // Catch:{ all -> 0x00a4 }
            r2.put(r5, r4)     // Catch:{ all -> 0x00a4 }
            goto L_0x00cb
        L_0x00f1:
            com.ironsource.jc r3 = new com.ironsource.jc     // Catch:{ all -> 0x00a4 }
            r3.<init>()     // Catch:{ all -> 0x00a4 }
            org.json.JSONObject r3 = r3.a()     // Catch:{ all -> 0x00a4 }
            java.util.Iterator r4 = r3.keys()     // Catch:{ all -> 0x00a4 }
        L_0x00fe:
            boolean r5 = r4.hasNext()     // Catch:{ all -> 0x00a4 }
            if (r5 == 0) goto L_0x0133
            java.lang.Object r5 = r4.next()     // Catch:{ all -> 0x00a4 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x00a4 }
            java.lang.Object r6 = r3.get(r5)     // Catch:{ all -> 0x00a4 }
            r2.put(r5, r6)     // Catch:{ all -> 0x00a4 }
            goto L_0x00fe
        L_0x0112:
            com.ironsource.q9 r4 = com.ironsource.q9.d()     // Catch:{ all -> 0x0071 }
            r4.a((java.lang.Throwable) r3)     // Catch:{ all -> 0x0071 }
            com.ironsource.mediationsdk.logger.IronLog r4 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch:{ all -> 0x0071 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0071 }
            r5.<init>()     // Catch:{ all -> 0x0071 }
            java.lang.String r6 = "Exception while building the event general properties: "
            r5.append(r6)     // Catch:{ all -> 0x0071 }
            java.lang.String r3 = r3.getMessage()     // Catch:{ all -> 0x0071 }
            r5.append(r3)     // Catch:{ all -> 0x0071 }
            java.lang.String r3 = r5.toString()     // Catch:{ all -> 0x0071 }
            r4.error(r3)     // Catch:{ all -> 0x0071 }
        L_0x0133:
            com.ironsource.e r3 = r7.q     // Catch:{ all -> 0x0071 }
            java.lang.String r2 = r3.a(r1, r2)     // Catch:{ all -> 0x0071 }
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0071 }
            if (r3 == 0) goto L_0x0155
            com.ironsource.mediationsdk.logger.IronLog r0 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch:{ all -> 0x0071 }
            java.lang.String r1 = "Failed to parse events."
            r0.error(r1)     // Catch:{ all -> 0x0071 }
            com.ironsource.mediationsdk.events.ISErrorListener r0 = r7.N     // Catch:{ all -> 0x0071 }
            if (r0 == 0) goto L_0x0154
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0071 }
            java.lang.String r2 = "Event parse failed"
            r1.<init>(r2)     // Catch:{ all -> 0x0071 }
            r0.onError(r1)     // Catch:{ all -> 0x0071 }
        L_0x0154:
            return
        L_0x0155:
            boolean r3 = r7.n     // Catch:{ all -> 0x0071 }
            if (r3 == 0) goto L_0x017a
            int r3 = r7.o     // Catch:{ Exception -> 0x0164 }
            byte[] r3 = com.ironsource.fk.a(r2, r3)     // Catch:{ Exception -> 0x0164 }
            java.lang.String r2 = android.util.Base64.encodeToString(r3, r0)     // Catch:{ Exception -> 0x0164 }
            goto L_0x017a
        L_0x0164:
            r0 = move-exception
            com.ironsource.q9 r3 = com.ironsource.q9.d()     // Catch:{ all -> 0x0071 }
            r3.a((java.lang.Throwable) r0)     // Catch:{ all -> 0x0071 }
            com.ironsource.mediationsdk.events.ISErrorListener r3 = r7.N     // Catch:{ all -> 0x0071 }
            if (r3 == 0) goto L_0x017a
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0071 }
            java.lang.String r5 = "Error on compression: "
            r4.<init>(r5, r0)     // Catch:{ all -> 0x0071 }
            r3.onError(r4)     // Catch:{ all -> 0x0071 }
        L_0x017a:
            com.ironsource.kc r0 = new com.ironsource.kc     // Catch:{ all -> 0x0071 }
            com.ironsource.u7$c r3 = new com.ironsource.u7$c     // Catch:{ all -> 0x0071 }
            r3.<init>()     // Catch:{ all -> 0x0071 }
            com.ironsource.e r4 = r7.q     // Catch:{ all -> 0x0071 }
            java.lang.String r4 = r4.b()     // Catch:{ all -> 0x0071 }
            r0.<init>(r3, r2, r4, r1)     // Catch:{ all -> 0x0071 }
            com.ironsource.bv r1 = com.ironsource.bv.a     // Catch:{ all -> 0x0071 }
            r1.a(r0)     // Catch:{ all -> 0x0071 }
            goto L_0x01ae
        L_0x0190:
            com.ironsource.q9 r1 = com.ironsource.q9.d()
            r1.a((java.lang.Throwable) r0)
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Send event exception: "
            r2.<init>(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.error(r0)
        L_0x01ae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.u7.f():void");
    }

    /* access modifiers changed from: private */
    public boolean g() {
        return (this.t >= this.w || this.m) && this.l;
    }

    /* access modifiers changed from: private */
    public boolean i(zb zbVar) {
        if (zbVar == null) {
            return false;
        }
        if (a(this.z)) {
            return true ^ a(zbVar.c(), this.z);
        }
        if (a(this.A)) {
            return a(zbVar.c(), this.A);
        }
        return true;
    }

    public Map<String, String> c() {
        return this.D;
    }

    public void d(int i2) {
        this.o = i2;
    }

    public String b() {
        return this.F;
    }

    public void c(int i2) {
        if (i2 > 0) {
            this.y = i2;
        }
    }

    public void d(int[] iArr, Context context) {
        this.C = iArr;
        IronSourceUtils.saveDefaultNonConnectivityEvents(context, this.I, iArr);
    }

    public boolean g(zb zbVar) {
        return (zbVar.c() == ac.CONSENT_TRUE_CODE.b() || zbVar.c() == ac.CONSENT_FALSE_CODE.b() || zbVar.c() == ac.SET_META_DATA.b() || zbVar.c() == ac.SET_META_DATA_AFTER_INIT.b() || zbVar.c() == ac.SET_USER_ID.b()) ? false : true;
    }

    public boolean h(zb zbVar) {
        return (zbVar.c() == ac.FIRST_INSTANCE.b() || zbVar.c() == ac.FIRST_INSTANCE_RESULT.b() || zbVar.c() == ac.INIT_COMPLETE.b() || zbVar.c() == ac.SDK_INIT_FAILED.b() || zbVar.c() == ac.SDK_INIT_SUCCESS.b() || zbVar.c() == ac.USING_CACHE_FOR_INIT_EVENT.b() || zbVar.c() == ac.CONSENT_TRUE_CODE.b() || zbVar.c() == ac.CONSENT_FALSE_CODE.b() || zbVar.c() == ac.SET_META_DATA.b() || zbVar.c() == ac.SET_META_DATA_AFTER_INIT.b() || zbVar.c() == ac.SET_USER_ID.b()) ? false : true;
    }

    public void b(int i2) {
        if (i2 > 0) {
            this.w = i2;
        }
    }

    public void c(boolean z2) {
        this.l = z2;
    }

    private void b(String str) {
        e eVar = this.q;
        if (eVar == null || !eVar.c().equals(str)) {
            this.q = hc.a(str, this.G);
        }
    }

    public String a(String str, int i2) {
        return (TextUtils.isEmpty(str) || str.length() <= i2) ? str : str.substring(0, i2);
    }

    public void c(int[] iArr, Context context) {
        this.z = iArr;
        IronSourceUtils.saveDefaultOptOutEvents(context, this.I, iArr);
    }

    /* access modifiers changed from: private */
    public boolean e(zb zbVar) {
        JSONObject b2 = zbVar.b();
        if (b2 == null) {
            return false;
        }
        return b2.has("sessionDepth");
    }

    public void b(String str, Context context) {
        if (!TextUtils.isEmpty(str)) {
            e eVar = this.q;
            if (eVar != null) {
                eVar.a(str);
            }
            IronSourceUtils.saveDefaultEventsURL(context, this.I, str);
        }
    }

    /* access modifiers changed from: private */
    public ArrayList<zb> a(ArrayList<zb> arrayList, String str) {
        String a2 = a(str, 1024);
        Iterator<zb> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            it2.next().a(a2);
        }
        return arrayList;
    }

    public void b(Map<String, String> map) {
        this.E.putAll(map);
    }

    /* access modifiers changed from: private */
    public void a() {
        synchronized (this.O) {
            this.p.a((List<zb>) this.r, this.I);
            this.r.clear();
        }
    }

    public void b(boolean z2) {
        this.s = z2;
    }

    public void a(int i2) {
        if (i2 > 0) {
            this.x = i2;
        }
    }

    public void b(int[] iArr, Context context) {
        this.B = iArr;
        IronSourceUtils.saveDefaultTriggerEvents(context, this.I, iArr);
    }

    public synchronized void a(Context context, IronSourceSegment ironSourceSegment) {
        String defaultEventsFormatterType = IronSourceUtils.getDefaultEventsFormatterType(context, this.I, this.H);
        this.H = defaultEventsFormatterType;
        b(defaultEventsFormatterType);
        this.q.a(IronSourceUtils.getDefaultEventsURL(context, this.I, (String) null));
        this.p = fa.a(context, "supersonic_sdk.db", 5);
        this.K.a(new a());
        this.z = IronSourceUtils.getDefaultOptOutEvents(context, this.I);
        this.A = IronSourceUtils.getDefaultOptInEvents(context, this.I);
        this.B = IronSourceUtils.getDefaultTriggerEvents(context, this.I);
        this.C = IronSourceUtils.getDefaultNonConnectivityEvents(context, this.I);
        this.L = ironSourceSegment;
        this.v = context;
    }

    /* access modifiers changed from: private */
    public boolean b(ArrayList<zb> arrayList) {
        return arrayList != null && arrayList.size() >= this.y;
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.L = ironSourceSegment;
    }

    public void a(ISErrorListener iSErrorListener) {
        this.N = iSErrorListener;
    }

    public synchronized void a(rt rtVar) {
        this.M = rtVar;
    }

    public synchronized void a(zb zbVar) {
        a(zbVar, (IronSource.AD_UNIT) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0018, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(com.ironsource.zb r3, @org.jetbrains.annotations.Nullable com.ironsource.mediationsdk.IronSource.AD_UNIT r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r3 == 0) goto L_0x0017
            boolean r0 = r2.s     // Catch:{ all -> 0x0014 }
            if (r0 != 0) goto L_0x0008
            goto L_0x0017
        L_0x0008:
            com.ironsource.cc r0 = r2.K     // Catch:{ all -> 0x0014 }
            com.ironsource.u7$b r1 = new com.ironsource.u7$b     // Catch:{ all -> 0x0014 }
            r1.<init>(r3, r4)     // Catch:{ all -> 0x0014 }
            r0.a(r1)     // Catch:{ all -> 0x0014 }
            monitor-exit(r2)
            return
        L_0x0014:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        L_0x0017:
            monitor-exit(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.u7.a(com.ironsource.zb, com.ironsource.mediationsdk.IronSource$AD_UNIT):void");
    }

    /* access modifiers changed from: private */
    public void a(zb zbVar, String str) {
        a(zbVar, str, 1024);
    }

    private void a(zb zbVar, String str, int i2) {
        JSONObject b2 = zbVar.b();
        if (b2 != null && b2.has(str)) {
            try {
                zbVar.a(str, a(b2.optString(str, (String) null), i2));
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }
    }

    public void a(Runnable runnable) {
        this.K.a(runnable);
    }

    public void a(String str) {
        this.F = str;
    }

    public void a(String str, Context context) {
        if (!TextUtils.isEmpty(str)) {
            this.H = str;
            IronSourceUtils.saveDefaultEventsFormatterType(context, this.I, str);
            b(str);
        }
    }

    public void a(ArrayList<zb> arrayList) {
        if (arrayList != null) {
            synchronized (this.O) {
                this.p.a((List<zb>) arrayList, this.I);
                this.t = this.p.a(this.I).size() + this.r.size();
            }
        }
    }

    public void a(Map<String, String> map) {
        this.D.putAll(map);
    }

    public void a(Map<String, Object> map, int i2, String str) {
        map.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(i2));
        if (!TextUtils.isEmpty(str)) {
            map.put(IronSourceConstants.AUCTION_FALLBACK, str);
        }
    }

    private void a(JSONObject jSONObject) {
        try {
            IronSourceSegment ironSourceSegment = this.L;
            if (ironSourceSegment != null) {
                if (ironSourceSegment.getAge() > 0) {
                    jSONObject.put(IronSourceSegment.AGE, this.L.getAge());
                }
                if (!TextUtils.isEmpty(this.L.getGender())) {
                    jSONObject.put("gen", this.L.getGender());
                }
                if (this.L.getLevel() > 0) {
                    jSONObject.put("lvl", this.L.getLevel());
                }
                if (this.L.getIsPaying() != null) {
                    jSONObject.put("pay", this.L.getIsPaying().get());
                }
                if (this.L.getIapt() > 0.0d) {
                    jSONObject.put("iapt", this.L.getIapt());
                }
                if (this.L.getUcd() > 0) {
                    jSONObject.put("ucd", this.L.getUcd());
                }
            }
            rt rtVar = this.M;
            if (rtVar != null) {
                String b2 = rtVar.b();
                if (!TextUtils.isEmpty(b2)) {
                    jSONObject.put("segmentId", b2);
                }
                JSONObject a2 = this.M.a();
                Iterator<String> keys = a2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject.put(next, a2.get(next));
                }
            }
        } catch (JSONException e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public void a(boolean z2) {
        this.n = z2;
    }

    public void a(int[] iArr, Context context) {
        this.A = iArr;
        IronSourceUtils.saveDefaultOptInEvents(context, this.I, iArr);
    }

    /* access modifiers changed from: private */
    public boolean a(int i2, int[] iArr) {
        if (!a(iArr)) {
            return false;
        }
        for (int i3 : iArr) {
            if (i2 == i3) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0030, code lost:
        return a(r1.C) ? a(r3.c(), r1.C) : r1.J.contains(java.lang.Integer.valueOf(r3.c()));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean a(java.lang.String r2, com.ironsource.zb r3) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "none"
            boolean r2 = r2.equalsIgnoreCase(r0)     // Catch:{ all -> 0x001f }
            if (r2 != 0) goto L_0x000c
            monitor-exit(r1)
            r2 = 0
            return r2
        L_0x000c:
            int[] r2 = r1.C     // Catch:{ all -> 0x001f }
            boolean r2 = r1.a((int[]) r2)     // Catch:{ all -> 0x001f }
            if (r2 == 0) goto L_0x0021
            int r2 = r3.c()     // Catch:{ all -> 0x001f }
            int[] r3 = r1.C     // Catch:{ all -> 0x001f }
            boolean r2 = r1.a((int) r2, (int[]) r3)     // Catch:{ all -> 0x001f }
            goto L_0x002f
        L_0x001f:
            r2 = move-exception
            goto L_0x0031
        L_0x0021:
            java.util.Set<java.lang.Integer> r2 = r1.J     // Catch:{ all -> 0x001f }
            int r3 = r3.c()     // Catch:{ all -> 0x001f }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x001f }
            boolean r2 = r2.contains(r3)     // Catch:{ all -> 0x001f }
        L_0x002f:
            monitor-exit(r1)
            return r2
        L_0x0031:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.u7.a(java.lang.String, com.ironsource.zb):boolean");
    }

    /* access modifiers changed from: private */
    public boolean a(int[] iArr) {
        return iArr != null && iArr.length > 0;
    }
}
