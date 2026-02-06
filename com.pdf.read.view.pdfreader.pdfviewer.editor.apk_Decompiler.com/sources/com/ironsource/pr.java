package com.ironsource;

import android.app.Activity;
import com.ironsource.d9;
import com.ironsource.h3;
import com.ironsource.ii;
import com.ironsource.k3;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.ironsourceads.rewarded.RewardedAdInfo;
import java.util.Map;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.o0oo0OoO.C6594OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class pr implements dd {
    @NotNull
    private zj a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private z0 f5068b;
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
    private final Map<String, pr> i;
    @NotNull
    private RewardedAdInfo j;
    @Nullable
    private qr k;

    public pr(@NotNull zj zjVar, @NotNull z0 z0Var, @NotNull w4 w4Var, @NotNull o3 o3Var, @NotNull oo ooVar, @NotNull zv zvVar, @NotNull ii iiVar, @NotNull ii.a aVar, @NotNull Map<String, pr> map) {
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
        this.f5068b = z0Var;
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
        this.j = new RewardedAdInfo(f2, e2);
        bd bdVar = new bd();
        this.a.a((kp) bdVar);
        bdVar.a((dd) this);
    }

    /* access modifiers changed from: private */
    public static final void d(pr prVar) {
        C8255OooO0o0.OooOOO0(prVar, "this$0");
        qr qrVar = prVar.k;
        if (qrVar != null) {
            qrVar.onUserEarnedReward();
        }
    }

    /* access modifiers changed from: private */
    public static final void e(pr prVar) {
        C8255OooO0o0.OooOOO0(prVar, "this$0");
        qr qrVar = prVar.k;
        if (qrVar != null) {
            qrVar.onRewardedAdShown();
        }
    }

    public final void a() {
        zv.a(this.f, new C6594OooOOOo(this, 4), 0, 2, (Object) null);
    }

    @NotNull
    public final RewardedAdInfo b() {
        return this.j;
    }

    @Nullable
    public final qr c() {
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
        this.f.a(new C6594OooOOOo(this, 0));
    }

    public void onAdInstanceDidDismiss() {
        this.i.remove(this.j.getAdId());
        h3.a.a.a(new l3[0]).a(this.d);
        this.f.a(new C6594OooOOOo(this, 1));
    }

    public void onAdInstanceDidReward(@Nullable String str, int i2) {
        k3.u uVar = new k3.u("Virtual Item");
        k3.t tVar = new k3.t(1);
        k3.q qVar = new k3.q("DefaultRewardedVideo");
        String transId = IronSourceUtils.getTransId(System.currentTimeMillis(), this.a.g());
        C8255OooO0o0.OooOO0o(transId, "getTransId(System.curren…illis(), adInstance.name)");
        k3.y yVar = new k3.y(transId);
        h3.a.a.c(uVar, tVar, qVar, yVar).a(this.d);
        this.f.a(new C6594OooOOOo(this, 2));
    }

    public void onAdInstanceDidShow() {
        ii iiVar = this.g;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        int a2 = iiVar.a(ad_unit);
        h3.a.a.b(new k3.w(a2)).a(this.d);
        this.h.b(ad_unit);
        this.c.c("onAdInstanceDidShow");
        this.f.a(new C6594OooOOOo(this, 3));
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ pr(com.ironsource.zj r13, com.ironsource.z0 r14, com.ironsource.w4 r15, com.ironsource.o3 r16, com.ironsource.oo r17, com.ironsource.zv r18, com.ironsource.ii r19, com.ironsource.ii.a r20, java.util.Map r21, int r22, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r23) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.pr.<init>(com.ironsource.zj, com.ironsource.z0, com.ironsource.w4, com.ironsource.o3, com.ironsource.oo, com.ironsource.zv, com.ironsource.ii, com.ironsource.ii$a, java.util.Map, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    /* access modifiers changed from: private */
    public static final void b(pr prVar) {
        C8255OooO0o0.OooOOO0(prVar, "this$0");
        qr qrVar = prVar.k;
        if (qrVar != null) {
            qrVar.onRewardedAdClicked();
        }
    }

    /* access modifiers changed from: private */
    public static final void c(pr prVar) {
        C8255OooO0o0.OooOOO0(prVar, "this$0");
        qr qrVar = prVar.k;
        if (qrVar != null) {
            qrVar.onRewardedAdDismissed();
        }
    }

    public final void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.i.put(this.j.getAdId(), this);
        if (!this.f5068b.a(this.a)) {
            a(wb.a.t());
            return;
        }
        h3.a.a.d(new l3[0]).a(this.d);
        this.f5068b.a(activity, this.a);
    }

    public final boolean d() {
        boolean a2 = this.f5068b.a(this.a);
        h3.a.a.a(a2).a(this.d);
        return a2;
    }

    private final void a(IronSourceError ironSourceError) {
        this.i.remove(this.j.getAdId());
        h3.a.a.a(new k3.j(ironSourceError.getErrorCode()), new k3.k(ironSourceError.getErrorMessage())).a(this.d);
        this.f.a(new C6585OooO0o0(10, this, ironSourceError));
    }

    /* access modifiers changed from: private */
    public static final void a(pr prVar) {
        C8255OooO0o0.OooOOO0(prVar, "this$0");
        h3.d.a.b().a(prVar.d);
        prVar.e.a(prVar.a);
    }

    /* access modifiers changed from: private */
    public static final void a(pr prVar, IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(prVar, "this$0");
        C8255OooO0o0.OooOOO0(ironSourceError, "$error");
        qr qrVar = prVar.k;
        if (qrVar != null) {
            qrVar.onRewardedAdFailedToShow(ironSourceError);
        }
    }

    public final void a(@Nullable qr qrVar) {
        this.k = qrVar;
    }

    public final void a(@NotNull RewardedAdInfo rewardedAdInfo) {
        C8255OooO0o0.OooOOO0(rewardedAdInfo, "<set-?>");
        this.j = rewardedAdInfo;
    }

    public void a(@Nullable String str) {
        a(wb.a.c(new IronSourceError(0, str)));
    }
}
