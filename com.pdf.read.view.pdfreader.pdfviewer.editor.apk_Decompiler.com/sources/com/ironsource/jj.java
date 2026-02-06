package com.ironsource;

import android.app.Activity;
import com.ironsource.d9;
import com.ironsource.h3;
import com.ironsource.ii;
import com.ironsource.k3;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAdInfo;
import java.util.Map;
import oOOO0O0O.o0oo0OoO.C6583OooO0Oo;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class jj implements dd {
    @NotNull
    private zj a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private z0 f4860b;
    @NotNull
    private w4 c;
    @NotNull
    private o3 d;
    @NotNull
    private oo e;
    @NotNull
    private zv f;
    @NotNull
    private ii g;
    @NotNull
    private ii.a h;
    @NotNull
    private final Map<String, jj> i;
    @NotNull
    private InterstitialAdInfo j;
    @Nullable
    private kj k;

    public jj(@NotNull zj zjVar, @NotNull z0 z0Var, @NotNull w4 w4Var, @NotNull o3 o3Var, @NotNull oo ooVar, @NotNull zv zvVar, @NotNull ii iiVar, @NotNull ii.a aVar, @NotNull Map<String, jj> map) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        C8255OooO0o0.OooOOO0(z0Var, "adNetworkShow");
        C8255OooO0o0.OooOOO0(w4Var, "auctionDataReporter");
        C8255OooO0o0.OooOOO0(o3Var, "analytics");
        C8255OooO0o0.OooOOO0(ooVar, "networkDestroyAPI");
        C8255OooO0o0.OooOOO0(zvVar, "threadManager");
        C8255OooO0o0.OooOOO0(iiVar, "sessionDepthService");
        C8255OooO0o0.OooOOO0(aVar, "sessionDepthServiceEditor");
        C8255OooO0o0.OooOOO0(map, "retainer");
        this.a = zjVar;
        this.f4860b = z0Var;
        this.c = w4Var;
        this.d = o3Var;
        this.e = ooVar;
        this.f = zvVar;
        this.g = iiVar;
        this.h = aVar;
        this.i = map;
        String f2 = zjVar.f();
        C8255OooO0o0.OooOO0o(f2, "adInstance.instanceId");
        String e2 = this.a.e();
        C8255OooO0o0.OooOO0o(e2, "adInstance.id");
        this.j = new InterstitialAdInfo(f2, e2);
        bd bdVar = new bd();
        this.a.a((kp) bdVar);
        bdVar.a((dd) this);
    }

    /* access modifiers changed from: private */
    public static final void d(jj jjVar) {
        C8255OooO0o0.OooOOO0(jjVar, "this$0");
        kj kjVar = jjVar.k;
        if (kjVar != null) {
            kjVar.onAdInstanceDidShow();
        }
    }

    public final void a() {
        zv.a(this.f, new C6583OooO0Oo(this, 1), 0, 2, (Object) null);
    }

    @NotNull
    public final InterstitialAdInfo b() {
        return this.j;
    }

    @Nullable
    public final kj c() {
        return this.k;
    }

    public final void finalize() {
        a();
    }

    public void onAdInstanceDidBecomeVisible() {
        h3.a.a.f(new l3[0]).a(this.d);
    }

    public void onAdInstanceDidClick() {
        h3.a.a.a().a(this.d);
        this.f.a(new C6583OooO0Oo(this, 2));
    }

    public void onAdInstanceDidDismiss() {
        this.i.remove(this.j.getAdId());
        h3.a.a.a(new l3[0]).a(this.d);
        this.f.a(new C6583OooO0Oo(this, 3));
    }

    public void onAdInstanceDidReward(@Nullable String str, int i2) {
    }

    public void onAdInstanceDidShow() {
        ii iiVar = this.g;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        int a2 = iiVar.a(ad_unit);
        h3.a.a.b(new k3.w(a2)).a(this.d);
        this.h.b(ad_unit);
        this.c.c("onAdInstanceDidShow");
        this.f.a(new C6583OooO0Oo(this, 0));
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ jj(com.ironsource.zj r13, com.ironsource.z0 r14, com.ironsource.w4 r15, com.ironsource.o3 r16, com.ironsource.oo r17, com.ironsource.zv r18, com.ironsource.ii r19, com.ironsource.ii.a r20, java.util.Map r21, int r22, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r23) {
        /*
            r12 = this;
            r0 = r22
            r1 = r0 & 16
            if (r1 == 0) goto L_0x000d
            com.ironsource.po r1 = new com.ironsource.po
            r1.<init>()
            r7 = r1
            goto L_0x000f
        L_0x000d:
            r7 = r17
        L_0x000f:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0017
            com.ironsource.pg r1 = com.ironsource.pg.a
            r8 = r1
            goto L_0x0019
        L_0x0017:
            r8 = r18
        L_0x0019:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0029
            com.ironsource.on$b r1 = com.ironsource.on.s
            com.ironsource.fg r1 = r1.d()
            com.ironsource.ii r1 = r1.k()
            r9 = r1
            goto L_0x002b
        L_0x0029:
            r9 = r19
        L_0x002b:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x003b
            com.ironsource.on$b r0 = com.ironsource.on.s
            com.ironsource.eg r0 = r0.a()
            com.ironsource.ii$a r0 = r0.e()
            r10 = r0
            goto L_0x003d
        L_0x003b:
            r10 = r20
        L_0x003d:
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r11 = r21
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.jj.<init>(com.ironsource.zj, com.ironsource.z0, com.ironsource.w4, com.ironsource.o3, com.ironsource.oo, com.ironsource.zv, com.ironsource.ii, com.ironsource.ii$a, java.util.Map, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    /* access modifiers changed from: private */
    public static final void b(jj jjVar) {
        C8255OooO0o0.OooOOO0(jjVar, "this$0");
        kj kjVar = jjVar.k;
        if (kjVar != null) {
            kjVar.onAdInstanceDidClick();
        }
    }

    /* access modifiers changed from: private */
    public static final void c(jj jjVar) {
        C8255OooO0o0.OooOOO0(jjVar, "this$0");
        kj kjVar = jjVar.k;
        if (kjVar != null) {
            kjVar.onAdInstanceDidDismiss();
        }
    }

    public final void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.i.put(this.j.getAdId(), this);
        if (!this.f4860b.a(this.a)) {
            a(wb.a.t());
            return;
        }
        h3.a.a.d(new l3[0]).a(this.d);
        this.f4860b.a(activity, this.a);
    }

    public final boolean d() {
        boolean a2 = this.f4860b.a(this.a);
        h3.a.a.a(a2).a(this.d);
        return a2;
    }

    /* access modifiers changed from: private */
    public static final void a(jj jjVar) {
        C8255OooO0o0.OooOOO0(jjVar, "this$0");
        h3.d.a.b().a(jjVar.d);
        jjVar.e.a(jjVar.a);
    }

    /* access modifiers changed from: private */
    public static final void a(jj jjVar, IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(jjVar, "this$0");
        C8255OooO0o0.OooOOO0(ironSourceError, "$error");
        kj kjVar = jjVar.k;
        if (kjVar != null) {
            kjVar.onAdInstanceDidFailedToShow(ironSourceError);
        }
    }

    public final void a(@Nullable kj kjVar) {
        this.k = kjVar;
    }

    private final void a(IronSourceError ironSourceError) {
        this.i.remove(this.j.getAdId());
        h3.a.a.a(new k3.j(ironSourceError.getErrorCode()), new k3.k(ironSourceError.getErrorMessage())).a(this.d);
        this.f.a(new C6585OooO0o0(0, this, ironSourceError));
    }

    public final void a(@NotNull InterstitialAdInfo interstitialAdInfo) {
        C8255OooO0o0.OooOOO0(interstitialAdInfo, "<set-?>");
        this.j = interstitialAdInfo;
    }

    public void a(@Nullable String str) {
        a(wb.a.c(new IronSourceError(0, str)));
    }
}
