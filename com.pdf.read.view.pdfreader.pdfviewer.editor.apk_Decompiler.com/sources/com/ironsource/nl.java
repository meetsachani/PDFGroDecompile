package com.ironsource;

import android.graphics.Rect;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class nl implements kl {
    @NotNull
    private final m1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final w6 f5026b;
    private final long c;
    private final long d;
    @NotNull
    private final j6 e;
    @NotNull
    private ll f;
    @NotNull
    private final n6 g;
    @NotNull
    private final zu h;
    @NotNull
    private final aw i;
    @NotNull
    private k2 j;
    @NotNull
    private w1 k;
    @NotNull
    private o6 l;
    @NotNull
    private xl m;

    public static final class a implements o6 {
        final /* synthetic */ nl a;

        public a(nl nlVar) {
            this.a = nlVar;
        }

        public void a() {
            this.a.p().a();
        }

        public void b() {
            this.a.p().c();
        }

        public void c() {
            this.a.p().d();
        }

        public void h() {
            this.a.p().e();
        }

        public /* bridge */ /* synthetic */ Unit j() {
            a();
            return Unit.INSTANCE;
        }

        public /* bridge */ /* synthetic */ Unit k() {
            c();
            return Unit.INSTANCE;
        }

        public /* bridge */ /* synthetic */ Unit m() {
            b();
            return Unit.INSTANCE;
        }
    }

    public static final class b implements k2 {
        final /* synthetic */ nl a;

        public b(nl nlVar) {
            this.a = nlVar;
        }

        public void a(@Nullable IronSourceError ironSourceError) {
            this.a.o().a(ironSourceError);
        }

        public void c(@NotNull r1 r1Var) {
            C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
            this.a.o().c(r1Var);
        }
    }

    public static final class c implements w1 {
        final /* synthetic */ nl a;

        public c(nl nlVar) {
            this.a = nlVar;
        }

        public void b() {
            this.a.p().d();
        }

        public void b(@Nullable IronSourceError ironSourceError) {
            this.a.p().b(ironSourceError);
        }
    }

    public nl(@NotNull m1 m1Var, @NotNull w6 w6Var, long j2, long j3, @NotNull j6 j6Var, @NotNull ll llVar, @NotNull n6 n6Var, @NotNull zu zuVar, @NotNull aw awVar) {
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(w6Var, "bannerContainer");
        C8255OooO0o0.OooOOO0(j6Var, "bannerAdProperties");
        C8255OooO0o0.OooOOO0(llVar, "strategyListener");
        C8255OooO0o0.OooOOO0(n6Var, "bannerAdUnitFactory");
        C8255OooO0o0.OooOOO0(zuVar, "taskScheduler");
        C8255OooO0o0.OooOOO0(awVar, "timeProvider");
        this.a = m1Var;
        this.f5026b = w6Var;
        this.c = j2;
        this.d = j3;
        this.e = j6Var;
        this.f = llVar;
        this.g = n6Var;
        this.h = zuVar;
        this.i = awVar;
        this.j = new b(this);
        this.k = new c(this);
        this.l = new a(this);
        this.m = new pl(this, false, 2, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public final m1 a() {
        return this.a;
    }

    @NotNull
    public final o6 b() {
        return this.l;
    }

    public void c() {
        this.m.c();
    }

    public boolean d() {
        return this.m.d();
    }

    public void e() {
        this.m.e();
    }

    public void f() {
        this.m.f();
    }

    public void g() {
        this.m.g();
    }

    @NotNull
    public final k2 h() {
        return this.j;
    }

    public long i() {
        return this.m.i();
    }

    @NotNull
    public final w1 j() {
        return this.k;
    }

    @NotNull
    public final j6 k() {
        return this.e;
    }

    @NotNull
    public final n6 l() {
        return this.g;
    }

    @NotNull
    public final w6 m() {
        return this.f5026b;
    }

    public final long n() {
        return this.c;
    }

    @NotNull
    public final xl o() {
        return this.m;
    }

    @NotNull
    public final ll p() {
        return this.f;
    }

    @NotNull
    public final zu q() {
        return this.h;
    }

    @NotNull
    public final aw r() {
        return this.i;
    }

    public final long s() {
        return this.d;
    }

    public final void t() {
        this.a.e().h().h("Banner view is not visible");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ nl(com.ironsource.m1 r16, com.ironsource.w6 r17, long r18, long r20, com.ironsource.j6 r22, com.ironsource.ll r23, com.ironsource.n6 r24, com.ironsource.zu r25, com.ironsource.aw r26, int r27, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r28) {
        /*
            r15 = this;
            r0 = r27
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0015
            com.ironsource.te r1 = new com.ironsource.te
            android.os.Handler r2 = r16.a()
            com.ironsource.te$a r2 = com.ironsource.ue.a(r2)
            r1.<init>(r2)
            r13 = r1
            goto L_0x0017
        L_0x0015:
            r13 = r25
        L_0x0017:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0022
            com.ironsource.xu r0 = new com.ironsource.xu
            r0.<init>()
            r14 = r0
            goto L_0x0024
        L_0x0022:
            r14 = r26
        L_0x0024:
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r8 = r20
            r10 = r22
            r11 = r23
            r12 = r24
            r3.<init>(r4, r5, r6, r8, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.nl.<init>(com.ironsource.m1, com.ironsource.w6, long, long, com.ironsource.j6, com.ironsource.ll, com.ironsource.n6, com.ironsource.zu, com.ironsource.aw, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    private final void a(j7 j7Var) {
        this.a.e().h().a(j7Var.c(), j7Var.b(), j7Var.a());
    }

    public final void b(@NotNull ll llVar) {
        C8255OooO0o0.OooOOO0(llVar, "<set-?>");
        this.f = llVar;
    }

    public final void a(@NotNull k2 k2Var) {
        C8255OooO0o0.OooOOO0(k2Var, "<set-?>");
        this.j = k2Var;
    }

    public final void a(@NotNull l6 l6Var, @NotNull j7 j7Var) {
        C8255OooO0o0.OooOOO0(l6Var, "currentAdUnit");
        C8255OooO0o0.OooOOO0(j7Var, "reloadReason");
        l6 a2 = this.g.a(false);
        ul ulVar = new ul(this, l6Var, a2, this.i.a());
        a(j7Var);
        this.m = ulVar;
        a2.a(this.j);
    }

    public final void a(@NotNull l6 l6Var, @NotNull j7 j7Var, @Nullable Long l2) {
        C8255OooO0o0.OooOOO0(l6Var, "currentAdUnit");
        C8255OooO0o0.OooOOO0(j7Var, "reloadReason");
        if (dx.a(this.f5026b, new Rect())) {
            a(l6Var, j7Var);
        } else {
            this.m = new rl(this, l6Var, l2);
        }
    }

    public void a(@NotNull ll llVar) {
        C8255OooO0o0.OooOOO0(llVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f = llVar;
    }

    public final void a(@Nullable IronSourceError ironSourceError, @NotNull l6 l6Var, @NotNull j7 j7Var, boolean z, boolean z2, @Nullable Long l2) {
        C8255OooO0o0.OooOOO0(l6Var, "currentAdUnit");
        C8255OooO0o0.OooOOO0(j7Var, "reloadReason");
        this.f.a(ironSourceError);
        if (z2) {
            this.m = new tl(this, l6Var);
        } else if (z) {
            a(l6Var, j7Var, l2);
        } else {
            a(l6Var, j7Var);
        }
    }

    public final void a(@NotNull o6 o6Var) {
        C8255OooO0o0.OooOOO0(o6Var, "<set-?>");
        this.l = o6Var;
    }

    public final void a(@NotNull r1 r1Var, @NotNull l6 l6Var, @Nullable l6 l6Var2, @NotNull j7 j7Var, boolean z, @Nullable Long l2) {
        C8255OooO0o0.OooOOO0(r1Var, "adUnitCallback");
        C8255OooO0o0.OooOOO0(l6Var, "currentAdUnit");
        C8255OooO0o0.OooOOO0(j7Var, "reloadReason");
        l6Var.a(this.f5026b.getViewBinder(), this.k);
        this.f.a(r1Var);
        if (l6Var2 != null) {
            l6Var2.a(false);
        }
        if (z) {
            this.m = new tl(this, l6Var);
        } else {
            a(l6Var, j7Var, l2);
        }
    }

    public final void a(@NotNull w1 w1Var) {
        C8255OooO0o0.OooOOO0(w1Var, "<set-?>");
        this.k = w1Var;
    }

    public final void a(@NotNull xl xlVar) {
        C8255OooO0o0.OooOOO0(xlVar, "<set-?>");
        this.m = xlVar;
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "message");
        this.a.e().h().f("Banner Reload Strategy - ".concat(str));
    }
}
