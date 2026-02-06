package com.ironsource;

import com.ironsource.dw;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoaderListener;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class oj implements gn {
    @NotNull
    private final InterstitialAdRequest a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final InterstitialAdLoaderListener f5042b;
    @NotNull
    private final c3 c;
    @NotNull
    private final n3 d;

    public oj(@NotNull InterstitialAdRequest interstitialAdRequest, @NotNull InterstitialAdLoaderListener interstitialAdLoaderListener, @NotNull c3 c3Var, @NotNull n3 n3Var) {
        C8255OooO0o0.OooOOO0(interstitialAdRequest, "adRequest");
        C8255OooO0o0.OooOOO0(interstitialAdLoaderListener, "publisherListener");
        C8255OooO0o0.OooOOO0(c3Var, "adapterConfigProvider");
        C8255OooO0o0.OooOOO0(n3Var, "analyticsFactory");
        this.a = interstitialAdRequest;
        this.f5042b = interstitialAdLoaderListener;
        this.c = c3Var;
        this.d = n3Var;
    }

    @NotNull
    public dn a() throws Exception {
        IronSourceError ironSourceError;
        String instanceId = this.a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        C8255OooO0o0.OooOO0o(sDKVersion, "getSDKVersion()");
        o3 a2 = this.d.a(new i3(sDKVersion, instanceId, ad_unit, false, false, false, 56, (C8263OyIbF7L6XB) null));
        try {
            en b2 = new fn(this.a.getAdm(), this.a.getProviderName$mediationsdk_release(), this.c, mo.e.a().c().get()).a();
            new mj(b2).a();
            yo yoVar = new yo();
            k5 k5Var = new k5(this.a.getAdm(), this.a.getProviderName$mediationsdk_release());
            InterstitialAdRequest interstitialAdRequest = this.a;
            C8255OooO0o0.OooOO0(b2);
            pg pgVar = pg.a;
            return new lj(interstitialAdRequest, b2, new nj(pgVar, this.f5042b), k5Var, yoVar, a2, new hj(a2, pgVar.c()), (dw.c) null, (Executor) null, 384, (C8263OyIbF7L6XB) null);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            if (e instanceof rs) {
                ironSourceError = ((rs) e).a();
            } else {
                wb wbVar = wb.a;
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                ironSourceError = wbVar.b(message);
            }
            return new xb(this.a, new nj(pg.a, this.f5042b), a2, ironSourceError);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj(InterstitialAdRequest interstitialAdRequest, InterstitialAdLoaderListener interstitialAdLoaderListener, c3 c3Var, n3 n3Var, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(interstitialAdRequest, interstitialAdLoaderListener, c3Var, (i & 8) != 0 ? new m3(IronSource.AD_UNIT.INTERSTITIAL) : n3Var);
    }
}
