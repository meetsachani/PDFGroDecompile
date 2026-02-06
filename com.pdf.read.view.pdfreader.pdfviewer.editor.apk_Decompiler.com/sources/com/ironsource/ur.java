package com.ironsource;

import com.ironsource.dw;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.unity3d.ironsourceads.rewarded.RewardedAdLoaderListener;
import com.unity3d.ironsourceads.rewarded.RewardedAdRequest;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class ur implements gn {
    @NotNull
    private final RewardedAdRequest a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final RewardedAdLoaderListener f5281b;
    @NotNull
    private final c3 c;
    @NotNull
    private final n3 d;

    public ur(@NotNull RewardedAdRequest rewardedAdRequest, @NotNull RewardedAdLoaderListener rewardedAdLoaderListener, @NotNull c3 c3Var, @NotNull n3 n3Var) {
        C8255OooO0o0.OooOOO0(rewardedAdRequest, "adRequest");
        C8255OooO0o0.OooOOO0(rewardedAdLoaderListener, "publisherListener");
        C8255OooO0o0.OooOOO0(c3Var, "adapterConfigProvider");
        C8255OooO0o0.OooOOO0(n3Var, "analyticsFactory");
        this.a = rewardedAdRequest;
        this.f5281b = rewardedAdLoaderListener;
        this.c = c3Var;
        this.d = n3Var;
    }

    @NotNull
    public dn a() throws Exception {
        IronSourceError ironSourceError;
        String instanceId = this.a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        C8255OooO0o0.OooOO0o(sDKVersion, "getSDKVersion()");
        o3 a2 = this.d.a(new i3(sDKVersion, instanceId, ad_unit, false, false, false, 56, (C8263OyIbF7L6XB) null));
        try {
            en b2 = new fn(this.a.getAdm(), this.a.getProviderName$mediationsdk_release(), this.c, mo.e.a().c().get()).a();
            new sr(b2).a();
            yo yoVar = new yo();
            k5 k5Var = new k5(this.a.getAdm(), this.a.getProviderName$mediationsdk_release());
            RewardedAdRequest rewardedAdRequest = this.a;
            C8255OooO0o0.OooOO0(b2);
            pg pgVar = pg.a;
            return new rr(rewardedAdRequest, b2, new tr(pgVar, this.f5281b), k5Var, yoVar, a2, new mr(a2, pgVar.c()), (dw.c) null, (Executor) null, 384, (C8263OyIbF7L6XB) null);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            if (e instanceof rs) {
                ironSourceError = ((rs) e).a();
            } else {
                wb wbVar = wb.a;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                ironSourceError = wbVar.d(message);
            }
            return new yb(this.a, new tr(pg.a, this.f5281b), a2, ironSourceError);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ur(RewardedAdRequest rewardedAdRequest, RewardedAdLoaderListener rewardedAdLoaderListener, c3 c3Var, n3 n3Var, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(rewardedAdRequest, rewardedAdLoaderListener, c3Var, (i & 8) != 0 ? new m3(IronSource.AD_UNIT.REWARDED_VIDEO) : n3Var);
    }
}
