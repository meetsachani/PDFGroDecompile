package com.ironsource;

import android.app.Activity;
import com.ironsource.c2;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.tm;
import com.ironsource.zu;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.time.DurationUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class qd implements jd {
    @NotNull
    private final on a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final u2 f5083b;
    /* access modifiers changed from: private */
    @NotNull
    public final u1 c;
    @NotNull
    private td d;
    @Nullable
    private final Function3<a0, g0, jd, id> e;
    @NotNull
    private final zu f;
    /* access modifiers changed from: private */
    @NotNull
    public final s9 g;
    /* access modifiers changed from: private */
    @Nullable
    public b h;
    @Nullable
    private a i;
    @NotNull
    private final fx j;
    @Nullable
    private zu.a k;
    /* access modifiers changed from: private */
    @Nullable
    public Long l;

    public interface a {
        void a(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError);

        void b(@NotNull qd qdVar);
    }

    public interface b {
        void a(@NotNull qd qdVar);

        void a(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo);

        void b(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError);

        void b(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo);
    }

    public static final class c implements mx {
        final /* synthetic */ qd a;

        public c(qd qdVar) {
            this.a = qdVar;
        }

        public void a(int i, @NotNull String str) {
            Long l;
            C8255OooO0o0.OooOOO0(str, "errorReason");
            Long f = this.a.l;
            if (f != null) {
                l = Long.valueOf(this.a.g.a() - f.longValue());
            } else {
                l = null;
            }
            this.a.f5083b.e().e().a(l != null ? l.longValue() : 0, i, str, this.a.c.u());
            b e = this.a.h;
            if (e != null) {
                e.b(this.a, new IronSourceError(i, str));
            }
        }

        public void b(@NotNull z zVar) {
            Long l;
            C8255OooO0o0.OooOOO0(zVar, m5.p);
            Long f = this.a.l;
            if (f != null) {
                l = Long.valueOf(this.a.g.a() - f.longValue());
            } else {
                l = null;
            }
            this.a.f5083b.e().e().a(l != null ? l.longValue() : 0, this.a.c.u());
            this.a.g();
            b e = this.a.h;
            if (e != null) {
                e.b(this.a, zVar.e());
            }
        }

        public void a(@NotNull z zVar) {
            C8255OooO0o0.OooOOO0(zVar, m5.p);
            this.a.f5083b.e().a().e(this.a.c());
            this.a.g();
            b e = this.a.h;
            if (e != null) {
                e.a(this.a, zVar.e());
            }
        }
    }

    public /* synthetic */ class d extends FunctionReferenceImpl implements Function3<a0, g0, jd, id> {
        public d(Object obj) {
            super(3, obj, qd.class, "createAdInstance", "createAdInstance(Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/AdInstanceData;Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/AdInstancePayload;Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/listeners/FullscreenAdInstanceListener;)Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/FullscreenAdInstance;", 0);
        }

        @NotNull
        /* renamed from: a */
        public final id invoke(@NotNull a0 a0Var, @NotNull g0 g0Var, @NotNull jd jdVar) {
            C8255OooO0o0.OooOOO0(a0Var, "p0");
            C8255OooO0o0.OooOOO0(g0Var, "p1");
            C8255OooO0o0.OooOOO0(jdVar, "p2");
            return ((qd) this.receiver).a(a0Var, g0Var, jdVar);
        }
    }

    public qd(@NotNull on onVar, @NotNull u2 u2Var, @NotNull u1 u1Var, @NotNull td tdVar, @Nullable gx gxVar, @Nullable Function3<? super a0, ? super g0, ? super jd, id> function3, @NotNull zu zuVar, @NotNull s9 s9Var) {
        C8255OooO0o0.OooOOO0(onVar, "mediationServices");
        C8255OooO0o0.OooOOO0(u2Var, "adUnitTools");
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        C8255OooO0o0.OooOOO0(tdVar, "fullscreenListener");
        C8255OooO0o0.OooOOO0(zuVar, "taskScheduler");
        C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
        this.a = onVar;
        this.f5083b = u2Var;
        this.c = u1Var;
        this.d = tdVar;
        this.e = function3;
        this.f = zuVar;
        this.g = s9Var;
        this.j = a(gxVar);
    }

    private final fx a(gx gxVar) {
        mx a2 = a();
        return gxVar != null ? gxVar.a(a2) : new fx(this.f5083b, this.c, a2);
    }

    /* access modifiers changed from: private */
    public final String c() {
        return this.c.l();
    }

    private final tm<Unit> f() {
        if (!this.j.d()) {
            return new tm.a(new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "show called while ad unit is not ready to show"));
        }
        if (this.a.y().a(c(), b()).d()) {
            return new tm.a(new IronSourceError(IronSourceError.ERROR_PLACEMENT_CAPPED, C2371HISPj7KHQ7.OooO0oO(new StringBuilder("placement "), c(), " is capped")));
        }
        if (!this.a.u().a(this.c.b().c()).d()) {
            return new tm.b(Unit.INSTANCE);
        }
        return new tm.a(new IronSourceError(IronSourceError.ERROR_AD_UNIT_CAPPED, "adUnitId " + this.c.b().c() + " is capped"));
    }

    /* access modifiers changed from: private */
    public final void g() {
        zu.a aVar = this.k;
        if (aVar != null) {
            aVar.a();
        }
        long b2 = this.f5083b.b(b());
        zu zuVar = this.f;
        C6573cWbN6pumKk cwbn6pumkk = new C6573cWbN6pumKk(this, 27);
        int i2 = C8326HISPj7KHQ7.o0000OO0;
        this.k = zuVar.a(cwbn6pumkk, C8328eyd3OXAZgV.SJowARcXwM(b2, DurationUnit.MILLISECONDS));
    }

    private final void h() {
        String c2 = c();
        if (c2.length() > 0) {
            this.a.a().b(c2, b());
            n8 a2 = this.a.y().a(c2, b());
            if (a2.d()) {
                this.f5083b.e().a().b(c2, a2.e());
            }
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ qd(com.ironsource.on r13, com.ironsource.u2 r14, com.ironsource.u1 r15, com.ironsource.td r16, com.ironsource.gx r17, kotlin.jvm.functions.Function3 r18, com.ironsource.zu r19, com.ironsource.s9 r20, int r21, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r22) {
        /*
            r12 = this;
            r0 = r21
            r1 = r0 & 16
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r8 = r2
            goto L_0x000b
        L_0x0009:
            r8 = r17
        L_0x000b:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0011
            r9 = r2
            goto L_0x0013
        L_0x0011:
            r9 = r18
        L_0x0013:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0026
            com.ironsource.te r1 = new com.ironsource.te
            android.os.Handler r2 = r14.a()
            com.ironsource.te$a r2 = com.ironsource.ue.a(r2)
            r1.<init>(r2)
            r10 = r1
            goto L_0x0028
        L_0x0026:
            r10 = r19
        L_0x0028:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x0033
            com.ironsource.s9$a r0 = new com.ironsource.s9$a
            r0.<init>()
            r11 = r0
            goto L_0x0035
        L_0x0033:
            r11 = r20
        L_0x0035:
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.qd.<init>(com.ironsource.on, com.ironsource.u2, com.ironsource.u1, com.ironsource.td, com.ironsource.gx, kotlin.jvm.functions.Function3, com.ironsource.zu, com.ironsource.s9, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    /* access modifiers changed from: private */
    public final id a(a0 a0Var, g0 g0Var, jd jdVar) {
        return new id(new u2(this.f5083b, c2.b.PROVIDER), a0Var, g0Var, jdVar);
    }

    private final LevelPlay.AdFormat b() {
        return this.c.b().e();
    }

    /* access modifiers changed from: private */
    public static final void h(qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "this$0");
        b bVar = qdVar.h;
        if (bVar != null) {
            bVar.a(qdVar);
        }
        qdVar.j.b();
    }

    @NotNull
    public final td d() {
        return this.d;
    }

    @Nullable
    public final LevelPlayAdInfo e() {
        z c2 = this.j.c();
        if (c2 != null) {
            return c2.e();
        }
        return null;
    }

    public void b(@NotNull id idVar) {
        C8255OooO0o0.OooOOO0(idVar, "fullscreenInstance");
        this.f5083b.e().a().b(c());
        this.d.onClosed();
    }

    private final mx a() {
        return new c(this);
    }

    public void b(@NotNull z zVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        this.j.b(zVar);
        this.f5083b.e().a().g(c());
        this.a.e().b(com.unity3d.mediation.a.a(b()));
    }

    /* access modifiers changed from: private */
    public static final z a(qd qdVar, a0 a0Var, g0 g0Var) {
        C8255OooO0o0.OooOOO0(qdVar, "this$0");
        C8255OooO0o0.OooOOO0(a0Var, "instanceData");
        C8255OooO0o0.OooOOO0(g0Var, "adInstancePayload");
        Function3 function3 = qdVar.e;
        if (function3 == null) {
            function3 = new d(qdVar);
        }
        return (z) function3.invoke(a0Var, g0Var, qdVar);
    }

    public final void a(@NotNull Activity activity, @NotNull a aVar) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(aVar, "displayListener");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m1.a(this.f5083b, (String) null, (String) null, 3, (Object) null));
        this.i = aVar;
        this.f5083b.e().a().a(activity, c());
        tm<Unit> f2 = f();
        if (f2 instanceof tm.a) {
            IronSourceError b2 = ((tm.a) f2).b();
            ironLog.verbose(m1.a(this.f5083b, b2.getErrorMessage(), (String) null, 2, (Object) null));
            this.f5083b.e().a().a(c(), b2.getErrorCode(), b2.getErrorMessage(), "");
            aVar.a(this, b2);
            return;
        }
        zu.a aVar2 = this.k;
        if (aVar2 != null) {
            aVar2.a();
        }
        this.j.a((i0) new kd(activity));
    }

    public void a(@NotNull id idVar) {
        C8255OooO0o0.OooOOO0(idVar, "fullscreenInstance");
        this.f5083b.e().a().l(c());
        a aVar = this.i;
        if (aVar != null) {
            aVar.b(this);
        }
        h();
        this.a.w().b(this.c.b().c());
    }

    public void a(@NotNull id idVar, @NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(idVar, "fullscreenInstance");
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        IronLog.INTERNAL.verbose(m1.a(this.f5083b, ironSourceError.toString(), (String) null, 2, (Object) null));
        this.f5083b.e().a().a(c(), ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), "");
        a aVar = this.i;
        if (aVar != null) {
            aVar.a(this, ironSourceError);
        }
    }

    public void a(@NotNull id idVar, @NotNull LevelPlayReward levelPlayReward) {
        C8255OooO0o0.OooOOO0(idVar, "fullscreenInstance");
        C8255OooO0o0.OooOOO0(levelPlayReward, s.j);
        IronLog.INTERNAL.verbose(m1.a(this.f5083b, idVar.p(), (String) null, 2, (Object) null));
        this.d.a(levelPlayReward);
    }

    public final void a(@NotNull b bVar) {
        C8255OooO0o0.OooOOO0(bVar, "loadListener");
        IronLog.INTERNAL.verbose(m1.a(this.f5083b, (String) null, (String) null, 3, (Object) null));
        this.h = bVar;
        this.l = Long.valueOf(this.g.a());
        this.f5083b.a((g5) new p1(this.c.b()));
        C4762BsUTWEAMAI bsUTWEAMAI = new C4762BsUTWEAMAI(this, 17);
        this.f5083b.e().e().a(this.c.u());
        this.j.a((c0) bsUTWEAMAI);
    }

    public final void a(@NotNull td tdVar) {
        C8255OooO0o0.OooOOO0(tdVar, "<set-?>");
        this.d = tdVar;
    }

    public void a(@NotNull z zVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        this.f5083b.e().a().a(c());
        this.d.h();
    }
}
