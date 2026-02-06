package com.ironsource;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.d9;
import com.ironsource.h3;
import com.ironsource.ii;
import com.ironsource.k3;
import com.ironsource.mediationsdk.IronSource;
import com.unity3d.ironsourceads.banner.BannerAdInfo;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0oo0OoO.C6593OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class p6 implements c6 {
    @NotNull
    private final zj a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final dh f5056b;
    @NotNull
    private final v4 c;
    @NotNull
    private final o3 d;
    @NotNull
    private final oo e;
    @NotNull
    private final zv f;
    @NotNull
    private final ii g;
    @NotNull
    private final ii.a h;
    @NotNull
    private BannerAdInfo i;
    @NotNull
    private WeakReference<q6> j;
    @NotNull
    private WeakReference<FrameLayout> k;

    public static final class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ p6 a;

        public a(p6 p6Var) {
            this.a = p6Var;
        }

        public void onViewAttachedToWindow(@NotNull View view) {
            C8255OooO0o0.OooOOO0(view, "v");
            bh size = this.a.d().getSize();
            ((FrameLayout) view).addView(this.a.d(), 0, new FrameLayout.LayoutParams(size.c(), size.a(), 17));
        }

        public void onViewDetachedFromWindow(@NotNull View view) {
            C8255OooO0o0.OooOOO0(view, "v");
            ((FrameLayout) view).removeAllViews();
        }
    }

    public p6(@NotNull zj zjVar, @NotNull dh dhVar, @NotNull v4 v4Var, @NotNull o3 o3Var, @NotNull oo ooVar, @NotNull zv zvVar, @NotNull ii iiVar, @NotNull ii.a aVar) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        C8255OooO0o0.OooOOO0(dhVar, "container");
        C8255OooO0o0.OooOOO0(v4Var, "auctionDataReporter");
        C8255OooO0o0.OooOOO0(o3Var, "analytics");
        C8255OooO0o0.OooOOO0(ooVar, "networkDestroyAPI");
        C8255OooO0o0.OooOOO0(zvVar, "threadManager");
        C8255OooO0o0.OooOOO0(iiVar, "sessionDepthService");
        C8255OooO0o0.OooOOO0(aVar, "sessionDepthServiceEditor");
        this.a = zjVar;
        this.f5056b = dhVar;
        this.c = v4Var;
        this.d = o3Var;
        this.e = ooVar;
        this.f = zvVar;
        this.g = iiVar;
        this.h = aVar;
        String f2 = zjVar.f();
        C8255OooO0o0.OooOO0o(f2, "adInstance.instanceId");
        String e2 = zjVar.e();
        C8255OooO0o0.OooOO0o(e2, "adInstance.id");
        this.i = new BannerAdInfo(f2, e2);
        this.j = new WeakReference<>((Object) null);
        this.k = new WeakReference<>((Object) null);
        mp mpVar = new mp();
        zjVar.a((kp) mpVar);
        mpVar.a((c6) this);
    }

    private final a a() {
        return new a(this);
    }

    public final void b() {
        zv.a(this.f, new C6593OooOOOO(this, 1), 0, 2, (Object) null);
    }

    @NotNull
    public final BannerAdInfo c() {
        return this.i;
    }

    @NotNull
    public final dh d() {
        return this.f5056b;
    }

    @NotNull
    public final WeakReference<q6> e() {
        return this.j;
    }

    @NotNull
    public final WeakReference<FrameLayout> f() {
        return this.k;
    }

    public final void finalize() {
        b();
    }

    public void onBannerClick() {
        h3.a.a.a().a(this.d);
        this.f.a(new C6593OooOOOO(this, 2));
    }

    public void onBannerShowSuccess() {
        ii iiVar = this.g;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        int a2 = iiVar.a(ad_unit);
        h3.a.a.f(new k3.w(a2)).a(this.d);
        this.h.b(ad_unit);
        this.c.c("onBannerShowSuccess");
        this.f.a(new C6593OooOOOO(this, 0));
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ p6(com.ironsource.zj r12, com.ironsource.dh r13, com.ironsource.v4 r14, com.ironsource.o3 r15, com.ironsource.oo r16, com.ironsource.zv r17, com.ironsource.ii r18, com.ironsource.ii.a r19, int r20, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r21) {
        /*
            r11 = this;
            r0 = r20
            r1 = r0 & 16
            if (r1 == 0) goto L_0x000d
            com.ironsource.po r1 = new com.ironsource.po
            r1.<init>()
            r7 = r1
            goto L_0x000f
        L_0x000d:
            r7 = r16
        L_0x000f:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0017
            com.ironsource.pg r1 = com.ironsource.pg.a
            r8 = r1
            goto L_0x0019
        L_0x0017:
            r8 = r17
        L_0x0019:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0029
            com.ironsource.on$b r1 = com.ironsource.on.s
            com.ironsource.fg r1 = r1.d()
            com.ironsource.ii r1 = r1.k()
            r9 = r1
            goto L_0x002b
        L_0x0029:
            r9 = r18
        L_0x002b:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x003b
            com.ironsource.on$b r0 = com.ironsource.on.s
            com.ironsource.eg r0 = r0.a()
            com.ironsource.ii$a r0 = r0.e()
            r10 = r0
            goto L_0x003d
        L_0x003b:
            r10 = r19
        L_0x003d:
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.p6.<init>(com.ironsource.zj, com.ironsource.dh, com.ironsource.v4, com.ironsource.o3, com.ironsource.oo, com.ironsource.zv, com.ironsource.ii, com.ironsource.ii$a, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    /* access modifiers changed from: private */
    public static final void a(p6 p6Var) {
        C8255OooO0o0.OooOOO0(p6Var, "this$0");
        h3.d.a.b().a(p6Var.d);
        p6Var.e.a(p6Var.a);
    }

    /* access modifiers changed from: private */
    public static final void b(p6 p6Var) {
        C8255OooO0o0.OooOOO0(p6Var, "this$0");
        q6 q6Var = p6Var.j.get();
        if (q6Var != null) {
            q6Var.onBannerAdClicked();
        }
    }

    /* access modifiers changed from: private */
    public static final void c(p6 p6Var) {
        C8255OooO0o0.OooOOO0(p6Var, "this$0");
        q6 q6Var = p6Var.j.get();
        if (q6Var != null) {
            q6Var.onBannerAdShown();
        }
    }

    public final void a(@NotNull BannerAdInfo bannerAdInfo) {
        C8255OooO0o0.OooOOO0(bannerAdInfo, "<set-?>");
        this.i = bannerAdInfo;
    }

    public final void b(@NotNull WeakReference<FrameLayout> weakReference) {
        C8255OooO0o0.OooOOO0(weakReference, "value");
        this.k = weakReference;
        FrameLayout frameLayout = weakReference.get();
        if (frameLayout != null) {
            frameLayout.addOnAttachStateChangeListener(a());
        }
    }

    public final void a(@NotNull WeakReference<q6> weakReference) {
        C8255OooO0o0.OooOOO0(weakReference, "<set-?>");
        this.j = weakReference;
    }
}
