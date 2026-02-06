package com.ironsource.mediationsdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.TextUtils;
import com.ironsource.ac;
import com.ironsource.d4;
import com.ironsource.dt;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.er;
import com.ironsource.et;
import com.ironsource.fp;
import com.ironsource.gr;
import com.ironsource.hk;
import com.ironsource.j4;
import com.ironsource.jf;
import com.ironsource.ke;
import com.ironsource.kq;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.on;
import com.ironsource.op;
import com.ironsource.pn;
import com.ironsource.q9;
import com.ironsource.qt;
import com.ironsource.rt;
import com.ironsource.tt;
import com.ironsource.xa;
import com.ironsource.z3;
import com.ironsource.zb;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import org.json.JSONObject;

class s implements fp {
    private static s A;
    /* access modifiers changed from: private */
    public tt a;

    /* renamed from: b  reason: collision with root package name */
    private int f4977b = e.f;
    /* access modifiers changed from: private */
    public jf c = on.U().v();
    private final String d = "appKey";
    private final String e = getClass().getSimpleName();
    /* access modifiers changed from: private */
    public int f = 1;
    /* access modifiers changed from: private */
    public int g = 0;
    /* access modifiers changed from: private */
    public int h = 62;
    /* access modifiers changed from: private */
    public int i = 12;
    /* access modifiers changed from: private */
    public int j = 5;
    /* access modifiers changed from: private */
    public boolean k = false;
    /* access modifiers changed from: private */
    public boolean l = false;
    /* access modifiers changed from: private */
    public Handler m = IronSourceThreadManager.INSTANCE.getInitHandler();
    private boolean n = false;
    private AtomicBoolean o = new AtomicBoolean(true);
    private NetworkStateReceiver p;
    /* access modifiers changed from: private */
    public CountDownTimer q;
    /* access modifiers changed from: private */
    public List<op> r = new ArrayList();
    /* access modifiers changed from: private */
    public String s = "";
    /* access modifiers changed from: private */
    public String t;
    /* access modifiers changed from: private */
    public qt u;
    /* access modifiers changed from: private */
    public SegmentListener v;
    /* access modifiers changed from: private */
    public boolean w = false;
    /* access modifiers changed from: private */
    public long x;
    /* access modifiers changed from: private */
    public hk y = new hk();
    private f z = new a();

    public class a extends f {
        public a() {
            super();
        }

        public void run() {
            rt j;
            try {
                p j2 = p.j();
                if (!TextUtils.isEmpty(s.this.s)) {
                    ke.a().a("userId", s.this.s);
                }
                if (!TextUtils.isEmpty(s.this.t)) {
                    ke.a().a("appKey", s.this.t);
                }
                s.this.y.i(s.this.s);
                long unused = s.this.x = new Date().getTime();
                er.c().a();
                qt unused2 = s.this.u = j2.b(ContextProvider.getInstance().getApplicationContext(), s.this.s, this.c);
                if (s.this.u != null) {
                    s.this.m.removeCallbacks(this);
                    if (s.this.u.p()) {
                        s.this.b(d.INITIATED);
                        new pn().a(s.this.u.c().b().e().b(), j2.z());
                        j4 f = s.this.u.c().b().f();
                        if (f != null) {
                            xa xaVar = xa.a;
                            xaVar.c(f.g());
                            xaVar.a(f.f());
                            xaVar.a(f.j());
                            IronSourceThreadManager.INSTANCE.setUseSharedExecutorService(f.h());
                            s.this.c.a(f);
                        }
                        s.this.a(ContextProvider.getInstance().getApplicationContext(), s.this.u);
                        j2.a(new Date().getTime() - s.this.x, s.this.u.h());
                        if (f != null && f.e()) {
                            new gr(on.U().z(), new C6368HISPj7KHQ7(18), on.U(), IronSourceThreadManager.INSTANCE.getThreadPoolExecutor()).c(ContextProvider.getInstance().getApplicationContext());
                        }
                        tt unused3 = s.this.a = new tt();
                        s.this.a.a(s.this.c);
                        if (s.this.u.c().b().g() && ContextProvider.getInstance().getApplicationContext() != null) {
                            IntegrationHelper.validateIntegration(ContextProvider.getInstance().getApplicationContext());
                        }
                        List<IronSource.AD_UNIT> g = s.this.u.g();
                        for (op a : s.this.r) {
                            a.a(g, s.this.h(), s.this.u.c());
                        }
                        new kq.a().a();
                        if (!(s.this.v == null || (j = s.this.u.c().b().j()) == null || TextUtils.isEmpty(j.c()))) {
                            s.this.v.onSegmentReceived(j.c());
                        }
                        d4 d = s.this.u.c().b().d();
                        if (d.f()) {
                            q9.d().a(d.b(), d.d(), d.c(), d.e(), IronSourceUtils.getSessionId(), d.a(), d.g());
                        }
                    } else if (!s.this.l) {
                        s.this.b(d.INIT_FAILED);
                        boolean unused4 = s.this.l = true;
                        for (op d2 : s.this.r) {
                            d2.d("serverResponseIsNotValid");
                        }
                    }
                } else {
                    if (s.this.g == 3) {
                        boolean unused5 = s.this.w = true;
                        for (op a2 : s.this.r) {
                            a2.a();
                        }
                    }
                    if (this.a && s.this.g < s.this.h) {
                        boolean unused6 = s.this.k = true;
                        s.this.m.postDelayed(this, (long) (s.this.f * 1000));
                        if (s.this.g < s.this.i) {
                            s.a(s.this, 2);
                        }
                    }
                    if ((!this.a || s.this.g == s.this.j) && !s.this.l) {
                        boolean unused7 = s.this.l = true;
                        if (TextUtils.isEmpty(this.f4980b)) {
                            this.f4980b = "noServerResponse";
                        }
                        for (op d3 : s.this.r) {
                            d3.d(this.f4980b);
                        }
                        s.this.b(d.INIT_FAILED);
                        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No server response", 1);
                    }
                    s.f(s.this);
                }
                s.this.e();
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
            }
        }
    }

    public class b implements Runnable {

        public class a extends CountDownTimer {
            public a(long j, long j2) {
                super(j, j2);
            }

            public void onFinish() {
                if (!s.this.l) {
                    boolean unused = s.this.l = true;
                    for (op d : s.this.r) {
                        d.d("noInternetConnection");
                    }
                    IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Mediation availability false reason: No internet connection", 1);
                }
            }

            public void onTick(long j) {
                if (j <= 45000) {
                    boolean unused = s.this.w = true;
                    for (op a2 : s.this.r) {
                        a2.a();
                    }
                }
            }
        }

        public b() {
        }

        public void run() {
            CountDownTimer unused = s.this.q = new a(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, MBInterstitialActivity.WEB_LOAD_TIME).start();
        }
    }

    public static /* synthetic */ class c {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.ironsource.mediationsdk.s$d[] r0 = com.ironsource.mediationsdk.s.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.ironsource.mediationsdk.s$d r1 = com.ironsource.mediationsdk.s.d.INIT_IN_PROGRESS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.ironsource.mediationsdk.s$d r1 = com.ironsource.mediationsdk.s.d.INIT_FAILED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.ironsource.mediationsdk.s$d r1 = com.ironsource.mediationsdk.s.d.INITIATED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.s.c.<clinit>():void");
        }
    }

    public enum d {
        NOT_INIT,
        INIT_IN_PROGRESS,
        INIT_FAILED,
        INITIATED
    }

    public static class e {
        public static int a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static int f4979b = 1;
        public static int c = 2;
        public static int d = 3;
        public static int e = 4;
        public static int f = 5;
    }

    public abstract class f implements Runnable {
        boolean a = true;

        /* renamed from: b  reason: collision with root package name */
        String f4980b;
        protected p.c c = new a();

        public class a implements p.c {
            public a() {
            }

            public void a(String str) {
                f fVar = f.this;
                fVar.a = false;
                fVar.f4980b = str;
            }
        }

        public f() {
        }
    }

    private s() {
    }

    private static int a(d dVar) {
        int i2 = c.a[dVar.ordinal()];
        if (i2 == 1) {
            return e.d;
        }
        if (i2 != 2) {
            return i2 != 3 ? e.a : e.f4979b;
        }
        return e.e;
    }

    public static synchronized s c() {
        s sVar;
        synchronized (s.class) {
            try {
                if (A == null) {
                    A = new s();
                }
                sVar = A;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sVar;
    }

    public static /* synthetic */ int f(s sVar) {
        int i2 = sVar.g;
        sVar.g = i2 + 1;
        return i2;
    }

    public int b() {
        return this.f4977b;
    }

    public synchronized boolean d() {
        return this.w;
    }

    public static /* synthetic */ int a(s sVar, int i2) {
        int i3 = sVar.f * i2;
        sVar.f = i3;
        return i3;
    }

    /* access modifiers changed from: private */
    public void e() {
        if (on.U().d().g()) {
            on.U().z().a(new zb(ac.EP_CONFIG_RECEIVED, (JSONObject) null));
        }
    }

    /* access modifiers changed from: private */
    public boolean h() {
        return this.k;
    }

    public void f() {
        b(d.INIT_FAILED);
    }

    public synchronized void g() {
        int a2 = a(a());
        this.f4977b = a2;
        this.y.c(a2);
    }

    public synchronized void b(d dVar) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("old status: " + a() + ", new status: " + dVar + ")");
        et.a.a(dt.values()[dVar.ordinal()]);
    }

    public void b(op opVar) {
        if (opVar != null && this.r.size() != 0) {
            this.r.remove(opVar);
        }
    }

    public synchronized d a() {
        return d.values()[et.a.a().ordinal()];
    }

    public void a(Context context, qt qtVar) {
        this.y.i(qtVar.f().h());
        this.y.c(qtVar.f().d());
        z3 b2 = qtVar.c().b();
        this.y.a(b2.a());
        this.y.d(b2.c().b());
        this.y.b(b2.k().b());
        this.y.a(Boolean.valueOf(IronSourceUtils.getFirstSession(context)));
        j4 f2 = qtVar.c().b().f();
        this.y.b(f2.b());
        on.O().x().a(f2.c());
    }

    public synchronized void a(Context context, String str, String str2, IronSource.AD_UNIT... ad_unitArr) {
        try {
            AtomicBoolean atomicBoolean = this.o;
            if (atomicBoolean == null || !atomicBoolean.compareAndSet(true, false)) {
                IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                logger.log(ironSourceTag, this.e + ": Multiple calls to init are not allowed", 2);
            } else {
                b(d.INIT_IN_PROGRESS);
                this.s = str2;
                this.t = str;
                if (IronSourceUtils.isNetworkConnected(context)) {
                    this.m.post(this.z);
                } else {
                    this.n = true;
                    if (this.p == null) {
                        this.p = new NetworkStateReceiver(context, this);
                    }
                    context.registerReceiver(this.p, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new b());
                }
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(SegmentListener segmentListener) {
        this.v = segmentListener;
    }

    public void a(op opVar) {
        if (opVar != null) {
            this.r.add(opVar);
        }
    }

    public void a(boolean z2) {
        if (this.n && z2) {
            CountDownTimer countDownTimer = this.q;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            this.n = false;
            this.k = true;
            on.U().z().a(new zb(ac.INIT_AFTER_REACHABILITY_CHANGE, IronSourceUtils.getMediationAdditionalData(false)));
            this.m.post(this.z);
        }
    }
}
