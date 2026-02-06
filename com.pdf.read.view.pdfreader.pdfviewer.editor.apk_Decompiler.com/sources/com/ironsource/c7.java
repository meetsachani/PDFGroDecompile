package com.ironsource;

import android.content.Context;
import android.os.Bundle;
import com.ironsource.d9;
import com.ironsource.dw;
import com.ironsource.environment.ContextProvider;
import com.ironsource.h3;
import com.ironsource.k3;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.AdSize;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import com.unity3d.ironsourceads.banner.BannerAdView;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class c7 implements dn, a6 {
    @NotNull
    private final BannerAdRequest a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AdSize f4663b;
    @NotNull
    private final l5 c;
    @NotNull
    private final en d;
    @NotNull
    private final xo e;
    @NotNull
    private final o3 f;
    @NotNull
    private final s0<BannerAdView> g;
    @NotNull
    private final d6 h;
    @NotNull
    private final dw.c i;
    @NotNull
    private final Executor j;
    private ib k;
    @Nullable
    private dw l;
    @Nullable
    private v4 m;
    private boolean n;

    public static final class a implements dw.a {
        final /* synthetic */ c7 a;

        public a(c7 c7Var) {
            this.a = c7Var;
        }

        public void a() {
            this.a.a(wb.a.s());
        }
    }

    public c7(@NotNull BannerAdRequest bannerAdRequest, @NotNull AdSize adSize, @NotNull l5 l5Var, @NotNull en enVar, @NotNull xo xoVar, @NotNull o3 o3Var, @NotNull s0<BannerAdView> s0Var, @NotNull d6 d6Var, @NotNull dw.c cVar, @NotNull Executor executor) {
        C8255OooO0o0.OooOOO0(bannerAdRequest, "adRequest");
        C8255OooO0o0.OooOOO0(adSize, "size");
        C8255OooO0o0.OooOOO0(l5Var, "auctionResponseFetcher");
        C8255OooO0o0.OooOOO0(enVar, "loadTaskConfig");
        C8255OooO0o0.OooOOO0(xoVar, "networkLoadApi");
        C8255OooO0o0.OooOOO0(o3Var, "analytics");
        C8255OooO0o0.OooOOO0(s0Var, "adLoadTaskListener");
        C8255OooO0o0.OooOOO0(d6Var, "adLayoutFactory");
        C8255OooO0o0.OooOOO0(cVar, "timerFactory");
        C8255OooO0o0.OooOOO0(executor, "taskFinishedExecutor");
        this.a = bannerAdRequest;
        this.f4663b = adSize;
        this.c = l5Var;
        this.d = enVar;
        this.e = xoVar;
        this.f = o3Var;
        this.g = s0Var;
        this.h = d6Var;
        this.i = cVar;
        this.j = executor;
    }

    private final void a(Bundle bundle) {
        if (bundle != null) {
            Map<String, String> a2 = rc.a.a(bundle);
            for (String next : a2.keySet()) {
                String valueOf = String.valueOf(a2.get(next));
                h3.c.a aVar = h3.c.a;
                aVar.a(new k3.l(next + dc.T + valueOf)).a(this.f);
            }
        }
    }

    public void onBannerLoadFail(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "description");
        a(wb.a.c(str));
    }

    public void onBannerLoadSuccess(@NotNull zj zjVar, @NotNull dh dhVar) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        C8255OooO0o0.OooOOO0(dhVar, "adContainer");
        this.j.execute(new C3429HISPj7KHQ7(this, 28, zjVar, dhVar));
    }

    public void start() {
        this.k = new ib();
        this.f.a(new k3.s(this.d.f()), new k3.n(this.d.g().b()), new k3.c(this.f4663b), new k3.b(this.a.getAdId$mediationsdk_release()));
        h3.c.a.a().a(this.f);
        a(this.a.getExtraParams());
        long h2 = this.d.h();
        dw.c cVar = this.i;
        dw.b bVar = new dw.b();
        bVar.b(h2);
        Unit unit = Unit.INSTANCE;
        dw a2 = cVar.a(bVar);
        this.l = a2;
        if (a2 != null) {
            a2.a(new a(this));
        }
        Object a3 = this.c.a();
        Throwable r2 = Result.m4394exceptionOrNullimpl(a3);
        if (r2 != null) {
            a(((yg) r2).a());
            a3 = null;
        }
        i5 i5Var = (i5) a3;
        if (i5Var != null) {
            o3 o3Var = this.f;
            String b2 = i5Var.b();
            if (b2 != null) {
                o3Var.a(new k3.d(b2));
            }
            JSONObject f2 = i5Var.f();
            if (f2 != null) {
                o3Var.a(new k3.m(f2));
            }
            String a4 = i5Var.a();
            if (a4 != null) {
                o3Var.a(new k3.g(a4));
            }
            ej g2 = this.d.g();
            Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            bh bhVar = new bh(AdapterUtils.dpToPixels(applicationContext, this.f4663b.getWidth()), AdapterUtils.dpToPixels(applicationContext, this.f4663b.getHeight()), this.f4663b.getSizeDescription());
            mp mpVar = new mp();
            mpVar.a((a6) this);
            zj a5 = new ak(this.a.getProviderName$mediationsdk_release().value(), mpVar).a(g2.b(ej.Bidder)).a(bhVar).b(this.d.i()).a(this.a.getAdId$mediationsdk_release()).a((Map<String, String>) HISPj7KHQ7.OooO00o(new qo().a(), rc.a.a(this.a.getExtraParams()))).a();
            zo zoVar = new zo(i5Var, this.d.j());
            this.m = new v4(new dj(this.a.getInstanceId(), g2.b(), i5Var.a()), new d(), i5Var.c());
            h3.d.a.c().a(this.f);
            xo xoVar = this.e;
            C8255OooO0o0.OooOO0o(a5, d9.h.p0);
            xoVar.a(a5, zoVar);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c7(com.unity3d.ironsourceads.banner.BannerAdRequest r14, com.unity3d.ironsourceads.AdSize r15, com.ironsource.l5 r16, com.ironsource.en r17, com.ironsource.xo r18, com.ironsource.o3 r19, com.ironsource.s0 r20, com.ironsource.d6 r21, com.ironsource.dw.c r22, java.util.concurrent.Executor r23, int r24, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r25) {
        /*
            r13 = this;
            r0 = r24
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x000d
            com.ironsource.dw$d r1 = new com.ironsource.dw$d
            r1.<init>()
            r11 = r1
            goto L_0x000f
        L_0x000d:
            r11 = r22
        L_0x000f:
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L_0x001b
            com.ironsource.pg r0 = com.ironsource.pg.a
            java.util.concurrent.ThreadPoolExecutor r0 = r0.c()
            r12 = r0
            goto L_0x001d
        L_0x001b:
            r12 = r23
        L_0x001d:
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.c7.<init>(com.unity3d.ironsourceads.banner.BannerAdRequest, com.unity3d.ironsourceads.AdSize, com.ironsource.l5, com.ironsource.en, com.ironsource.xo, com.ironsource.o3, com.ironsource.s0, com.ironsource.d6, com.ironsource.dw$c, java.util.concurrent.Executor, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    /* access modifiers changed from: private */
    public static final void a(c7 c7Var, IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(c7Var, "this$0");
        C8255OooO0o0.OooOOO0(ironSourceError, "$error");
        if (!c7Var.n) {
            c7Var.n = true;
            dw dwVar = c7Var.l;
            if (dwVar != null) {
                dwVar.cancel();
            }
            h3.c.a aVar = h3.c.a;
            k3.j jVar = new k3.j(ironSourceError.getErrorCode());
            k3.k kVar = new k3.k(ironSourceError.getErrorMessage());
            ib ibVar = c7Var.k;
            if (ibVar != null) {
                aVar.a(jVar, kVar, new k3.f(ib.a(ibVar))).a(c7Var.f);
                v4 v4Var = c7Var.m;
                if (v4Var != null) {
                    v4Var.a("onBannerLoadFail");
                }
                c7Var.g.onAdLoadFailed(ironSourceError);
                return;
            }
            C8255OooO0o0.Ooooo00("taskStartedTime");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public static final void a(c7 c7Var, zj zjVar, dh dhVar) {
        C8255OooO0o0.OooOOO0(c7Var, "this$0");
        C8255OooO0o0.OooOOO0(zjVar, "$adInstance");
        C8255OooO0o0.OooOOO0(dhVar, "$adContainer");
        if (!c7Var.n) {
            c7Var.n = true;
            dw dwVar = c7Var.l;
            if (dwVar != null) {
                dwVar.cancel();
            }
            ib ibVar = c7Var.k;
            if (ibVar != null) {
                h3.c.a.a((l3) new k3.f(ib.a(ibVar))).a(c7Var.f);
                v4 v4Var = c7Var.m;
                if (v4Var != null) {
                    v4Var.b("onBannerLoadSuccess");
                }
                d6 d6Var = c7Var.h;
                v4 v4Var2 = c7Var.m;
                C8255OooO0o0.OooOO0(v4Var2);
                c7Var.g.a(d6Var.a(zjVar, dhVar, v4Var2));
                return;
            }
            C8255OooO0o0.Ooooo00("taskStartedTime");
            throw null;
        }
    }

    public final void a(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        this.j.execute(new C6530OooOO0o(23, (Object) this, (Object) ironSourceError));
    }
}
