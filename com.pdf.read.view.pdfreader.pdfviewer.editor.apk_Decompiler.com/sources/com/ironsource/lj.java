package com.ironsource;

import android.os.Bundle;
import com.ironsource.d9;
import com.ironsource.dw;
import com.ironsource.h3;
import com.ironsource.k3;
import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class lj implements dn, cd {
    @NotNull
    private final InterstitialAdRequest a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final en f4896b;
    @NotNull
    private final s0<InterstitialAd> c;
    @NotNull
    private final l5 d;
    @NotNull
    private final xo e;
    @NotNull
    private final o3 f;
    @NotNull
    private final b1<InterstitialAd> g;
    @NotNull
    private final dw.c h;
    @NotNull
    private final Executor i;
    private ib j;
    @Nullable
    private dw k;
    @Nullable
    private v4 l;
    private boolean m;

    public static final class a implements dw.a {
        final /* synthetic */ lj a;

        public a(lj ljVar) {
            this.a = ljVar;
        }

        public void a() {
            this.a.a(wb.a.s());
        }
    }

    public lj(@NotNull InterstitialAdRequest interstitialAdRequest, @NotNull en enVar, @NotNull s0<InterstitialAd> s0Var, @NotNull l5 l5Var, @NotNull xo xoVar, @NotNull o3 o3Var, @NotNull b1<InterstitialAd> b1Var, @NotNull dw.c cVar, @NotNull Executor executor) {
        C8255OooO0o0.OooOOO0(interstitialAdRequest, "adRequest");
        C8255OooO0o0.OooOOO0(enVar, "loadTaskConfig");
        C8255OooO0o0.OooOOO0(s0Var, "adLoadTaskListener");
        C8255OooO0o0.OooOOO0(l5Var, "auctionResponseFetcher");
        C8255OooO0o0.OooOOO0(xoVar, "networkLoadApi");
        C8255OooO0o0.OooOOO0(o3Var, "analytics");
        C8255OooO0o0.OooOOO0(b1Var, "adObjectFactory");
        C8255OooO0o0.OooOOO0(cVar, "timerFactory");
        C8255OooO0o0.OooOOO0(executor, "taskFinishedExecutor");
        this.a = interstitialAdRequest;
        this.f4896b = enVar;
        this.c = s0Var;
        this.d = l5Var;
        this.e = xoVar;
        this.f = o3Var;
        this.g = b1Var;
        this.h = cVar;
        this.i = executor;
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

    public void start() {
        this.j = new ib();
        this.f.a(new k3.s(this.f4896b.f()), new k3.n(this.f4896b.g().b()), new k3.b(this.a.getAdId$mediationsdk_release()));
        h3.c.a.a().a(this.f);
        a(this.a.getExtraParams());
        long h2 = this.f4896b.h();
        dw.c cVar = this.h;
        dw.b bVar = new dw.b();
        bVar.b(h2);
        Unit unit = Unit.INSTANCE;
        dw a2 = cVar.a(bVar);
        this.k = a2;
        if (a2 != null) {
            a2.a(new a(this));
        }
        Object a3 = this.d.a();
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
            ej g2 = this.f4896b.g();
            bd bdVar = new bd();
            bdVar.a((cd) this);
            zj a5 = new ak(this.a.getProviderName$mediationsdk_release().value(), bdVar).a(g2.b(ej.Bidder)).b(this.f4896b.i()).a(this.a.getAdId$mediationsdk_release()).a((Map<String, String>) HISPj7KHQ7.OooO00o(new qo().a(), rc.a.a(this.a.getExtraParams()))).a();
            o3 o3Var2 = this.f;
            String e2 = a5.e();
            C8255OooO0o0.OooOO0o(e2, "adInstance.id");
            o3Var2.a(new k3.b(e2));
            zo zoVar = new zo(i5Var, this.f4896b.j());
            this.l = new v4(new dj(this.a.getInstanceId(), g2.b(), i5Var.a()), new d(), i5Var.c());
            h3.d.a.c().a(this.f);
            this.e.a(a5, zoVar);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ lj(com.unity3d.ironsourceads.interstitial.InterstitialAdRequest r13, com.ironsource.en r14, com.ironsource.s0 r15, com.ironsource.l5 r16, com.ironsource.xo r17, com.ironsource.o3 r18, com.ironsource.b1 r19, com.ironsource.dw.c r20, java.util.concurrent.Executor r21, int r22, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r23) {
        /*
            r12 = this;
            r0 = r22
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x000d
            com.ironsource.dw$d r1 = new com.ironsource.dw$d
            r1.<init>()
            r10 = r1
            goto L_0x000f
        L_0x000d:
            r10 = r20
        L_0x000f:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x001b
            com.ironsource.pg r0 = com.ironsource.pg.a
            java.util.concurrent.ThreadPoolExecutor r0 = r0.c()
            r11 = r0
            goto L_0x001d
        L_0x001b:
            r11 = r21
        L_0x001d:
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.lj.<init>(com.unity3d.ironsourceads.interstitial.InterstitialAdRequest, com.ironsource.en, com.ironsource.s0, com.ironsource.l5, com.ironsource.xo, com.ironsource.o3, com.ironsource.b1, com.ironsource.dw$c, java.util.concurrent.Executor, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    /* access modifiers changed from: private */
    public static final void a(lj ljVar, IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ljVar, "this$0");
        C8255OooO0o0.OooOOO0(ironSourceError, "$error");
        if (!ljVar.m) {
            ljVar.m = true;
            dw dwVar = ljVar.k;
            if (dwVar != null) {
                dwVar.cancel();
            }
            h3.c.a aVar = h3.c.a;
            k3.j jVar = new k3.j(ironSourceError.getErrorCode());
            k3.k kVar = new k3.k(ironSourceError.getErrorMessage());
            ib ibVar = ljVar.j;
            if (ibVar != null) {
                aVar.a(jVar, kVar, new k3.f(ib.a(ibVar))).a(ljVar.f);
                v4 v4Var = ljVar.l;
                if (v4Var != null) {
                    v4Var.a("onAdInstanceDidFailToLoad");
                }
                ljVar.c.onAdLoadFailed(ironSourceError);
                return;
            }
            C8255OooO0o0.Ooooo00("taskStartedTime");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public static final void a(lj ljVar, zj zjVar) {
        C8255OooO0o0.OooOOO0(ljVar, "this$0");
        C8255OooO0o0.OooOOO0(zjVar, "$adInstance");
        if (!ljVar.m) {
            ljVar.m = true;
            dw dwVar = ljVar.k;
            if (dwVar != null) {
                dwVar.cancel();
            }
            ib ibVar = ljVar.j;
            if (ibVar != null) {
                h3.c.a.a((l3) new k3.f(ib.a(ibVar))).a(ljVar.f);
                v4 v4Var = ljVar.l;
                if (v4Var != null) {
                    v4Var.b("onAdInstanceDidLoad");
                }
                b1<InterstitialAd> b1Var = ljVar.g;
                v4 v4Var2 = ljVar.l;
                C8255OooO0o0.OooOO0(v4Var2);
                ljVar.c.a(b1Var.a(zjVar, v4Var2));
                return;
            }
            C8255OooO0o0.Ooooo00("taskStartedTime");
            throw null;
        }
    }

    public final void a(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        this.i.execute(new C6585OooO0o0(3, this, ironSourceError));
    }

    public void a(@NotNull zj zjVar) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        this.i.execute(new C6585OooO0o0(2, this, zjVar));
    }

    public void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "description");
        a(wb.a.c(str));
    }
}
