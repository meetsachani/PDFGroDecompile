package com.ironsource;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.kq;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.on;
import java.util.ArrayList;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6520OooO00o;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.o0oo0OoO.C6578HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6611Wja3o2vx62;
import oOOO0O0O.o0oo0OoO.C6613eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class bt {
    @NotNull
    public static final bt a = new bt();

    /* renamed from: b  reason: collision with root package name */
    private static tt f4653b;
    @NotNull
    private static final C8218SJowARcXwM c = HISPj7KHQ7.Wja3o2vx62(a.a);
    private static final String d = "bt";
    /* access modifiers changed from: private */
    @NotNull
    public static final ft e = new ft();
    @NotNull
    private static final ot f = new ot();
    @NotNull
    private static final List<ts> g = new ArrayList();
    @Nullable
    private static ns h;
    @Nullable
    private static ps i;
    private static boolean j;
    private static long k;

    public static final class a extends Lambda implements Function0<jf> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final jf invoke() {
            return on.s.d().v();
        }
    }

    public static final class b implements ts {
        final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        /* access modifiers changed from: private */
        public static final void a(Context context, ns nsVar) {
            C8255OooO0o0.OooOOO0(nsVar, "$sdkConfig");
            bt btVar = bt.a;
            C8255OooO0o0.OooOO0o(context, "applicationContext");
            btVar.a(context, nsVar);
        }

        /* access modifiers changed from: private */
        public static final void b(ps psVar) {
            C8255OooO0o0.OooOOO0(psVar, "$error");
            bt.a.a(psVar);
        }

        public void a(@NotNull ns nsVar) {
            C8255OooO0o0.OooOOO0(nsVar, "sdkConfig");
            bt.e.a((Runnable) new C6530OooOO0o(21, this.a, (Object) nsVar));
        }

        public void a(@NotNull ps psVar) {
            C8255OooO0o0.OooOOO0(psVar, "error");
            bt.e.a((Runnable) new C6613eyd3OXAZgV(psVar, 1));
        }
    }

    private bt() {
    }

    private final dt b() {
        if (h != null) {
            return dt.INITIATED;
        }
        if (i != null) {
            return dt.INIT_FAILED;
        }
        return j ? dt.INIT_IN_PROGRESS : dt.NOT_INIT;
    }

    private final jf c() {
        return (jf) c.getValue();
    }

    private final void d() {
        if (on.s.d().d().g()) {
            ds.i().a(new zb(ac.EP_CONFIG_RECEIVED, (JSONObject) null));
        }
    }

    /* access modifiers changed from: private */
    public static final void f() {
        a.a(true);
    }

    public final void e() {
        e.c((Runnable) new C6520OooO00o(7));
    }

    private final void a(Context context, hk hkVar, qt qtVar) {
        hkVar.i(qtVar.f().h());
        hkVar.c(qtVar.f().d());
        z3 b2 = qtVar.c().b();
        C8255OooO0o0.OooOO0(b2);
        hkVar.a(b2.a());
        hkVar.d(b2.c().b());
        hkVar.b(b2.k().b());
        hkVar.a(Boolean.valueOf(IronSourceUtils.getFirstSession(context)));
        z3 b3 = qtVar.c().b();
        C8255OooO0o0.OooOO0(b3);
        hkVar.b(b3.f().b());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0011, code lost:
        r0 = r0.b();
     */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void b(android.content.Context r18, com.ironsource.ns r19) {
        /*
            r17 = this;
            r8 = r18
            com.ironsource.qt r9 = r19.d()
            com.ironsource.u8 r0 = r9.c()
            com.ironsource.z3 r0 = r0.b()
            r10 = 0
            if (r0 == 0) goto L_0x001c
            com.ironsource.g4 r0 = r0.b()
            if (r0 == 0) goto L_0x001c
            boolean r0 = r0.l()
            goto L_0x001d
        L_0x001c:
            r0 = r10
        L_0x001d:
            com.ironsource.u8 r1 = r9.c()
            if (r1 == 0) goto L_0x0035
            com.ironsource.bs r1 = r1.f()
            if (r1 == 0) goto L_0x0035
            com.ironsource.g4 r1 = r1.m()
            if (r1 == 0) goto L_0x0035
            boolean r1 = r1.l()
            r11 = r1
            goto L_0x0036
        L_0x0035:
            r11 = r10
        L_0x0036:
            com.ironsource.u8 r1 = r9.c()
            if (r1 == 0) goto L_0x004e
            com.ironsource.uj r1 = r1.d()
            if (r1 == 0) goto L_0x004e
            com.ironsource.g4 r1 = r1.i()
            if (r1 == 0) goto L_0x004e
            boolean r1 = r1.l()
            r12 = r1
            goto L_0x004f
        L_0x004e:
            r12 = r10
        L_0x004f:
            com.ironsource.u8 r1 = r9.c()
            if (r1 == 0) goto L_0x0067
            com.ironsource.u6 r1 = r1.c()
            if (r1 == 0) goto L_0x0067
            com.ironsource.g4 r1 = r1.g()
            if (r1 == 0) goto L_0x0067
            boolean r1 = r1.l()
            r13 = r1
            goto L_0x0068
        L_0x0067:
            r13 = r10
        L_0x0068:
            com.ironsource.u8 r1 = r9.c()
            if (r1 == 0) goto L_0x0080
            com.ironsource.tn r1 = r1.e()
            if (r1 == 0) goto L_0x0080
            com.ironsource.g4 r1 = r1.g()
            if (r1 == 0) goto L_0x0080
            boolean r1 = r1.l()
            r14 = r1
            goto L_0x0081
        L_0x0080:
            r14 = r10
        L_0x0081:
            if (r0 == 0) goto L_0x00aa
            com.ironsource.u8 r0 = r9.c()
            com.ironsource.z3 r0 = r0.b()
            if (r0 == 0) goto L_0x00b7
            com.ironsource.g4 r2 = r0.b()
            if (r2 == 0) goto L_0x00b7
            com.ironsource.bt r0 = a
            com.ironsource.on$b r1 = com.ironsource.on.s
            com.ironsource.fg r1 = r1.d()
            com.ironsource.u3 r1 = r1.z()
            r6 = 16
            r7 = 0
            r5 = 0
            r3 = r18
            r4 = r9
            a(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L_0x00b7
        L_0x00aa:
            com.ironsource.on$b r0 = com.ironsource.on.s
            com.ironsource.fg r0 = r0.d()
            com.ironsource.u3 r0 = r0.z()
            r0.b((boolean) r10)
        L_0x00b7:
            java.lang.String r15 = "getInstance()"
            r16 = 0
            if (r11 == 0) goto L_0x00ea
            com.ironsource.u8 r0 = r9.c()
            if (r0 == 0) goto L_0x00c8
            com.ironsource.bs r0 = r0.f()
            goto L_0x00ca
        L_0x00c8:
            r0 = r16
        L_0x00ca:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            com.ironsource.g4 r2 = r0.m()
            com.ironsource.ds r1 = com.ironsource.ds.i()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r15)
            java.lang.String r0 = "rewardedVideoConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r0)
            r6 = 16
            r7 = 0
            r5 = 0
            r0 = r17
            r3 = r18
            r4 = r9
            a(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L_0x00f1
        L_0x00ea:
            com.ironsource.ds r0 = com.ironsource.ds.i()
            r0.b((boolean) r10)
        L_0x00f1:
            if (r12 == 0) goto L_0x0120
            com.ironsource.u8 r0 = r9.c()
            if (r0 == 0) goto L_0x00fe
            com.ironsource.uj r0 = r0.d()
            goto L_0x0100
        L_0x00fe:
            r0 = r16
        L_0x0100:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            com.ironsource.g4 r2 = r0.i()
            com.ironsource.wj r1 = com.ironsource.wj.i()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r15)
            java.lang.String r0 = "interstitialConfig"
        L_0x0110:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r0)
        L_0x0113:
            r6 = 16
            r7 = 0
            r5 = 0
            r0 = r17
            r3 = r18
            r4 = r9
            a(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L_0x0165
        L_0x0120:
            if (r13 == 0) goto L_0x0140
            com.ironsource.u8 r0 = r9.c()
            if (r0 == 0) goto L_0x012d
            com.ironsource.u6 r0 = r0.c()
            goto L_0x012f
        L_0x012d:
            r0 = r16
        L_0x012f:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            com.ironsource.g4 r2 = r0.g()
            com.ironsource.wj r1 = com.ironsource.wj.i()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r15)
            java.lang.String r0 = "bannerConfig"
            goto L_0x0110
        L_0x0140:
            if (r14 == 0) goto L_0x015e
            com.ironsource.u8 r0 = r9.c()
            if (r0 == 0) goto L_0x014d
            com.ironsource.tn r0 = r0.e()
            goto L_0x014f
        L_0x014d:
            r0 = r16
        L_0x014f:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            com.ironsource.g4 r2 = r0.g()
            com.ironsource.wj r1 = com.ironsource.wj.i()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r15)
            goto L_0x0113
        L_0x015e:
            com.ironsource.wj r0 = com.ironsource.wj.i()
            r0.b((boolean) r10)
        L_0x0165:
            com.ironsource.u8 r0 = r9.c()
            if (r0 == 0) goto L_0x016f
            com.ironsource.z3 r16 = r0.b()
        L_0x016f:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r16)
            com.ironsource.lq r0 = r16.i()
            boolean r1 = r0.a()
            java.lang.String r2 = r0.b()
            boolean r3 = r0.c()
            int r4 = r0.d()
            int[] r5 = r0.e()
            int[] r0 = r0.f()
            com.ironsource.kq r6 = com.ironsource.kq.P
            r6.b((boolean) r1)
            if (r1 == 0) goto L_0x01a4
            r6.b((java.lang.String) r2, (android.content.Context) r8)
            r6.c((int[]) r5, (android.content.Context) r8)
            r6.a((int[]) r0, (android.content.Context) r8)
            r6.a((boolean) r3)
            r6.d((int) r4)
        L_0x01a4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.bt.b(android.content.Context, com.ironsource.ns):void");
    }

    /* access modifiers changed from: private */
    public static final void c(ps psVar) {
        C8255OooO0o0.OooOOO0(psVar, "$error");
        a.a(psVar);
    }

    /* access modifiers changed from: private */
    public final void a(Context context, ns nsVar) {
        b(nsVar);
        j4 a2 = nsVar.a();
        xa xaVar = xa.a;
        xaVar.c(a2.g());
        on.b bVar = on.s;
        bVar.a().x().a(a2.c());
        xaVar.a(a2.f());
        xaVar.a(a2.j());
        IronSourceThreadManager.INSTANCE.setUseSharedExecutorService(a2.h());
        c().a(a2);
        ft ftVar = e;
        a(context, ftVar.c(), nsVar.d());
        ftVar.a(OooOOO0.Wja3o2vx62() - k, nsVar.f());
        tt ttVar = new tt();
        f4653b = ttVar;
        ttVar.a(c());
        IronSourceUtils.saveLastResponse(context, nsVar.d().toString());
        bVar.d().z().c(true);
        wj.i().c(true);
        ds.i().c(true);
        kq.P.c(true);
        b(context, nsVar);
        IronSourceLoggerManager.getLogger(0).setDebugLevel(nsVar.e().b());
        c4 b2 = nsVar.b();
        if (b2.f()) {
            ftVar.a(b2);
        }
        a(nsVar);
        new kq.a().a();
        d();
    }

    private final void b(ns nsVar) {
        h = nsVar;
        a(false);
    }

    public final void b(@NotNull ps psVar) {
        C8255OooO0o0.OooOOO0(psVar, "error");
        e.c((Runnable) new C6613eyd3OXAZgV(psVar, 0));
    }

    /* access modifiers changed from: private */
    public static final void b(ts tsVar, ns nsVar) {
        C8255OooO0o0.OooOOO0(tsVar, "$listener");
        C8255OooO0o0.OooOOO0(nsVar, "$sdkConfig");
        tsVar.a(nsVar);
    }

    /* access modifiers changed from: private */
    public static final void b(ts tsVar, ps psVar) {
        C8255OooO0o0.OooOOO0(tsVar, "$listener");
        C8255OooO0o0.OooOOO0(psVar, "$error");
        tsVar.a(psVar);
    }

    /* access modifiers changed from: private */
    public static final void b(ws wsVar) {
        C8255OooO0o0.OooOOO0(wsVar, "$serverResponse");
        ns nsVar = new ns(wsVar);
        bt btVar = a;
        btVar.b(nsVar);
        btVar.a(nsVar);
    }

    public final void a(@NotNull Context context, @NotNull vs vsVar, @NotNull ts tsVar) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(vsVar, "initRequest");
        C8255OooO0o0.OooOOO0(tsVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        e.c((Runnable) new C3377HISPj7KHQ7((Object) tsVar, (Object) context, (Object) vsVar, (Object) context.getApplicationContext(), 27));
    }

    public static /* synthetic */ void a(bt btVar, u7 u7Var, g4 g4Var, Context context, qt qtVar, boolean z, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z = true;
        }
        btVar.a(u7Var, g4Var, context, qtVar, z);
    }

    private final void a(ns nsVar) {
        for (ts a2 : g) {
            a(a2, nsVar);
        }
        g.clear();
    }

    /* access modifiers changed from: private */
    public final void a(ps psVar) {
        i = psVar;
        a(false);
        for (ts a2 : g) {
            a(a2, psVar);
        }
        g.clear();
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        logger.log(ironSourceTag, "Mediation availability false reason: " + psVar, 1);
    }

    /* access modifiers changed from: private */
    public static final void a(ts tsVar, Context context, vs vsVar, Context context2) {
        C8255OooO0o0.OooOOO0(tsVar, "$listener");
        C8255OooO0o0.OooOOO0(context, "$context");
        C8255OooO0o0.OooOOO0(vsVar, "$initRequest");
        ns nsVar = h;
        if (nsVar != null) {
            a.a(tsVar, nsVar);
            return;
        }
        g.add(tsVar);
        if (!j) {
            i = null;
            a.a(true);
            k = OooOOO0.Wja3o2vx62();
            f.a(context, vsVar, e, new b(context2));
        }
    }

    private final void a(ts tsVar, ns nsVar) {
        e.e(new C6578HISPj7KHQ7(tsVar, nsVar, 0));
    }

    private final void a(ts tsVar, ps psVar) {
        e.e(new C6611Wja3o2vx62(tsVar, psVar, 0));
    }

    private final void a(u7 u7Var, g4 g4Var, Context context, qt qtVar, boolean z) {
        u7Var.b(z);
        u7Var.a(g4Var.c(), context);
        u7Var.b(g4Var.d(), context);
        u7Var.b(g4Var.f());
        u7Var.a(g4Var.e());
        u7Var.c(g4Var.a());
        u7Var.c(g4Var.i(), context);
        u7Var.a(g4Var.h(), context);
        u7Var.b(g4Var.j(), context);
        u7Var.d(g4Var.g(), context);
        z3 b2 = qtVar.c().b();
        C8255OooO0o0.OooOO0(b2);
        u7Var.a(b2.j());
        u7Var.a(g4Var.k());
        u7Var.d(g4Var.b());
    }

    public final void a(@NotNull ws wsVar) {
        C8255OooO0o0.OooOOO0(wsVar, "serverResponse");
        e.c((Runnable) new C6573cWbN6pumKk(wsVar, 19));
    }

    private final void a(boolean z) {
        j = z;
        e.a(b());
    }
}
